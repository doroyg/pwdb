package com.pakt.pwdb.io;

import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.*;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

public class FilesIO {

    public static final String DB_FILE_LOC =
            System.getProperty("user.home") + FileSystems.getDefault().getSeparator() + "pwdb.pakt";

    public static void createDatabaseFile() {
        var path = Paths.get(DB_FILE_LOC);
        createFile(path);
    }

    private static void makeUserOnlyAccess(Path path) {
        try {
            if (Files.getFileStore(path).supportsFileAttributeView(PosixFileAttributeView.class)) {
                Set<PosixFilePermission> ownerOnlyPermission= PosixFilePermissions.fromString("rw-------");
                Files.setPosixFilePermissions(path, ownerOnlyPermission);
            } else if (Files.getFileStore(path).supportsFileAttributeView(AclFileAttributeView.class)) {
                AclFileAttributeView aclView = Files.getFileAttributeView(path, AclFileAttributeView.class);
                UserPrincipal owner = aclView.getOwner();
                AclEntry entry = AclEntry.newBuilder()
                        .setType(AclEntryType.ALLOW)
                        .setPrincipal(owner)
                        .setPermissions(EnumSet.allOf(AclEntryPermission.class))
                        .build();
                aclView.setAcl(Collections.singletonList(entry));
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void createFile(Path path) {
        if (Files.notExists(path)) {
            try {
                Files.createFile(path);
                makeUserOnlyAccess(path);
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}

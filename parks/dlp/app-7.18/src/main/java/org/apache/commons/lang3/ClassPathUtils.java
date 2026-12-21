package org.apache.commons.lang3;

import java.util.Objects;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public class ClassPathUtils {
    public static String packageToPath(String str) {
        Objects.requireNonNull(str, "path");
        return str.replace('.', IOUtils.DIR_SEPARATOR_UNIX);
    }

    public static String pathToPackage(String str) {
        Objects.requireNonNull(str, "path");
        return str.replace(IOUtils.DIR_SEPARATOR_UNIX, '.');
    }

    public static String toFullyQualifiedName(Class<?> cls, String str) {
        Objects.requireNonNull(cls, "context");
        Objects.requireNonNull(str, "resourceName");
        return toFullyQualifiedName(cls.getPackage(), str);
    }

    public static String toFullyQualifiedName(Package r1, String str) {
        Objects.requireNonNull(r1, "context");
        Objects.requireNonNull(str, "resourceName");
        return r1.getName() + "." + str;
    }

    public static String toFullyQualifiedPath(Class<?> cls, String str) {
        Objects.requireNonNull(cls, "context");
        Objects.requireNonNull(str, "resourceName");
        return toFullyQualifiedPath(cls.getPackage(), str);
    }

    public static String toFullyQualifiedPath(Package r1, String str) {
        Objects.requireNonNull(r1, "context");
        Objects.requireNonNull(str, "resourceName");
        return packageToPath(r1.getName()) + "/" + str;
    }

    @Deprecated
    public ClassPathUtils() {
    }
}

package javax.activation;

import java.io.File;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public abstract class FileTypeMap {
    private static FileTypeMap defaultMap;
    private static Map map = new WeakHashMap();

    public abstract String getContentType(File file);

    public abstract String getContentType(String str);

    public static synchronized void setDefaultFileTypeMap(FileTypeMap fileTypeMap) {
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            try {
                securityManager.checkSetFactory();
            } catch (SecurityException e) {
                ClassLoader classLoader = FileTypeMap.class.getClassLoader();
                if (classLoader == null || classLoader.getParent() == null || classLoader != fileTypeMap.getClass().getClassLoader()) {
                    throw e;
                }
            }
        }
        map.remove(SecuritySupport.getContextClassLoader());
        defaultMap = fileTypeMap;
    }

    public static synchronized FileTypeMap getDefaultFileTypeMap() {
        FileTypeMap fileTypeMap = defaultMap;
        if (fileTypeMap != null) {
            return fileTypeMap;
        }
        ClassLoader contextClassLoader = SecuritySupport.getContextClassLoader();
        FileTypeMap mimetypesFileTypeMap = (FileTypeMap) map.get(contextClassLoader);
        if (mimetypesFileTypeMap == null) {
            mimetypesFileTypeMap = new MimetypesFileTypeMap();
            map.put(contextClassLoader, mimetypesFileTypeMap);
        }
        return mimetypesFileTypeMap;
    }
}

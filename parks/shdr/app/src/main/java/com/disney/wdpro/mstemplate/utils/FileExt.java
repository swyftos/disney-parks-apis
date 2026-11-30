package com.disney.wdpro.mstemplate.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.mstemplate.manager.VideoTemplateContext;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.google.common.base.Ascii;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0010J/\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001d\u0010\rJ\u0017\u0010\u001d\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001d\u0010\u0010J\u0017\u0010\u001e\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001e\u0010\u0010J\u0017\u0010\u001f\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001f\u0010\u0010J\u0017\u0010!\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b!\u0010\rJ\u0017\u0010\f\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\u0010J\u0017\u0010\"\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\"\u0010\u0010J!\u0010#\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b#\u0010$J=\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040\u00152\b\u0010\u001c\u001a\u0004\u0018\u00010\u00062\u001c\b\u0002\u0010'\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010%j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`&H\u0007¢\u0006\u0004\b(\u0010)JA\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\b2\u001a\u0010'\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010%j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`&¢\u0006\u0004\b(\u0010*JI\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00040\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\b2\u001a\u0010'\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010%j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`&¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u00062\b\u0010.\u001a\u0004\u0018\u00010-¢\u0006\u0004\b/\u00100J\u001f\u0010/\u001a\u00020\u00062\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00101\u001a\u00020\b¢\u0006\u0004\b/\u00102J\u0019\u00103\u001a\u0004\u0018\u00010-2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b3\u00104J\u0019\u00103\u001a\u0004\u0018\u00010-2\b\u00106\u001a\u0004\u0018\u000105¢\u0006\u0004\b3\u00107J\u0019\u00108\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b8\u0010\u0019R\u0014\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010;¨\u0006="}, d2 = {"Lcom/disney/wdpro/mstemplate/utils/FileExt;", "", "<init>", "()V", "Ljava/io/File;", "file", "", "newName", "", "rename", "(Ljava/io/File;Ljava/lang/String;)Z", "filePath", "delete", "(Ljava/lang/String;)Z", MapBundleKey.MapObjKey.OBJ_DIR, "deleteDir", "(Ljava/io/File;)Z", "deleteFile", "Ljava/io/FileFilter;", MyPlanTrackingConstants.TEMPLATE_LIST_FILTER_CAT_NAME, "isRecursive", "", "listFilesInDirWithFilterInner", "(Ljava/io/File;Ljava/io/FileFilter;Z)Ljava/util/List;", "getFileMD5ToString", "(Ljava/lang/String;)Ljava/lang/String;", "getFileByPath", "(Ljava/lang/String;)Ljava/io/File;", "dirPath", "isDir", "createOrExistsDir", "createOrExistsFile", "srcPath", "isAndroidQUriPath", "deleteFilesInDir", "deleteFilesInDirWithFilter", "(Ljava/io/File;Ljava/io/FileFilter;)Z", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "listFilesInDir", "(Ljava/lang/String;Ljava/util/Comparator;)Ljava/util/List;", "(Ljava/io/File;ZLjava/util/Comparator;)Ljava/util/List;", "listFilesInDirWithFilter", "(Ljava/io/File;Ljava/io/FileFilter;ZLjava/util/Comparator;)Ljava/util/List;", "", "bytes", "bytes2HexString", "([B)Ljava/lang/String;", "isUpperCase", "([BZ)Ljava/lang/String;", "getFileMD5", "(Ljava/lang/String;)[B", "Ljava/io/InputStream;", "fis", "(Ljava/io/InputStream;)[B", "getFileSuffix", "", "HEX_DIGITS_UPPER", "[C", "HEX_DIGITS_LOWER", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FileExt {
    public static final FileExt INSTANCE = new FileExt();
    private static final char[] HEX_DIGITS_UPPER = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static final char[] HEX_DIGITS_LOWER = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    private FileExt() {
    }

    public static final boolean delete(String filePath) {
        FileExt fileExt = INSTANCE;
        return fileExt.delete(fileExt.getFileByPath(filePath));
    }

    private final boolean deleteDir(File dir) {
        if (dir == null) {
            return false;
        }
        if (!dir.exists()) {
            return true;
        }
        if (!dir.isDirectory()) {
            return false;
        }
        File[] fileArrListFiles = dir.listFiles();
        if (fileArrListFiles != null) {
            Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
            while (it.hasNext()) {
                File file = (File) it.next();
                if (file.isFile()) {
                    if (!file.delete()) {
                        return false;
                    }
                } else if (file.isDirectory() && !deleteDir(file)) {
                    return false;
                }
            }
        }
        return dir.delete();
    }

    private final boolean deleteFile(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isFile() && file.delete();
        }
        return true;
    }

    public static final String getFileMD5ToString(String file) {
        FileExt fileExt = INSTANCE;
        return fileExt.bytes2HexString(fileExt.getFileMD5(file));
    }

    public static /* synthetic */ List listFilesInDir$default(FileExt fileExt, String str, Comparator comparator, int i, Object obj) {
        if ((i & 2) != 0) {
            comparator = null;
        }
        return fileExt.listFilesInDir(str, comparator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean listFilesInDir$lambda$1(File file) {
        return true;
    }

    private final List listFilesInDirWithFilterInner(File dir, FileFilter filter, boolean isRecursive) {
        ArrayList arrayList = new ArrayList();
        if (isDir(dir)) {
            File[] fileArrListFiles = dir != null ? dir.listFiles() : null;
            if (fileArrListFiles != null) {
                Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
                while (it.hasNext()) {
                    File file = (File) it.next();
                    if (filter.accept(file)) {
                        arrayList.add(file);
                    }
                    if (isRecursive && file.isDirectory()) {
                        arrayList.addAll(listFilesInDirWithFilterInner(file, filter, true));
                    }
                }
            }
        }
        return arrayList;
    }

    public static final boolean rename(File file, String newName) {
        if (file != null && file.exists() && newName != null && !StringsKt.isBlank(newName)) {
            if (Intrinsics.areEqual(newName, file.getName())) {
                return true;
            }
            if (file.getParent() == null) {
                return false;
            }
            File file2 = new File(file.getParent() + File.separator + newName);
            if (!file2.exists() && file.renameTo(file2)) {
                return true;
            }
        }
        return false;
    }

    public final String bytes2HexString(byte[] bytes) {
        return bytes2HexString(bytes, true);
    }

    public final String bytes2HexString(byte[] bytes, boolean isUpperCase) {
        if (bytes == null) {
            return "";
        }
        char[] cArr = isUpperCase ? HEX_DIGITS_UPPER : HEX_DIGITS_LOWER;
        int length = bytes.length;
        if (length <= 0) {
            return "";
        }
        char[] cArr2 = new char[length << 1];
        int i = 0;
        for (byte b : bytes) {
            int i2 = i + 1;
            cArr2[i] = cArr[(b >> 4) & 15];
            i += 2;
            cArr2[i2] = cArr[b & Ascii.SI];
        }
        return new String(cArr2);
    }

    public final boolean createOrExistsDir(File file) {
        if (file != null) {
            return file.exists() ? file.isDirectory() : file.mkdirs();
        }
        return false;
    }

    public final boolean createOrExistsFile(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isFile();
        }
        if (!createOrExistsDir(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public final boolean delete(File file) {
        if (file == null) {
            return false;
        }
        return file.isDirectory() ? deleteDir(file) : deleteFile(file);
    }

    public final boolean deleteFilesInDir(File dir) {
        return deleteFilesInDirWithFilter(dir, new FileFilter() { // from class: com.disney.wdpro.mstemplate.utils.FileExt$$ExternalSyntheticLambda0
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return file.isFile();
            }
        });
    }

    public final boolean deleteFilesInDirWithFilter(File dir, FileFilter filter) {
        if (dir == null || filter == null) {
            return false;
        }
        if (!dir.exists()) {
            return true;
        }
        if (!dir.isDirectory()) {
            return false;
        }
        File[] fileArrListFiles = dir.listFiles();
        if (fileArrListFiles != null) {
            Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
            while (it.hasNext()) {
                File file = (File) it.next();
                if (filter.accept(file)) {
                    if (file.isFile()) {
                        if (!file.delete()) {
                            return false;
                        }
                    } else if (file.isDirectory() && !deleteDir(file)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final File getFileByPath(String filePath) {
        if (filePath == null || !(!StringsKt.isBlank(filePath))) {
            return null;
        }
        return new File(filePath);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0040 A[EXC_TOP_SPLITTER, PHI: r1
  0x0040: PHI (r1v5 java.security.DigestInputStream) = (r1v4 java.security.DigestInputStream), (r1v6 java.security.DigestInputStream) binds: [B:35:0x004c, B:29:0x003e] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public final byte[] getFileMD5(InputStream fis) throws Throwable {
        DigestInputStream digestInputStream;
        InputStream inputStream = null;
        try {
            if (fis == null) {
                return null;
            }
            try {
                digestInputStream = new DigestInputStream(fis, MessageDigest.getInstance("MD5"));
                try {
                    while (digestInputStream.read(new byte[262144]) > 0) {
                    }
                    byte[] bArrDigest = digestInputStream.getMessageDigest().digest();
                    try {
                        digestInputStream.close();
                        return bArrDigest;
                    } catch (IOException e) {
                        e.printStackTrace();
                        return bArrDigest;
                    }
                } catch (IOException e2) {
                    e = e2;
                    e.printStackTrace();
                    if (digestInputStream != null) {
                        try {
                            digestInputStream.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    return null;
                } catch (NoSuchAlgorithmException e4) {
                    e = e4;
                    e.printStackTrace();
                    if (digestInputStream != null) {
                        digestInputStream.close();
                    }
                    return null;
                }
            } catch (IOException e5) {
                e = e5;
                digestInputStream = null;
            } catch (NoSuchAlgorithmException e6) {
                e = e6;
                digestInputStream = null;
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (IOException e7) {
                        e7.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final byte[] getFileMD5(String filePath) {
        InputStream fileInputStream = null;
        if (filePath == null) {
            return null;
        }
        try {
            if (isAndroidQUriPath(filePath)) {
                ContentResolver contentResolver = VideoTemplateContext.INSTANCE.getInstance().getContext().getContentResolver();
                Uri uri = Uri.parse(filePath);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                fileInputStream = contentResolver.openInputStream(uri);
            } else {
                fileInputStream = new FileInputStream(filePath);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return getFileMD5(fileInputStream);
    }

    public final String getFileSuffix(String filePath) {
        List listEmptyList;
        if (isAndroidQUriPath(filePath)) {
            if (filePath != null) {
                Uri uri = Uri.parse(filePath);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                if (uri != null) {
                    AndroidVersionExt androidVersionExt = AndroidVersionExt.INSTANCE;
                    Context context = VideoTemplateContext.INSTANCE.getInstance().getContext();
                    Uri uri2 = Uri.parse(filePath);
                    Intrinsics.checkNotNullExpressionValue(uri2, "parse(this)");
                    filePath = androidVersionExt.getRealPathFromUri(context, uri2);
                }
            }
            return "";
        }
        if (filePath != null && !StringsKt.isBlank(filePath)) {
            List listSplit = new Regex("\\.").split(filePath, 0);
            if (!listSplit.isEmpty()) {
                ListIterator listIterator = listSplit.listIterator(listSplit.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        listEmptyList = CollectionsKt.emptyList();
                        break;
                    }
                    if (((String) listIterator.previous()).length() != 0) {
                        listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
                break;
            }
            String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
            if (!(strArr.length == 0)) {
                return strArr[strArr.length - 1];
            }
        }
        return "";
    }

    public final boolean isAndroidQUriPath(String srcPath) {
        if (TextUtils.isEmpty(srcPath) || srcPath == null) {
            return false;
        }
        return StringsKt.startsWith$default(srcPath, "content", false, 2, (Object) null);
    }

    public final boolean isDir(File file) {
        return file != null && file.exists() && file.isDirectory();
    }

    public final boolean isDir(String dirPath) {
        return isDir(getFileByPath(dirPath));
    }

    public final List listFilesInDir(File dir, boolean isRecursive, Comparator comparator) {
        return listFilesInDirWithFilter(dir, new FileFilter() { // from class: com.disney.wdpro.mstemplate.utils.FileExt$$ExternalSyntheticLambda1
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return FileExt.listFilesInDir$lambda$1(file);
            }
        }, isRecursive, comparator);
    }

    public final List listFilesInDir(String dirPath, Comparator comparator) {
        return listFilesInDir(getFileByPath(dirPath), false, comparator);
    }

    public final List listFilesInDirWithFilter(File dir, FileFilter filter, boolean isRecursive, Comparator comparator) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        List listListFilesInDirWithFilterInner = listFilesInDirWithFilterInner(dir, filter, isRecursive);
        if (comparator != null) {
            Collections.sort(listListFilesInDirWithFilterInner, comparator);
        }
        return listListFilesInDirWithFilterInner;
    }
}

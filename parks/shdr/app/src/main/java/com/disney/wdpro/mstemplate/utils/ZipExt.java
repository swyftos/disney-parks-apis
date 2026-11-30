package com.disney.wdpro.mstemplate.utils;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/mstemplate/utils/ZipExt;", "", "<init>", "()V", "Ljava/io/File;", "destDir", "", "files", "Ljava/util/zip/ZipFile;", "zip", "Ljava/util/zip/ZipEntry;", "entry", "", "name", "", "unzipChildFile", "(Ljava/io/File;Ljava/util/List;Ljava/util/zip/ZipFile;Ljava/util/zip/ZipEntry;Ljava/lang/String;)Z", "zipFile", "unzipFile", "(Ljava/io/File;Ljava/io/File;)Ljava/util/List;", "keyword", "unzipFileByKeyword", "(Ljava/io/File;Ljava/io/File;Ljava/lang/String;)Ljava/util/List;", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ZipExt {
    public static final ZipExt INSTANCE = new ZipExt();

    private ZipExt() {
    }

    private final boolean unzipChildFile(File destDir, List files, ZipFile zip, ZipEntry entry, String name) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        File file = new File(destDir, name);
        files.add(file);
        if (entry.isDirectory()) {
            return FileExt.INSTANCE.createOrExistsDir(file);
        }
        if (!FileExt.INSTANCE.createOrExistsFile(file)) {
            return false;
        }
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(zip.getInputStream(entry));
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i = bufferedInputStream2.read(bArr);
                        if (i == -1) {
                            bufferedInputStream2.close();
                            bufferedOutputStream.close();
                            return true;
                        }
                        bufferedOutputStream.write(bArr, 0, i);
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedInputStream = bufferedInputStream2;
                    if (bufferedInputStream != null) {
                        bufferedInputStream.close();
                    }
                    if (bufferedOutputStream != null) {
                        bufferedOutputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedOutputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream = null;
        }
    }

    public final List unzipFile(File zipFile, File destDir) {
        return unzipFileByKeyword(zipFile, destDir, null);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007d A[Catch: all -> 0x0075, TryCatch #0 {all -> 0x0075, blocks: (B:8:0x002c, B:11:0x0033, B:13:0x0039, B:16:0x0061, B:18:0x0067, B:24:0x0077, B:26:0x007d, B:29:0x00a5), top: B:38:0x002c }] */
    public final List unzipFileByKeyword(File zipFile, File destDir, String keyword) throws IOException {
        String strReplace$default;
        if (zipFile == null || destDir == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile2 = new ZipFile(zipFile);
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile2.entries();
        Intrinsics.checkNotNullExpressionValue(enumerationEntries, "entries(...)");
        if (keyword != null) {
            try {
                if (StringsKt.isBlank(keyword)) {
                    while (enumerationEntries.hasMoreElements()) {
                        ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                        Intrinsics.checkNotNull(zipEntryNextElement, "null cannot be cast to non-null type java.util.zip.ZipEntry");
                        ZipEntry zipEntry = zipEntryNextElement;
                        String name = zipEntry.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        strReplace$default = StringsKt.replace$default(name, "\\", "/", false, 4, (Object) null);
                        if (!StringsKt.contains$default((CharSequence) strReplace$default, (CharSequence) "../", false, 2, (Object) null) && !unzipChildFile(destDir, arrayList, zipFile2, zipEntry, strReplace$default)) {
                            zipFile2.close();
                            return arrayList;
                        }
                    }
                } else {
                    while (enumerationEntries.hasMoreElements()) {
                        ZipEntry zipEntryNextElement2 = enumerationEntries.nextElement();
                        Intrinsics.checkNotNull(zipEntryNextElement2, "null cannot be cast to non-null type java.util.zip.ZipEntry");
                        ZipEntry zipEntry2 = zipEntryNextElement2;
                        String name2 = zipEntry2.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        String strReplace$default2 = StringsKt.replace$default(name2, "\\", "/", false, 4, (Object) null);
                        if (!StringsKt.contains$default((CharSequence) strReplace$default2, (CharSequence) "../", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) strReplace$default2, (CharSequence) keyword, false, 2, (Object) null) && !unzipChildFile(destDir, arrayList, zipFile2, zipEntry2, strReplace$default2)) {
                            zipFile2.close();
                            return arrayList;
                        }
                    }
                }
            } catch (Throwable th) {
                zipFile2.close();
                throw th;
            }
        } else {
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement3 = enumerationEntries.nextElement();
                Intrinsics.checkNotNull(zipEntryNextElement3, "null cannot be cast to non-null type java.util.zip.ZipEntry");
                ZipEntry zipEntry3 = zipEntryNextElement3;
                String name3 = zipEntry3.getName();
                Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                strReplace$default = StringsKt.replace$default(name3, "\\", "/", false, 4, (Object) null);
                if (!StringsKt.contains$default((CharSequence) strReplace$default, (CharSequence) "../", false, 2, (Object) null)) {
                    zipFile2.close();
                    return arrayList;
                }
            }
        }
        zipFile2.close();
        return arrayList;
    }
}

package com.allegion.logging.utility;

import ch.qos.logback.core.joran.action.Action;
import com.allegion.logging.AlLog;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0016\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b¨\u0006\r"}, d2 = {"Lcom/allegion/logging/utility/ZippingUtil;", "", "()V", "addFileToZip", "", "zos", "Ljava/util/zip/ZipOutputStream;", Action.FILE_ATTRIBUTE, "Ljava/io/File;", "getZippedFile", "inputFolderPath", "", "zipOutputPath", "AlLogging_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nZippingUtility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ZippingUtility.kt\ncom/allegion/logging/utility/ZippingUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
public final class ZippingUtil {

    @NotNull
    public static final ZippingUtil INSTANCE = new ZippingUtil();

    private ZippingUtil() {
    }

    @NotNull
    public final File getZippedFile(@NotNull String inputFolderPath, @NotNull String zipOutputPath) {
        Intrinsics.checkNotNullParameter(inputFolderPath, "inputFolderPath");
        Intrinsics.checkNotNullParameter(zipOutputPath, "zipOutputPath");
        Objects.requireNonNull(inputFolderPath);
        Objects.requireNonNull(zipOutputPath);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(zipOutputPath);
            try {
                ZipOutputStream zipOutputStream = new ZipOutputStream(fileOutputStream);
                try {
                    File[] fileArrListFiles = new File(inputFolderPath).listFiles();
                    Intrinsics.checkNotNull(fileArrListFiles);
                    for (File file : fileArrListFiles) {
                        ZippingUtil zippingUtil = INSTANCE;
                        Intrinsics.checkNotNull(file);
                        zippingUtil.addFileToZip(zipOutputStream, file);
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(zipOutputStream, (Throwable) null);
                    CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                    return new File(zipOutputPath);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(zipOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.closeFinally(fileOutputStream, th3);
                    throw th4;
                }
            }
        } catch (IOException e) {
            AlLog.e(e);
        }
    }

    private final void addFileToZip(ZipOutputStream zos, File file) {
        AlLog.i("Adding file %s to zip.", file.getName());
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[1024];
                zos.putNextEntry(new ZipEntry(file.getName()));
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i > 0) {
                        zos.write(bArr, 0, i);
                    } else {
                        zos.closeEntry();
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        return;
                    }
                    AlLog.e(e);
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileInputStream, th);
                    throw th2;
                }
            }
        } catch (IOException e) {
            AlLog.e(e);
        }
    }
}

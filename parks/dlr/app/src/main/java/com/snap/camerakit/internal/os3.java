package com.snap.camerakit.internal;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import kotlin.io.ConstantsKt;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class os3 {
    public static String a(File file, Charset charset) throws IllegalAccessException, IOException, InvocationTargetException {
        vc0.j(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            StringWriter stringWriter = new StringWriter();
            char[] cArr = new char[ConstantsKt.DEFAULT_BUFFER_SIZE];
            for (int i = inputStreamReader.read(cArr); i >= 0; i = inputStreamReader.read(cArr)) {
                stringWriter.write(cArr, 0, i);
            }
            String string = stringWriter.toString();
            vc0.i(string, "buffer.toString()");
            wd0.a(inputStreamReader, null);
            return string;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wd0.a(inputStreamReader, th);
                throw th2;
            }
        }
    }
}

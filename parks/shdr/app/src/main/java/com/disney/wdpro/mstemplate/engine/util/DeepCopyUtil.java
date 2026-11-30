package com.disney.wdpro.mstemplate.engine.util;

import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/mstemplate/engine/util/DeepCopyUtil;", "", "<init>", "()V", "deepClone", MapBundleKey.MapObjKey.OBJ_SL_OBJ, "Ljava/io/Serializable;", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DeepCopyUtil {
    public static final DeepCopyUtil INSTANCE = new DeepCopyUtil();

    private DeepCopyUtil() {
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0055 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x005f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:? A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004f, code lost:
    
        if (r3 != 0) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.io.Serializable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.io.ObjectInputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object deepClone(java.io.Serializable r3) throws java.lang.Throwable {
        /*
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            r1 = 0
            java.io.ObjectOutputStream r2 = new java.io.ObjectOutputStream     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3f
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3f
            r2.writeObject(r3)     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L39
            byte[] r3 = r0.toByteArray()     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L39
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L39
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L39
            java.io.ObjectInputStream r3 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L39
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L39
            java.lang.Object r1 = r3.readObject()     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L34
            r2.close()     // Catch: java.io.IOException -> L24
            goto L28
        L24:
            r0 = move-exception
            com.disney.wdpro.support.exception.ExceptionHandler.normal(r0)
        L28:
            r3.close()     // Catch: java.io.IOException -> L2c
            goto L52
        L2c:
            r3 = move-exception
            com.disney.wdpro.support.exception.ExceptionHandler.normal(r3)
            goto L52
        L31:
            r0 = move-exception
        L32:
            r1 = r2
            goto L53
        L34:
            r0 = move-exception
            goto L42
        L36:
            r0 = move-exception
            r3 = r1
            goto L32
        L39:
            r0 = move-exception
            r3 = r1
            goto L42
        L3c:
            r0 = move-exception
            r3 = r1
            goto L53
        L3f:
            r0 = move-exception
            r3 = r1
            r2 = r3
        L42:
            com.disney.wdpro.support.exception.ExceptionHandler.normal(r0)     // Catch: java.lang.Throwable -> L31
            if (r2 == 0) goto L4f
            r2.close()     // Catch: java.io.IOException -> L4b
            goto L4f
        L4b:
            r0 = move-exception
            com.disney.wdpro.support.exception.ExceptionHandler.normal(r0)
        L4f:
            if (r3 == 0) goto L52
            goto L28
        L52:
            return r1
        L53:
            if (r1 == 0) goto L5d
            r1.close()     // Catch: java.io.IOException -> L59
            goto L5d
        L59:
            r1 = move-exception
            com.disney.wdpro.support.exception.ExceptionHandler.normal(r1)
        L5d:
            if (r3 == 0) goto L67
            r3.close()     // Catch: java.io.IOException -> L63
            goto L67
        L63:
            r3 = move-exception
            com.disney.wdpro.support.exception.ExceptionHandler.normal(r3)
        L67:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.mstemplate.engine.util.DeepCopyUtil.deepClone(java.io.Serializable):java.lang.Object");
    }
}

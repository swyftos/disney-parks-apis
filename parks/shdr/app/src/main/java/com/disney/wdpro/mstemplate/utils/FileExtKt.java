package com.disney.wdpro.mstemplate.utils;

import com.disney.wdpro.mstemplate.service.model.VideoTemplateClip;
import com.disney.wdpro.mstemplate.service.model.VideoTemplateClipModel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0005\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/mstemplate/service/model/VideoTemplateClipModel;", "model", "", "getVideoMD5", "(Lcom/disney/wdpro/mstemplate/service/model/VideoTemplateClipModel;)Ljava/lang/String;", "md5", "(Ljava/lang/String;)Ljava/lang/String;", "msTemplate_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FileExtKt {
    public static final String getVideoMD5(VideoTemplateClipModel model) {
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(model, "model");
        List<VideoTemplateClip> clips = model.getClips();
        String strMd5 = (clips == null || (strJoinToString$default = CollectionsKt.joinToString$default(clips, "", null, null, 0, null, new Function1() { // from class: com.disney.wdpro.mstemplate.utils.FileExtKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FileExtKt.getVideoMD5$lambda$0((VideoTemplateClip) obj);
            }
        }, 30, null)) == null) ? null : md5(strJoinToString$default);
        return strMd5 == null ? "" : strMd5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getVideoMD5$lambda$0(VideoTemplateClip it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.take(it.getFileData(), 16);
    }

    private static final String md5(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return ArraysKt.joinToString$default(bArrDigest, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.mstemplate.utils.FileExtKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FileExtKt.md5$lambda$1(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence md5$lambda$1(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}

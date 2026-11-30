package com.disney.wdpro.photopass.services.utils;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0007\"\u00020\u0005¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/photopass/services/utils/PhotoPassServicesUtil;", "", "<init>", "()V", "buildURL", "", "paths", "", "([Ljava/lang/String;)Ljava/lang/String;", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassServicesUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassServicesUtil.kt\ncom/disney/wdpro/photopass/services/utils/PhotoPassServicesUtil\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,22:1\n13870#2,3:23\n*S KotlinDebug\n*F\n+ 1 PhotoPassServicesUtil.kt\ncom/disney/wdpro/photopass/services/utils/PhotoPassServicesUtil\n*L\n12#1:23,3\n*E\n"})
public final class PhotoPassServicesUtil {

    @NotNull
    public static final PhotoPassServicesUtil INSTANCE = new PhotoPassServicesUtil();

    private PhotoPassServicesUtil() {
    }

    @NotNull
    public final String buildURL(@NotNull String... paths) {
        Intrinsics.checkNotNullParameter(paths, "paths");
        StringBuilder sb = new StringBuilder();
        int length = paths.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i2 + 1;
            sb.append(paths[i]);
            if (i2 != paths.length - 1) {
                sb.append("/");
            }
            i++;
            i2 = i3;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}

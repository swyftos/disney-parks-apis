package com.disney.wdpro.eservices_ui.commons.utils;

import com.disney.wdpro.httpclient.h;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a&\u0010\u0000\u001a\u0002H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0086\b¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"readFromFile", "T", "", "file", "", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;", "resort-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class TransformationUtilsKt {
    public static final /* synthetic */ <T> T readFromFile(Object obj, String str) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(str, "file");
        h.a aVar = new h.a();
        ClassLoader classLoader = obj.getClass().getClassLoader();
        InputStream resourceAsStream = classLoader != null ? classLoader.getResourceAsStream(str) : null;
        Intrinsics.reifiedOperationMarker(4, "T");
        T t = (T) aVar.decode(resourceAsStream, Object.class);
        Intrinsics.reifiedOperationMarker(1, "T");
        return t;
    }
}

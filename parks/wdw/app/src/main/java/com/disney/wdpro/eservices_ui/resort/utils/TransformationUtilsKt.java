package com.disney.wdpro.eservices_ui.resort.utils;

import android.content.res.Resources;
import com.disney.wdpro.httpclient.h;
import java.io.InputStream;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a&\u0010\u0000\u001a\u0002H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0086\b¢\u0006\u0002\u0010\u0005\u001a\n\u0010\u0006\u001a\u00020\u0007*\u00020\u0007\u001a\f\u0010\b\u001a\u00020\u0004*\u0004\u0018\u00010\u0004¨\u0006\t"}, d2 = {"readFromFile", "T", "", "file", "", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;", "dpToPx", "", "getFacilityId", "resort-ui_keyRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class TransformationUtilsKt {
    public static final int dpToPx(int i) {
        return (int) (i * Resources.getSystem().getDisplayMetrics().density);
    }

    @NotNull
    public static final String getFacilityId(@Nullable String str) {
        List listSplit$default;
        String str2;
        return (str == null || (listSplit$default = StringsKt.split$default(str, new String[]{";"}, false, 0, 6, (Object) null)) == null || (str2 = (String) CollectionsKt.first(listSplit$default)) == null) ? "" : str2;
    }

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

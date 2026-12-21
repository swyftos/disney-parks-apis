package co.ujet.android.smartaction.factory;

import co.ujet.android.smartaction.PreSessionSmartAction;
import co.ujet.android.smartaction.presession.PhotoPreSessionSmartAction;
import co.ujet.android.smartaction.presession.TextPreSessionSmartAction;
import co.ujet.android.smartaction.presession.VerificationPreSessionSmartAction;
import co.ujet.android.smartaction.presession.VideoPreSessionSmartAction;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/smartaction/factory/SmartActionsFactory;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class SmartActionsFactory {
    public static final SmartActionsFactory a = new SmartActionsFactory();
    public static final HashMap b = MapsKt.hashMapOf(new Pair[]{TuplesKt.to(VerificationPreSessionSmartAction.class, new VerificationPreSessionSmartAction(0)), TuplesKt.to(PhotoPreSessionSmartAction.class, new PhotoPreSessionSmartAction(0)), TuplesKt.to(VideoPreSessionSmartAction.class, new VideoPreSessionSmartAction(0)), TuplesKt.to(TextPreSessionSmartAction.class, new TextPreSessionSmartAction(0))});

    public static PreSessionSmartAction a(Class cls) {
        Intrinsics.checkNotNullParameter(cls, "clazz");
        Object obj = b.get(cls);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
        return (PreSessionSmartAction) obj;
    }
}

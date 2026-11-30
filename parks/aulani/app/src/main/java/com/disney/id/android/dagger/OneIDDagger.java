package com.disney.id.android.dagger;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OneIDDagger.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0001J\b\u0010\b\u001a\u00020\tH\u0001J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0004H\u0001R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/id/android/dagger/OneIDDagger;", "", "()V", "component", "Lcom/disney/id/android/dagger/OneIDComponent;", "testing", "", "getComponent", "resetComponent", "", "setComponent", "OneID_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class OneIDDagger {
    public static final OneIDDagger INSTANCE = new OneIDDagger();
    private static OneIDComponent component;
    private static boolean testing;

    private OneIDDagger() {
    }

    static {
        resetComponent();
    }

    @JvmStatic
    public static final void resetComponent() {
        if (testing) {
            return;
        }
        OneIDComponent oneIDComponentBuild = DaggerOneIDComponent.builder().oneIDModule(new OneIDModule()).build();
        Intrinsics.checkNotNullExpressionValue(oneIDComponentBuild, "build(...)");
        component = oneIDComponentBuild;
    }

    @JvmStatic
    public static final OneIDComponent getComponent() {
        OneIDComponent oneIDComponent = component;
        if (oneIDComponent != null) {
            return oneIDComponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("component");
        return null;
    }

    @JvmStatic
    public static final void setComponent(OneIDComponent component2) {
        Intrinsics.checkNotNullParameter(component2, "component");
        testing = true;
        component = component2;
    }
}

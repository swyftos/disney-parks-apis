package com.disney.id.android.dagger;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OneIDDagger.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/id/android/dagger/OneIDDagger;", "", "<init>", "()V", "", "resetComponent", "Lcom/disney/id/android/dagger/OneIDComponent;", "getComponent", "()Lcom/disney/id/android/dagger/OneIDComponent;", "component", "Lcom/disney/id/android/dagger/OneIDComponent;", "", "testing", "Z", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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
    @JvmName(name = "resetComponent")
    public static final void resetComponent() {
        if (testing) {
            return;
        }
        OneIDComponent oneIDComponentBuild = DaggerOneIDComponent.builder().oneIDModule(new OneIDModule()).build();
        Intrinsics.checkNotNullExpressionValue(oneIDComponentBuild, "build(...)");
        component = oneIDComponentBuild;
    }

    @JvmStatic
    @JvmName(name = "getComponent")
    public static final OneIDComponent getComponent() {
        OneIDComponent oneIDComponent = component;
        if (oneIDComponent != null) {
            return oneIDComponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("component");
        return null;
    }
}

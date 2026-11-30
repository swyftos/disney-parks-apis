package com.disney.hkdlar.unity;

import android.app.Activity;
import com.couchbase.lite.internal.core.C4Constants;
import com.unity3d.player.IUnityPlayerLifecycleEvents;
import com.unity3d.player.UnityPlayer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/hkdlar/unity/HKDLARCustomUnityPlayer;", "Lcom/unity3d/player/UnityPlayer;", "context", "Landroid/app/Activity;", "upl", "Lcom/unity3d/player/IUnityPlayerLifecycleEvents;", "<init>", "(Landroid/app/Activity;Lcom/unity3d/player/IUnityPlayerLifecycleEvents;)V", "Companion", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HKDLARCustomUnityPlayer extends UnityPlayer {
    public static final String LOG_TAG = "CustomUnityPlayer";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HKDLARCustomUnityPlayer(Activity activity, IUnityPlayerLifecycleEvents iUnityPlayerLifecycleEvents) {
        super(activity, iUnityPlayerLifecycleEvents);
        Intrinsics.checkNotNullParameter(activity, "context");
        Intrinsics.checkNotNullParameter(iUnityPlayerLifecycleEvents, "upl");
    }
}

package com.disney.hkdlar.activities;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlar.R;
import com.disney.hkdlar.unity.HKDLARUnityUtils;
import com.unity3d.player.UnityPlayer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0003R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/hkdlar/activities/HKDLARUnityFragment;", "Ldagger/android/support/e;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", C4Constants.LogDomain.DEFAULT, "onDestroy", "onPause", "onResume", "Lcom/unity3d/player/UnityPlayer;", "mUnityPlayer", "Lcom/unity3d/player/UnityPlayer;", "Landroid/widget/FrameLayout;", "frameLayoutForUnity", "Landroid/widget/FrameLayout;", "Companion", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class HKDLARUnityFragment extends dagger.android.support.e {
    public static final String TAG = "HKDLARUnityFragment";
    private FrameLayout frameLayoutForUnity;
    private UnityPlayer mUnityPlayer;

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.mUnityPlayer = HKDLARUnityUtils.INSTANCE.getUnityPlayer();
        View viewInflate = inflater.inflate(R.layout.fragment_unity, container, false);
        View viewFindViewById = viewInflate.findViewById(R.id.fragment_unity);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById;
        this.frameLayoutForUnity = frameLayout;
        Intrinsics.checkNotNull(frameLayout);
        UnityPlayer unityPlayer = this.mUnityPlayer;
        Intrinsics.checkNotNull(unityPlayer);
        frameLayout.addView(unityPlayer.getView(), -1, -1);
        UnityPlayer unityPlayer2 = this.mUnityPlayer;
        Intrinsics.checkNotNull(unityPlayer2);
        unityPlayer2.requestFocus();
        UnityPlayer unityPlayer3 = this.mUnityPlayer;
        Intrinsics.checkNotNull(unityPlayer3);
        unityPlayer3.windowFocusChanged(true);
        return viewInflate;
    }

    public void onDestroy() {
        UnityPlayer unityPlayer = this.mUnityPlayer;
        Intrinsics.checkNotNull(unityPlayer);
        unityPlayer.quit();
        super/*androidx.fragment.app.Fragment*/.onDestroy();
    }

    public void onPause() {
        super/*androidx.fragment.app.Fragment*/.onPause();
        UnityPlayer unityPlayer = this.mUnityPlayer;
        Intrinsics.checkNotNull(unityPlayer);
        unityPlayer.pause();
    }

    public void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        UnityPlayer unityPlayer = this.mUnityPlayer;
        Intrinsics.checkNotNull(unityPlayer);
        unityPlayer.resume();
    }
}

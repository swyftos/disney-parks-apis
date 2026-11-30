package com.disney.hkdlar.activities;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlar.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/disney/hkdlar/activities/HKDLARLoadingFragment;", "Ldagger/android/support/e;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Companion", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HKDLARLoadingFragment extends dagger.android.support.e {
    public static final String TAG = "HKDLARLoadingFragment";

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_unity_loading, container, false);
        String arWorld = HKDLARUnityActivity.INSTANCE.getArWorld();
        switch (arWorld.hashCode()) {
            case -1301881098:
                if (arWorld.equals("duffy_and_friends")) {
                    viewInflate.setBackgroundResource(R.drawable.common_background);
                    return viewInflate;
                }
                break;
            case -1266085216:
                if (arWorld.equals("frozen")) {
                    viewInflate.setBackgroundResource(R.drawable.wof_bg);
                    return viewInflate;
                }
                break;
            case -1232145092:
                if (arWorld.equals("frozenV2")) {
                    viewInflate.setBackgroundResource(R.drawable.fea_bg);
                    return viewInflate;
                }
                break;
            case -785012635:
                if (arWorld.equals("duffy_and_friends_v2")) {
                    viewInflate.setBackgroundResource(R.drawable.common_background);
                    return viewInflate;
                }
                break;
            case -702805654:
                if (arWorld.equals("frozen1stCollectible")) {
                    viewInflate.setBackgroundResource(R.drawable.imagextra_bg);
                    return viewInflate;
                }
                break;
            case -571084896:
                if (arWorld.equals("world_of_frozen_v2")) {
                    viewInflate.setBackgroundResource(R.drawable.fea_bg);
                    return viewInflate;
                }
                break;
            case -43558501:
                if (arWorld.equals("world_of_frozen")) {
                    viewInflate.setBackgroundResource(R.drawable.wof_bg);
                    return viewInflate;
                }
                break;
            case 95938952:
                if (arWorld.equals("duffy")) {
                    viewInflate.setBackgroundResource(R.drawable.common_background);
                    return viewInflate;
                }
                break;
            case 642082711:
                if (arWorld.equals("frozenEvent1")) {
                    viewInflate.setBackgroundResource(R.drawable.imagextra_bg);
                    return viewInflate;
                }
                break;
            case 642082712:
                if (arWorld.equals("frozenEvent2")) {
                    viewInflate.setBackgroundResource(R.drawable.imagextra_bg);
                    return viewInflate;
                }
                break;
            case 797607038:
                if (arWorld.equals("frozen1stAnniversary")) {
                    viewInflate.setBackgroundResource(R.drawable.imagextra_bg);
                    return viewInflate;
                }
                break;
            case 1754083021:
                if (arWorld.equals("magicalHeadband")) {
                    viewInflate.setBackgroundResource(R.drawable.bondxtra_bg);
                    return viewInflate;
                }
                break;
            case 1869954435:
                if (arWorld.equals("kaiTakEvent2")) {
                    viewInflate.setBackgroundResource(R.drawable.twenty_years_bg);
                    return viewInflate;
                }
                break;
            case 1999983759:
                if (arWorld.equals("kaiTakEvent")) {
                    viewInflate.setBackgroundResource(R.drawable.twenty_years_bg);
                    return viewInflate;
                }
                break;
        }
        viewInflate.setBackgroundResource(R.drawable.imagextra_bg);
        return viewInflate;
    }
}

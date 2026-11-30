package rh;

import android.os.Bundle;
import com.unity3d.player.UnityPlayerActivity;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class a extends UnityPlayerActivity {
    public static a a;

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a = this;
    }

    protected void onDestroy() {
        super.onDestroy();
        a = null;
    }
}

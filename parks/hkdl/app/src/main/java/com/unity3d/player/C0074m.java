package com.unity3d.player;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.assetpacks.AssetPackState;
import java.util.Map;

/* JADX INFO: renamed from: com.unity3d.player.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
final class C0074m implements OnCompleteListener {
    private IAssetPackManagerStatusQueryCallback a;
    private Looper b = Looper.myLooper();
    private String[] c;

    public C0074m(String[] strArr, IAssetPackManagerStatusQueryCallback iAssetPackManagerStatusQueryCallback) {
        this.a = iAssetPackManagerStatusQueryCallback;
        this.c = strArr;
    }

    public final void onComplete(Task task) {
        int errorCode;
        if (this.a == null) {
            return;
        }
        int i = 0;
        try {
            com.google.android.play.core.assetpacks.d dVar = (com.google.android.play.core.assetpacks.d) task.getResult();
            Map mapB = dVar.b();
            int size = mapB.size();
            String[] strArr = new String[size];
            int[] iArr = new int[size];
            int[] iArr2 = new int[size];
            for (AssetPackState assetPackState : mapB.values()) {
                strArr[i] = assetPackState.g();
                iArr[i] = assetPackState.h();
                iArr2[i] = assetPackState.e();
                i++;
            }
            new Handler(this.b).post(new RunnableC0072l(this.a, dVar.c(), strArr, iArr, iArr2));
        } catch (RuntimeExecutionException e) {
            e = e;
            String message = e.getMessage();
            String[] strArr2 = this.c;
            int length = strArr2.length;
            int i2 = 0;
            while (true) {
                int errorCode2 = -100;
                if (i2 >= length) {
                    String[] strArr3 = this.c;
                    int[] iArr3 = new int[strArr3.length];
                    int[] iArr4 = new int[strArr3.length];
                    for (int i3 = 0; i3 < this.c.length; i3++) {
                        iArr3[i3] = 0;
                        Throwable cause = e;
                        while (true) {
                            if (cause instanceof com.google.android.play.core.assetpacks.a) {
                                errorCode = ((com.google.android.play.core.assetpacks.a) cause).getErrorCode();
                                break;
                            }
                            cause = cause.getCause();
                            if (cause == null) {
                                errorCode = -100;
                                break;
                            }
                        }
                        iArr4[i3] = errorCode;
                    }
                    new Handler(this.b).post(new RunnableC0072l(this.a, 0L, this.c, iArr3, iArr4));
                    return;
                }
                String str = strArr2[i2];
                if (message.contains(str)) {
                    Handler handler = new Handler(this.b);
                    IAssetPackManagerStatusQueryCallback iAssetPackManagerStatusQueryCallback = this.a;
                    String[] strArr4 = {str};
                    int[] iArr5 = {0};
                    while (!(e instanceof com.google.android.play.core.assetpacks.a)) {
                        e = e.getCause();
                        if (e == null) {
                            handler.post(new RunnableC0072l(iAssetPackManagerStatusQueryCallback, 0L, strArr4, iArr5, new int[]{errorCode2}));
                            return;
                        }
                    }
                    errorCode2 = ((com.google.android.play.core.assetpacks.a) e).getErrorCode();
                    handler.post(new RunnableC0072l(iAssetPackManagerStatusQueryCallback, 0L, strArr4, iArr5, new int[]{errorCode2}));
                    return;
                }
                i2++;
            }
        }
    }
}

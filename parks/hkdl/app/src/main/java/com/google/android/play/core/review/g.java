package com.google.android.play.core.review;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import cb0.i;
import cb0.t;
import cb0.w;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
@SuppressLint({"RestrictedApi"})
public final class g {
    private static final i c = new i("ReviewService");
    t a;
    private final String b;

    public g(Context context) {
        this.b = context.getPackageName();
        if (w.a(context)) {
            this.a = new t(context, c, "com.google.android.finsky.inappreviewservice.InAppReviewService", new Intent("com.google.android.finsky.BIND_IN_APP_REVIEW_SERVICE").setPackage("com.android.vending"), bb0.c.a, null, null);
        }
    }

    public final Task a() {
        i iVar = c;
        iVar.d("requestInAppReview (%s)", this.b);
        if (this.a == null) {
            iVar.b("Play Store app is either not installed or not the official version", new Object[0]);
            return Tasks.forException(new bb0.a(-1));
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.a.p(new d(this, taskCompletionSource, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }
}

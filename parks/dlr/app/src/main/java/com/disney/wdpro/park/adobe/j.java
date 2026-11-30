package com.disney.wdpro.park.adobe;

import android.content.Context;
import com.disney.wdpro.commons.utils.x;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\r\u001a\u00020\u000b2#\u0010\f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/park/adobe/j;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "input", "", "onComplete", "c", "(Lkotlin/jvm/functions/Function1;)V", "f", "()Ljava/lang/String;", "token", "g", "(Ljava/lang/String;)V", "Landroid/content/Context;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @Inject
    public j(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(j jVar, Function1 function1, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        try {
            if (task.getResult() != null && task.isSuccessful()) {
                String str = (String) task.getResult();
                Intrinsics.checkNotNull(str);
                jVar.g(str);
                function1.invoke(str);
                return;
            }
            task.getException();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "e");
    }

    public final void c(@NotNull final Function1<? super String, Unit> onComplete) {
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        String strF = f();
        if (strF == null) {
            Intrinsics.checkNotNullExpressionValue(FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new OnCompleteListener() { // from class: com.disney.wdpro.park.adobe.h
                public final void onComplete(Task task) {
                    j.d(this.a, onComplete, task);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.disney.wdpro.park.adobe.i
                public final void onFailure(Exception exc) {
                    j.e(exc);
                }
            }), "run(...)");
        } else {
            onComplete.invoke(strF);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Nullable
    public final String f() {
        return x.e(this.context, "firebaseToken", (String) null);
    }

    public final void g(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        x.t(this.context, "firebaseToken", token);
    }
}

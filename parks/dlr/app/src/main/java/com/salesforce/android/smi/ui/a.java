package com.salesforce.android.smi.ui;

import ah0.d;
import ah0.f;
import android.content.Context;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatField;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ui0.c;
import ui0.i;
import ui0.j;
import ui0.l;
import vi0.k;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000 \b2\u00020\u0001:\u0001\bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0017¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R6\u0010\u001a\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0018\u00010\u00138&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010 \u001a\u00020\u001b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/salesforce/android/smi/ui/a;", "", "Landroid/content/Context;", "context", "Lah0/f;", "d", "(Landroid/content/Context;)Lah0/f;", "Lah0/d;", "a", "(Landroid/content/Context;)Lah0/d;", "Lkotlin/Function0;", "", "onExit", "b", "(Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "Lui0/j;", "getConfiguration", "()Lui0/j;", "configuration", "Lkotlin/Function1;", "", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "f", "()Lkotlin/jvm/functions/Function1;", "setPreChatFieldValueProvider", "(Lkotlin/jvm/functions/Function1;)V", "preChatFieldValueProvider", "Lui0/l;", "e", "()Lui0/l;", "c", "(Lui0/l;)V", "viewComponents", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    /* JADX INFO: renamed from: com.salesforce.android.smi.ui.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/salesforce/android/smi/ui/a$a;", "", "<init>", "()V", "Lui0/i;", "b", "Lui0/i;", "a", "()Lui0/i;", "Factory", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private static final i Factory = k.g;

        private Companion() {
        }

        @NotNull
        public final i a() {
            return Factory;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class b {
        public static void a(@NotNull a aVar, @NotNull Function0<Unit> function0, @Nullable m mVar, int i) {
            Intrinsics.checkNotNullParameter(function0, "onExit");
            mVar.s(2030371154);
            if (w.P()) {
                w.Y(2030371154, i, -1, "com.salesforce.android.smi.ui.UIClient.MessagingInAppUI (UIClient.kt:56)");
            }
            c.b(aVar, function0, mVar, ((i << 3) & 112) | ((i >> 3) & 14));
            if (w.P()) {
                w.X();
            }
            mVar.q();
        }
    }

    @NotNull
    d a(@NotNull Context context);

    void b(@NotNull Function0<Unit> function0, @Nullable m mVar, int i);

    void c(@NotNull l lVar);

    @NotNull
    f d(@NotNull Context context);

    @NotNull
    l e();

    @Nullable
    Function1<List<? extends PreChatField>, List<PreChatField>> f();

    @NotNull
    j getConfiguration();
}

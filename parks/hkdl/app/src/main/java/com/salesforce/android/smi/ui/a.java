package com.salesforce.android.smi.ui;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatField;
import java.util.List;
import kj0.c;
import kj0.i;
import kj0.j;
import kj0.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj0.k;
import rh0.e;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000 \r2\u00020\u0001:\u0001\rJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0017¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R6\u0010\u001a\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0018\u00010\u00138&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010 \u001a\u00020\u001b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/salesforce/android/smi/ui/a;", "", "Landroid/content/Context;", "context", "Lrh0/e;", "c", "(Landroid/content/Context;)Lrh0/e;", "Lrh0/d;", "b", "(Landroid/content/Context;)Lrh0/d;", "Lkotlin/Function0;", "", "onExit", "a", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Lkj0/j;", "getConfiguration", "()Lkj0/j;", "configuration", "Lkotlin/Function1;", "", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "e", "()Lkotlin/jvm/functions/Function1;", "setPreChatFieldValueProvider", "(Lkotlin/jvm/functions/Function1;)V", "preChatFieldValueProvider", "Lkj0/l;", "d", "()Lkj0/l;", "setViewComponents", "(Lkj0/l;)V", "viewComponents", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.a;

    /* JADX INFO: renamed from: com.salesforce.android.smi.ui.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/salesforce/android/smi/ui/a$a;", "", "<init>", "()V", "Lkj0/i;", "b", "Lkj0/i;", "a", "()Lkj0/i;", "Factory", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final i Factory = k.g;

        private Companion() {
        }

        public final i a() {
            return Factory;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class b {
        public static void a(a aVar, Function0<Unit> function0, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(function0, "onExit");
            composer.v(2030371154);
            if (d.P()) {
                d.Y(2030371154, i, -1, "com.salesforce.android.smi.ui.UIClient.MessagingInAppUI (UIClient.kt:56)");
            }
            c.b(aVar, function0, composer, ((i << 3) & 112) | ((i >> 3) & 14));
            if (d.P()) {
                d.X();
            }
            composer.t();
        }
    }

    void a(Function0<Unit> function0, Composer composer, int i);

    rh0.d b(Context context);

    e c(Context context);

    l d();

    Function1<List<? extends PreChatField>, List<PreChatField>> e();

    j getConfiguration();
}

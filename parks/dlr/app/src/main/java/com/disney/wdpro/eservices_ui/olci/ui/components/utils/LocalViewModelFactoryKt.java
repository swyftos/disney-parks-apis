package com.disney.wdpro.eservices_ui.olci.ui.components.utils;

import androidx.lifecycle.u1;
import com.disney.wdpro.eservices_ui.olci.ui.activities.DPayProcessBridge;
import com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import n1.h0;
import n1.w2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u001d\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00008\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0003\u001a\u0004\b\b\u0010\u0005\"\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00008\u0006¢\u0006\f\n\u0004\b\n\u0010\u0003\u001a\u0004\b\u000b\u0010\u0005¨\u0006\f"}, d2 = {"Ln1/w2;", "Landroidx/lifecycle/u1$c;", "LocalOlciViewModelFactory", "Ln1/w2;", "getLocalOlciViewModelFactory", "()Ln1/w2;", "Lcom/disney/wdpro/eservices_ui/olci/ui/activities/DPayProcessBridge;", "LocalPaymentBridge", "getLocalPaymentBridge", "Lcom/disney/wdpro/eservices_ui/olci/ui/activities/ResortCheckInActivity;", "LocalFragmentActivity", "getLocalFragmentActivity", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class LocalViewModelFactoryKt {

    @NotNull
    private static final w2<u1.c> LocalOlciViewModelFactory = h0.j(new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.utils.a
        public final Object invoke() {
            return LocalViewModelFactoryKt.LocalOlciViewModelFactory$lambda$0();
        }
    });

    @NotNull
    private static final w2<DPayProcessBridge> LocalPaymentBridge = h0.j(new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.utils.b
        public final Object invoke() {
            return LocalViewModelFactoryKt.LocalPaymentBridge$lambda$0();
        }
    });

    @NotNull
    private static final w2<ResortCheckInActivity> LocalFragmentActivity = h0.j(new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.utils.c
        public final Object invoke() {
            return LocalViewModelFactoryKt.LocalFragmentActivity$lambda$0();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final ResortCheckInActivity LocalFragmentActivity$lambda$0() {
        throw new IllegalStateException("ResortCheckInActivity reference not found");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1.c LocalOlciViewModelFactory$lambda$0() {
        throw new IllegalStateException("ViewModelFactory not instantiated.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DPayProcessBridge LocalPaymentBridge$lambda$0() {
        throw new IllegalStateException("DPayProcessBridge not instantiated.");
    }

    @NotNull
    public static final w2<ResortCheckInActivity> getLocalFragmentActivity() {
        return LocalFragmentActivity;
    }

    @NotNull
    public static final w2<u1.c> getLocalOlciViewModelFactory() {
        return LocalOlciViewModelFactory;
    }

    @NotNull
    public static final w2<DPayProcessBridge> getLocalPaymentBridge() {
        return LocalPaymentBridge;
    }
}

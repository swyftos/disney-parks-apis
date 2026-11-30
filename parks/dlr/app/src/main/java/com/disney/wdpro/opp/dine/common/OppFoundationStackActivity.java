package com.disney.wdpro.opp.dine.common;

import android.os.Bundle;
import android.view.View;
import com.disney.wdpro.support.widget.SnowballHeader;
import h70.g;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/OppFoundationStackActivity;", "Lcom/disney/wdpro/support/activities/f;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOppFoundationStackActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OppFoundationStackActivity.kt\ncom/disney/wdpro/opp/dine/common/OppFoundationStackActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,26:1\n1#2:27\n*E\n"})
public abstract class OppFoundationStackActivity extends com.disney.wdpro.support.activities.f {
    public static final int $stable = com.disney.wdpro.support.activities.f.$stable;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(OppFoundationStackActivity oppFoundationStackActivity) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(oppFoundationStackActivity.getStackComponent().getToolbar());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        SnowballHeader snowballHeader = (SnowballHeader) obj;
        if (snowballHeader != null) {
            cp.a.c(snowballHeader);
        }
    }

    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        View viewFindViewById = findViewById(g.toolbar_container);
        if (viewFindViewById != null) {
            viewFindViewById.post(new Runnable() { // from class: com.disney.wdpro.opp.dine.common.e
                @Override // java.lang.Runnable
                public final void run() {
                    OppFoundationStackActivity.onCreate$lambda$0(this.a);
                }
            });
        }
    }
}

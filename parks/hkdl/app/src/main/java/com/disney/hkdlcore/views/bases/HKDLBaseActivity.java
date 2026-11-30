package com.disney.hkdlcore.views.bases;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.activity.EdgeToEdge;
import androidx.activity.y0;
import androidx.core.view.e1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.constants.CoreConstant;
import com.disney.hkdlcore.views.interfaces.ViewBindingOwner;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import s9.a;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000=\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006*\u0001\u0015\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\b\u001a\u00020\u0007*\u00028\u0000H&¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0006R\"\u0010\u0010\u001a\u00028\u00008\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\tR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\u001f\u001a\u00020\u001e8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/disney/hkdlcore/views/bases/HKDLBaseActivity;", "Ls9/a;", "Binding", "Lcom/disney/wdpro/commons/d;", "Lcom/disney/hkdlcore/views/interfaces/ViewBindingOwner;", "<init>", "()V", C4Constants.LogDomain.DEFAULT, "onViewCreated", "(Ls9/a;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "observeViewModel", "binding", "Ls9/a;", "getBinding", "()Ls9/a;", "setBinding", "com/disney/hkdlcore/views/bases/HKDLBaseActivity$broadCastReceiver$1", "broadCastReceiver", "Lcom/disney/hkdlcore/views/bases/HKDLBaseActivity$broadCastReceiver$1;", "Landroid/content/IntentFilter;", "broadcastIntentFilter$delegate", "Lkotlin/Lazy;", "getBroadcastIntentFilter", "()Landroid/content/IntentFilter;", "broadcastIntentFilter", C4Constants.LogDomain.DEFAULT, "isEdgeToEdgeEnabled", "Z", "()Z", "setEdgeToEdgeEnabled", "(Z)V", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class HKDLBaseActivity<Binding extends s9.a> extends com.disney.wdpro.commons.d implements ViewBindingOwner<Binding> {
    public static final int $stable = 8;
    public Binding binding;
    private final HKDLBaseActivity$broadCastReceiver$1 broadCastReceiver = new BroadcastReceiver(this) { // from class: com.disney.hkdlcore.views.bases.HKDLBaseActivity$broadCastReceiver$1
        final /* synthetic */ HKDLBaseActivity<Binding> this$0;

        {
            this.this$0 = this;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context contxt, Intent intent) {
            if (intent != null) {
                intent.getSerializableExtra(CoreConstant.BROADCAST_ACTION_KEY);
            }
            if ((intent != null ? intent.getSerializableExtra(CoreConstant.BROADCAST_ACTION_KEY) : null) == CoreConstant.BroadcastAction.BROADCAST_BACK_TO_HOME) {
                this.this$0.finish();
            }
        }
    };

    /* JADX INFO: renamed from: broadcastIntentFilter$delegate, reason: from kotlin metadata */
    private final Lazy broadcastIntentFilter = LazyKt.lazy(new Function0() { // from class: com.disney.hkdlcore.views.bases.g
        public final Object invoke() {
            return HKDLBaseActivity.broadcastIntentFilter_delegate$lambda$0();
        }
    });
    private boolean isEdgeToEdgeEnabled = true;

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentFilter broadcastIntentFilter_delegate$lambda$0() {
        return new IntentFilter(CoreConstant.BROADCAST_INTENT_FILTER_ACTION);
    }

    private final IntentFilter getBroadcastIntentFilter() {
        return (IntentFilter) this.broadcastIntentFilter.getValue();
    }

    @Override // com.disney.hkdlcore.views.interfaces.ViewBindingOwner
    public Binding getBinding() {
        Binding binding = this.binding;
        if (binding != null) {
            return binding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    /* JADX INFO: renamed from: isEdgeToEdgeEnabled, reason: from getter */
    protected final boolean getIsEdgeToEdgeEnabled() {
        return this.isEdgeToEdgeEnabled;
    }

    public void observeViewModel() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LayoutInflater layoutInflater = getLayoutInflater();
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "getLayoutInflater(...)");
        setBinding(createViewBinding(layoutInflater));
        setContentView(getBinding().getRoot());
        onViewCreated(getBinding());
        if (this.isEdgeToEdgeEnabled) {
            EdgeToEdge.d(this, (y0) null, (y0) null, 3, (Object) null);
            bp.k.e(this, false, 1, (Object) null);
        }
        try {
            Result.Companion companion = Result.Companion;
            e1.c(getWindow(), false);
            getWindow().setNavigationBarColor((getResources().getConfiguration().uiMode & 48) == 32 ? -16777216 : -1);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        observeViewModel();
        w5.a.b(this).c(this.broadCastReceiver, new IntentFilter(CoreConstant.BROADCAST_INTENT_FILTER_ACTION));
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDestroy() {
        super/*androidx.appcompat.app.d*/.onDestroy();
        w5.a.b(this).e(this.broadCastReceiver);
    }

    public abstract void onViewCreated(Binding binding);

    @Override // com.disney.hkdlcore.views.interfaces.ViewBindingOwner
    public void setBinding(Binding binding) {
        Intrinsics.checkNotNullParameter(binding, "<set-?>");
        this.binding = binding;
    }

    protected final void setEdgeToEdgeEnabled(boolean z) {
        this.isEdgeToEdgeEnabled = z;
    }
}

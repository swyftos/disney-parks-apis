package com.disney.wdpro.park.activities;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.SpinnerAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.google.android.material.snackbar.Snackbar;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import w00.m6;
import x10.DebugRemoteConfig;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/disney/wdpro/park/activities/DebugRemoteConfigurationActivity;", "Landroidx/appcompat/app/d;", "<init>", "()V", "", "n2", "j2", "p2", "", "position", "r2", "(I)V", "g2", "i2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "onSupportNavigateUp", "()Z", "Ly20/u;", "secretConfig", "Ly20/u;", "f2", "()Ly20/u;", "setSecretConfig", "(Ly20/u;)V", "Lu10/a;", "binding", "Lu10/a;", "Lz00/b;", "adapter", "Lz00/b;", "", "Lx10/b;", "configurations", "Ljava/util/List;", "Companion", "a", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nDebugRemoteConfigurationActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugRemoteConfigurationActivity.kt\ncom/disney/wdpro/park/activities/DebugRemoteConfigurationActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,203:1\n1563#2:204\n1634#2,3:205\n*S KotlinDebug\n*F\n+ 1 DebugRemoteConfigurationActivity.kt\ncom/disney/wdpro/park/activities/DebugRemoteConfigurationActivity\n*L\n112#1:204\n112#1:205,3\n*E\n"})
public final class DebugRemoteConfigurationActivity extends androidx.appcompat.app.d implements TraceFieldInterface {
    public Trace _nr_trace;
    private z00.b adapter;
    private u10.a binding;
    private final List<DebugRemoteConfig> configurations = new ArrayList();

    @Inject
    public y20.u secretConfig;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/disney/wdpro/park/activities/DebugRemoteConfigurationActivity$b", "Landroidx/recyclerview/widget/l$h;", "Landroidx/recyclerview/widget/RecyclerView;", "rv", "Landroidx/recyclerview/widget/RecyclerView$f0;", "vh", "target", "", "onMove", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$f0;Landroidx/recyclerview/widget/RecyclerView$f0;)Z", "viewHolder", "", "direction", "", "onSwiped", "(Landroidx/recyclerview/widget/RecyclerView$f0;I)V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class b extends androidx.recyclerview.widget.l.h {
        b() {
            super(0, 12);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(DebugRemoteConfigurationActivity debugRemoteConfigurationActivity, int i, DebugRemoteConfig debugRemoteConfig, View view) {
            debugRemoteConfigurationActivity.configurations.add(i, debugRemoteConfig);
            z00.b bVar = debugRemoteConfigurationActivity.adapter;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                bVar = null;
            }
            bVar.notifyItemInserted(i);
            debugRemoteConfigurationActivity.i2();
        }

        public boolean onMove(RecyclerView rv, RecyclerView.f0 vh, RecyclerView.f0 target) {
            Intrinsics.checkNotNullParameter(rv, "rv");
            Intrinsics.checkNotNullParameter(vh, "vh");
            Intrinsics.checkNotNullParameter(target, "target");
            return false;
        }

        public void onSwiped(RecyclerView.f0 viewHolder, int direction) {
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            final int adapterPosition = viewHolder.getAdapterPosition();
            final DebugRemoteConfig debugRemoteConfig = (DebugRemoteConfig) DebugRemoteConfigurationActivity.this.configurations.remove(adapterPosition);
            z00.b bVar = DebugRemoteConfigurationActivity.this.adapter;
            u10.a aVar = null;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                bVar = null;
            }
            bVar.notifyItemRemoved(adapterPosition);
            DebugRemoteConfigurationActivity.this.i2();
            u10.a aVar2 = DebugRemoteConfigurationActivity.this.binding;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aVar = aVar2;
            }
            Snackbar snackbarJ0 = Snackbar.j0(aVar.getRoot(), "Configuration removed", 0);
            final DebugRemoteConfigurationActivity debugRemoteConfigurationActivity = DebugRemoteConfigurationActivity.this;
            snackbarJ0.l0("Undo", new View.OnClickListener() { // from class: com.disney.wdpro.park.activities.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DebugRemoteConfigurationActivity.b.d(debugRemoteConfigurationActivity, adapterPosition, debugRemoteConfig, view);
                }
            }).V();
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J7\u0010\u000b\u001a\u00020\n2\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u00020\n2\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/disney/wdpro/park/activities/DebugRemoteConfigurationActivity$c", "Landroid/widget/AdapterView$OnItemSelectedListener;", "Landroid/widget/AdapterView;", "parent", "Landroid/view/View;", "view", "", "position", "", "id", "", "onItemSelected", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "onNothingSelected", "(Landroid/widget/AdapterView;)V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class c implements AdapterView.OnItemSelectedListener {
        final /* synthetic */ u10.d $dialogBinding;
        final /* synthetic */ List<PredefinedDebugKeyEntry> $predefinedEntries;

        c(List<PredefinedDebugKeyEntry> list, u10.d dVar) {
            this.$predefinedEntries = list;
            this.$dialogBinding = dVar;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
            this.$dialogBinding.keyInputLayout.setVisibility(position == this.$predefinedEntries.size() ? 0 : 8);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> parent) {
        }
    }

    private final void g2() {
        this.configurations.clear();
        this.configurations.addAll(f2().G());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i2() {
        f2().i0(CollectionsKt.toList(this.configurations));
    }

    private final void j2() {
        u10.a aVar = this.binding;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        aVar.addButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.activities.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DebugRemoteConfigurationActivity.l2(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l2(DebugRemoteConfigurationActivity debugRemoteConfigurationActivity, View view) {
        debugRemoteConfigurationActivity.p2();
    }

    private final void n2() {
        this.adapter = new z00.b(this.configurations, new Function1() { // from class: com.disney.wdpro.park.activities.e
            public final Object invoke(Object obj) {
                return DebugRemoteConfigurationActivity.o2(this.a, ((Integer) obj).intValue());
            }
        });
        u10.a aVar = this.binding;
        u10.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        RecyclerView recyclerView = aVar.configurationsRecyclerView;
        z00.b bVar = this.adapter;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            bVar = null;
        }
        recyclerView.setAdapter(bVar);
        androidx.recyclerview.widget.l lVar = new androidx.recyclerview.widget.l(new b());
        u10.a aVar3 = this.binding;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aVar2 = aVar3;
        }
        lVar.e(aVar2.configurationsRecyclerView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o2(DebugRemoteConfigurationActivity debugRemoteConfigurationActivity, int i) {
        debugRemoteConfigurationActivity.r2(i);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void p2() {
        final u10.d dVarC = u10.d.c(LayoutInflater.from(this));
        Intrinsics.checkNotNullExpressionValue(dVarC, "inflate(...)");
        final List<PredefinedDebugKeyEntry> listA = z.INSTANCE.a();
        List<PredefinedDebugKeyEntry> list = listA;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (PredefinedDebugKeyEntry predefinedDebugKeyEntry : list) {
            String str = predefinedDebugKeyEntry.getKey() + "\n" + predefinedDebugKeyEntry.getDescription();
            SpannableString spannableString = new SpannableString(str);
            int length = predefinedDebugKeyEntry.getKey().length() + 1;
            spannableString.setSpan(new StyleSpan(2), length, str.length(), 33);
            spannableString.setSpan(new ForegroundColorSpan(-12303292), length, str.length(), 33);
            arrayList.add(spannableString);
        }
        ArrayAdapter arrayAdapter = new ArrayAdapter((Context) this, m6.item_debug_remote_config_spinner, CollectionsKt.plus(arrayList, CollectionsKt.listOf("Custom")));
        arrayAdapter.setDropDownViewResource(m6.item_debug_remote_config_spinner);
        dVarC.keySpinner.setAdapter((SpinnerAdapter) arrayAdapter);
        dVarC.keyInputLayout.setVisibility(8);
        dVarC.keySpinner.setOnItemSelectedListener(new c(listA, dVarC));
        new androidx.appcompat.app.c.a(this).setTitle("Add Configuration").setView(dVarC.getRoot()).p("Save", new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.park.activities.g
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DebugRemoteConfigurationActivity.q2(dVarC, listA, this, dialogInterface, i);
            }
        }).k("Cancel", (DialogInterface.OnClickListener) null).s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q2(u10.d dVar, List list, DebugRemoteConfigurationActivity debugRemoteConfigurationActivity, DialogInterface dialogInterface, int i) {
        int selectedItemPosition = dVar.keySpinner.getSelectedItemPosition();
        String strValueOf = selectedItemPosition == list.size() ? String.valueOf(dVar.keyEditText.getText()) : ((PredefinedDebugKeyEntry) list.get(selectedItemPosition)).getKey();
        String strValueOf2 = String.valueOf(dVar.valueEditText.getText());
        if (strValueOf.length() <= 0 || strValueOf2.length() <= 0) {
            return;
        }
        debugRemoteConfigurationActivity.configurations.add(new DebugRemoteConfig(strValueOf, strValueOf2));
        z00.b bVar = debugRemoteConfigurationActivity.adapter;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            bVar = null;
        }
        bVar.notifyItemInserted(debugRemoteConfigurationActivity.configurations.size() - 1);
        debugRemoteConfigurationActivity.i2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void r2(final int position) {
        DebugRemoteConfig debugRemoteConfig = this.configurations.get(position);
        final u10.d dVarC = u10.d.c(LayoutInflater.from(this));
        Intrinsics.checkNotNullExpressionValue(dVarC, "inflate(...)");
        dVarC.keySpinner.setVisibility(8);
        dVarC.keyInputLayout.setVisibility(0);
        dVarC.keyEditText.setText(debugRemoteConfig.getKey());
        dVarC.valueEditText.setText(debugRemoteConfig.getValue().toString());
        new androidx.appcompat.app.c.a(this).setTitle("Edit Configuration").setView(dVarC.getRoot()).p("Save", new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.park.activities.h
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DebugRemoteConfigurationActivity.s2(dVarC, this, position, dialogInterface, i);
            }
        }).k("Cancel", (DialogInterface.OnClickListener) null).s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s2(u10.d dVar, DebugRemoteConfigurationActivity debugRemoteConfigurationActivity, int i, DialogInterface dialogInterface, int i2) {
        String strValueOf = String.valueOf(dVar.keyEditText.getText());
        String strValueOf2 = String.valueOf(dVar.valueEditText.getText());
        if (strValueOf.length() <= 0 || strValueOf2.length() <= 0) {
            return;
        }
        debugRemoteConfigurationActivity.configurations.set(i, new DebugRemoteConfig(strValueOf, strValueOf2));
        z00.b bVar = debugRemoteConfigurationActivity.adapter;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            bVar = null;
        }
        bVar.notifyItemChanged(i);
        debugRemoteConfigurationActivity.i2();
    }

    public final y20.u f2() {
        y20.u uVar = this.secretConfig;
        if (uVar != null) {
            return uVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("secretConfig");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        TraceMachine.startTracing("DebugRemoteConfigurationActivity");
        u10.a aVar = null;
        try {
            TraceMachine.enterMethod(this._nr_trace, "DebugRemoteConfigurationActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "DebugRemoteConfigurationActivity#onCreate", (ArrayList) null);
        }
        cl0.a.a(this);
        super/*androidx.fragment.app.r*/.onCreate(savedInstanceState);
        u10.a aVarC = u10.a.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(aVarC, "inflate(...)");
        this.binding = aVarC;
        if (aVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aVar = aVarC;
        }
        setContentView(aVar.getRoot());
        androidx.appcompat.app.a supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.s(true);
        }
        g2();
        n2();
        j2();
        TraceMachine.exitMethod();
    }

    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}

package com.disney.commerce.hkdlcommercelib.features.collectable.dialog;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.l;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceCollectableSignInDialogFragmentBinding;
import com.disney.commerce.hkdlcommercelib.features.collectable.model.CollectableListItem;
import com.disney.hkdlcore.extensions.ViewKt;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/collectable/dialog/CollectableSignInDialogFragment;", "Landroidx/fragment/app/l;", "Lcom/disney/commerce/hkdlcommercelib/features/collectable/model/CollectableListItem;", "model", "Lcom/disney/commerce/hkdlcommercelib/features/collectable/dialog/CollectableSignInDialogFragmentListener;", "listener", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/features/collectable/model/CollectableListItem;Lcom/disney/commerce/hkdlcommercelib/features/collectable/dialog/CollectableSignInDialogFragmentListener;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Lcom/disney/commerce/hkdlcommercelib/features/collectable/model/CollectableListItem;", "getModel", "()Lcom/disney/commerce/hkdlcommercelib/features/collectable/model/CollectableListItem;", "Lcom/disney/commerce/hkdlcommercelib/features/collectable/dialog/CollectableSignInDialogFragmentListener;", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nCollectableSignInDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectableSignInDialogFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/collectable/dialog/CollectableSignInDialogFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,56:1\n1#2:57\n*E\n"})
public final class CollectableSignInDialogFragment extends l implements TraceFieldInterface {
    public Trace _nr_trace;
    private final CollectableSignInDialogFragmentListener listener;
    private final CollectableListItem model;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final String TAG = Reflection.getOrCreateKotlinClass(CollectableSignInDialogFragment.class).getQualifiedName();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/collectable/dialog/CollectableSignInDialogFragment$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "TAG", C4Constants.LogDomain.DEFAULT, "getTAG", "()Ljava/lang/String;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getTAG() {
            return CollectableSignInDialogFragment.TAG;
        }

        private Companion() {
        }
    }

    public CollectableSignInDialogFragment(CollectableListItem collectableListItem, CollectableSignInDialogFragmentListener collectableSignInDialogFragmentListener) {
        Intrinsics.checkNotNullParameter(collectableListItem, "model");
        Intrinsics.checkNotNullParameter(collectableSignInDialogFragmentListener, "listener");
        this.model = collectableListItem;
        this.listener = collectableSignInDialogFragmentListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$1(CollectableSignInDialogFragment collectableSignInDialogFragment, View view) {
        collectableSignInDialogFragment.dismiss();
        collectableSignInDialogFragment.listener.skip(collectableSignInDialogFragment.model);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$2(CollectableSignInDialogFragment collectableSignInDialogFragment, View view) {
        collectableSignInDialogFragment.dismiss();
        collectableSignInDialogFragment.listener.signIn(collectableSignInDialogFragment.model);
    }

    public final CollectableListItem getModel() {
        return this.model;
    }

    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.requestWindowFeature(1);
        return dialogOnCreateDialog;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Window window;
        try {
            TraceMachine.enterMethod(this._nr_trace, "CollectableSignInDialogFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "CollectableSignInDialogFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        CommerceCollectableSignInDialogFragmentBinding commerceCollectableSignInDialogFragmentBindingInflate = CommerceCollectableSignInDialogFragmentBinding.inflate(inflater, container, false);
        commerceCollectableSignInDialogFragmentBindingInflate.titleTextView.setText(ViewKt.localize((Fragment) this, "collectible_signin.title.text"));
        commerceCollectableSignInDialogFragmentBindingInflate.descTextView.setText(ViewKt.localize((Fragment) this, "collectible_signin.description.text"));
        commerceCollectableSignInDialogFragmentBindingInflate.playButton.setText(ViewKt.localize((Fragment) this, "collectible_signin.primary_button.text"));
        commerceCollectableSignInDialogFragmentBindingInflate.skipButton.setText(ViewKt.localize((Fragment) this, "collectible_signin.secondary_button.text"));
        commerceCollectableSignInDialogFragmentBindingInflate.crossButtonLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.dialog.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.dismiss();
            }
        });
        commerceCollectableSignInDialogFragmentBindingInflate.skipButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.dialog.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CollectableSignInDialogFragment.onCreateView$lambda$0$1(this.a, view);
            }
        });
        commerceCollectableSignInDialogFragmentBindingInflate.playButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.dialog.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CollectableSignInDialogFragment.onCreateView$lambda$0$2(this.a, view);
            }
        });
        Intrinsics.checkNotNullExpressionValue(commerceCollectableSignInDialogFragmentBindingInflate, "apply(...)");
        CardView root = commerceCollectableSignInDialogFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        TraceMachine.exitMethod();
        return root;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }
}

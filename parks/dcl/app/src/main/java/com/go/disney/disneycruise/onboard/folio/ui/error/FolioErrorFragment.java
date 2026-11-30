package com.go.disney.disneycruise.onboard.folio.ui.error;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.common.view.MessageWithIconView;
import com.go.disney.disneycruise.onboard.folio.R;
import com.go.disney.disneycruise.onboard.folio.ui.FolioActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FolioErrorFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/error/FolioErrorFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "<init>", "()V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Companion", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFolioErrorFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FolioErrorFragment.kt\ncom/go/disney/disneycruise/onboard/folio/ui/error/FolioErrorFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,56:1\n1#2:57\n*E\n"})
public final class FolioErrorFragment extends DclFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String ERROR_MESSAGE = "errorMessage";
    private static final String ORDER_TITLE = "orderTitle";

    @Override // com.disney.wdpro.commons.navigation.NavigationExecutor
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_folio_error, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentActivity activity = getActivity();
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString(ORDER_TITLE);
            if (string != null && (activity instanceof FolioActivity)) {
                ((FolioActivity) activity).setFolioTitle(string, true);
            }
            String string2 = arguments.getString("errorMessage");
            if (string2 != null) {
                ((MessageWithIconView) view).setMessageText(string2);
            }
        }
    }

    /* JADX INFO: compiled from: FolioErrorFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/error/FolioErrorFragment$Companion;", "", "<init>", "()V", "ORDER_TITLE", "", "ERROR_MESSAGE", "newInstance", "Lcom/go/disney/disneycruise/onboard/folio/ui/error/FolioErrorFragment;", FolioErrorFragment.ORDER_TITLE, "errorMessage", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ FolioErrorFragment newInstance$default(Companion companion, String str, String str2, int i, Object obj) {
            if ((i & 2) != 0) {
                str2 = null;
            }
            return companion.newInstance(str, str2);
        }

        public final FolioErrorFragment newInstance(String orderTitle, String errorMessage) {
            Intrinsics.checkNotNullParameter(orderTitle, "orderTitle");
            FolioErrorFragment folioErrorFragment = new FolioErrorFragment();
            Bundle bundle = new Bundle();
            bundle.putString(FolioErrorFragment.ORDER_TITLE, orderTitle);
            bundle.putString("errorMessage", errorMessage);
            folioErrorFragment.setArguments(bundle);
            return folioErrorFragment;
        }
    }
}

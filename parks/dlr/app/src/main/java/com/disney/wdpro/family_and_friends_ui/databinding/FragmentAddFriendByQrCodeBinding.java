package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.family_and_friends_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FragmentAddFriendByQrCodeBinding implements a {
    public final FragmentAddFriendByQrCodeManualEntrySectionBinding qrCodeManualEntrySection;
    public final FragmentAddFriendByQrCodeScannerSectionBinding qrCodeScannerSection;
    private final FrameLayout rootView;

    private FragmentAddFriendByQrCodeBinding(FrameLayout frameLayout, FragmentAddFriendByQrCodeManualEntrySectionBinding fragmentAddFriendByQrCodeManualEntrySectionBinding, FragmentAddFriendByQrCodeScannerSectionBinding fragmentAddFriendByQrCodeScannerSectionBinding) {
        this.rootView = frameLayout;
        this.qrCodeManualEntrySection = fragmentAddFriendByQrCodeManualEntrySectionBinding;
        this.qrCodeScannerSection = fragmentAddFriendByQrCodeScannerSectionBinding;
    }

    public static FragmentAddFriendByQrCodeBinding bind(View view) {
        int i = R.id.qr_code_manual_entry_section;
        View viewA = b.a(view, i);
        if (viewA != null) {
            FragmentAddFriendByQrCodeManualEntrySectionBinding fragmentAddFriendByQrCodeManualEntrySectionBindingBind = FragmentAddFriendByQrCodeManualEntrySectionBinding.bind(viewA);
            int i2 = R.id.qr_code_scanner_section;
            View viewA2 = b.a(view, i2);
            if (viewA2 != null) {
                return new FragmentAddFriendByQrCodeBinding((FrameLayout) view, fragmentAddFriendByQrCodeManualEntrySectionBindingBind, FragmentAddFriendByQrCodeScannerSectionBinding.bind(viewA2));
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentAddFriendByQrCodeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentAddFriendByQrCodeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_add_friend_by_qr_code, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}

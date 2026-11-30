package com.disney.hkdlprofile.extension;

import android.content.Context;
import androidx.core.content.a;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlprofile.databinding.ProfileEmptyViewBinding;
import com.disney.hkdlprofile.weblogin.EmptyStatus;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.support.views.HyperionButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"set", "", "Lcom/disney/hkdlprofile/databinding/ProfileEmptyViewBinding;", UXProxyConstants.SemanticAction.STATUS_KEY, "Lcom/disney/hkdlprofile/weblogin/EmptyStatus;", "hkdlprofile_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ViewXKt {
    public static final void set(ProfileEmptyViewBinding profileEmptyViewBinding, EmptyStatus emptyStatus) {
        Intrinsics.checkNotNullParameter(profileEmptyViewBinding, "<this>");
        Intrinsics.checkNotNullParameter(emptyStatus, UXProxyConstants.SemanticAction.STATUS_KEY);
        Context context = profileEmptyViewBinding.getRoot().getContext();
        profileEmptyViewBinding.imgEmpty.setImageDrawable(a.getDrawable(context, emptyStatus.getDrawableID()));
        HyperionButton hyperionButton = profileEmptyViewBinding.btnAction;
        Intrinsics.checkNotNull(context);
        String action = emptyStatus.getAction();
        if (action == null) {
            action = "";
        }
        hyperionButton.setText(ViewKt.localize(context, action));
        Intrinsics.checkNotNull(hyperionButton);
        ViewKt.visibleGone(hyperionButton, emptyStatus.getAction() != null);
        profileEmptyViewBinding.tvEmptyTitle.setText(ViewKt.localize(context, emptyStatus.getTitle()));
        profileEmptyViewBinding.tvEmptyContent.setText(ViewKt.localize(context, emptyStatus.getContent()));
    }
}

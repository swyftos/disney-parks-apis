package com.disney.wdpro.family_and_friends_ui.util;

import android.widget.ImageView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.picasso.Picasso;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u001a%\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u0002H\u0002H\u0000¢\u0006\u0002\u0010\u0006\u001a-\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u0002H\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0000¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"loadInto", "", "T", "Landroid/widget/ImageView;", "", "view", "(Ljava/lang/String;Landroid/widget/ImageView;)V", ComposeSessionReplayConstants.CSS.PLACEHOLDER, "", "(Ljava/lang/String;Landroid/widget/ImageView;I)V", "family-and-friends-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class StringExKt {
    public static final <T extends ImageView> void loadInto(@Nullable String str, @NotNull T t) {
        Intrinsics.checkNotNullParameter(t, "view");
        com.bumptech.glide.b.t(t.getContext()).l(str).d().Y(R.drawable.default_avatar).z0(t);
    }

    public static final <T extends ImageView> void loadInto(@Nullable String str, @NotNull T t, int i) {
        Intrinsics.checkNotNullParameter(t, "view");
        Picasso.get().load(str).placeholder(i).error(i).fit().transform(new com.disney.wdpro.support.widget.b()).into(t);
    }
}

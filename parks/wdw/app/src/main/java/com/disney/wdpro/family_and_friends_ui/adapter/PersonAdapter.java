package com.disney.wdpro.family_and_friends_ui.adapter;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.adapter.PersonViewHolder;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.family_and_friends_ui.util.AccessibilityUtils;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.family_and_friends_ui.util.StringExKt;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005B\u0019\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bB\u0013\b\u0016\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\fJ\u0017\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00028\u0001H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\u0018\u0010\u001dR\"\u0010\u0007\u001a\u00020\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010\fR\"\u0010(\u001a\u00020'8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/PersonAdapter;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/PersonViewHolder;", "VH", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "T", "Lcom/disney/wdpro/commons/adapter/c;", "", "layoutResId", "Lcom/disney/wdpro/family_and_friends_ui/util/AccessibilityUtils$AccessibilityPositionAwareProvider;", "provider", "<init>", "(ILcom/disney/wdpro/family_and_friends_ui/util/AccessibilityUtils$AccessibilityPositionAwareProvider;)V", "(Lcom/disney/wdpro/family_and_friends_ui/util/AccessibilityUtils$AccessibilityPositionAwareProvider;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/family_and_friends_ui/adapter/PersonViewHolder;", "holder", "person", "", "onBindViewHolder", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/PersonViewHolder;Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;)V", "Landroid/widget/ImageView;", "imageView", "loadAvatar", "(Landroid/widget/ImageView;Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;)V", "", "avatarUrl", ComposeSessionReplayConstants.CSS.PLACEHOLDER, "(Landroid/widget/ImageView;Ljava/lang/String;I)V", "I", "getLayoutResId", "()I", "setLayoutResId", "(I)V", "Lcom/disney/wdpro/family_and_friends_ui/util/AccessibilityUtils$AccessibilityPositionAwareProvider;", "getProvider", "()Lcom/disney/wdpro/family_and_friends_ui/util/AccessibilityUtils$AccessibilityPositionAwareProvider;", "setProvider", "Landroid/content/Context;", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class PersonAdapter<VH extends PersonViewHolder, T extends UIPerson> implements com.disney.wdpro.commons.adapter.c<VH, T> {
    protected Context context;
    private int layoutResId;

    @Nullable
    private AccessibilityUtils.AccessibilityPositionAwareProvider provider;

    public PersonAdapter(int i, @Nullable AccessibilityUtils.AccessibilityPositionAwareProvider accessibilityPositionAwareProvider) {
        this.layoutResId = i;
        this.provider = accessibilityPositionAwareProvider;
    }

    @NotNull
    protected final Context getContext() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    protected final int getLayoutResId() {
        return this.layoutResId;
    }

    @Nullable
    protected final AccessibilityUtils.AccessibilityPositionAwareProvider getProvider() {
        return this.provider;
    }

    protected void loadAvatar(@NotNull ImageView imageView, @NotNull T person) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(person, "person");
        loadAvatar(imageView, person.getAvatarURL(), R.drawable.default_avatar);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    protected final void setContext(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }

    protected final void setLayoutResId(int i) {
        this.layoutResId = i;
    }

    protected final void setProvider(@Nullable AccessibilityUtils.AccessibilityPositionAwareProvider accessibilityPositionAwareProvider) {
        this.provider = accessibilityPositionAwareProvider;
    }

    protected final void loadAvatar(@NotNull ImageView imageView, @Nullable String avatarUrl, int placeholder) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        StringExKt.loadInto(avatarUrl, imageView, placeholder);
    }

    @Override // 
    @NotNull
    public VH onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return (VH) new PersonViewHolder(parent, this.layoutResId);
    }

    @Override // 
    public void onBindViewHolder(@NotNull VH holder, @NotNull T person) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(person, "person");
        Context context = holder.getFullNameTextView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setContext(context);
        loadAvatar(holder.getAvatarImageView(), person);
        String fullName = person.getFullName();
        if (person.getIsLoggedUser()) {
            fullName = ProfileGlueTextUtilsKt.resolveGlueTextFromRes(((RecyclerView.g0) holder).itemView.getContext(), R.array.fnf_fullname_with_me_label, fullName);
            ((RecyclerView.g0) holder).itemView.setClickable(false);
            ((RecyclerView.g0) holder).itemView.setFocusableInTouchMode(true);
        } else {
            ((RecyclerView.g0) holder).itemView.setClickable(true);
        }
        holder.getFullNameTextView().setText(fullName);
        holder.getAgeTextView().setVisibility(8);
        holder.getDescriptionTextView().setVisibility(8);
        TextView playIconTextView = holder.getPlayIconTextView();
        if (playIconTextView != null) {
            playIconTextView.setVisibility(8);
        }
        TextView qrCodeTextView = holder.getQrCodeTextView();
        if (qrCodeTextView != null) {
            qrCodeTextView.setVisibility(8);
        }
        holder.changeFade(person.getFade());
    }

    public PersonAdapter(@Nullable AccessibilityUtils.AccessibilityPositionAwareProvider accessibilityPositionAwareProvider) {
        this(R.layout.item_friend, accessibilityPositionAwareProvider);
    }
}

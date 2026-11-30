package com.disney.wdpro.family_and_friends_ui.ui.fragment.base;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t4.e;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J&\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0019\u001a\u00020\tH\u0016J\u000e\u0010\u001a\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/NoLayoutInteractionFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/FriendBaseFragment;", "<init>", "()V", "layoutResourceId", "", "screenTitleResourceId", "headerContentDescriptionResourceId", "analyticsPage", "", "headerTitle", "getHeaderTitle", "()Ljava/lang/String;", "headerContentDescription", "getHeaderContentDescription", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "getAnalyticsPageName", "setAnalyticsPageName", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class NoLayoutInteractionFragment extends FriendBaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String LAYOUT_RESOURCE_KEY = "LAYOUT_RESOURCE_ID";

    @NotNull
    public static final String SCREEN_CONTENT_DESCRIPTION = "SCREEN_CONTENT_DESCRIPTION";

    @NotNull
    public static final String SCREEN_TITLE_KEY = "SCREEN_TITLE_ID";

    @NotNull
    private String analyticsPage = "ignore";
    private int headerContentDescriptionResourceId;
    private int layoutResourceId;
    private int screenTitleResourceId;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/NoLayoutInteractionFragment$Companion;", "", "<init>", "()V", "LAYOUT_RESOURCE_KEY", "", "SCREEN_TITLE_KEY", NoLayoutInteractionFragment.SCREEN_CONTENT_DESCRIPTION, "newInstance", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/NoLayoutInteractionFragment;", "layoutResId", "", "titleResId", "contentDescriptionResId", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final NoLayoutInteractionFragment newInstance(int layoutResId, int titleResId, int contentDescriptionResId) {
            NoLayoutInteractionFragment noLayoutInteractionFragment = new NoLayoutInteractionFragment();
            noLayoutInteractionFragment.setArguments(e.a(new Pair[]{TuplesKt.to(NoLayoutInteractionFragment.LAYOUT_RESOURCE_KEY, Integer.valueOf(layoutResId)), TuplesKt.to(NoLayoutInteractionFragment.SCREEN_TITLE_KEY, Integer.valueOf(titleResId)), TuplesKt.to(NoLayoutInteractionFragment.SCREEN_CONTENT_DESCRIPTION, Integer.valueOf(contentDescriptionResId))}));
            return noLayoutInteractionFragment;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final NoLayoutInteractionFragment newInstance(int i, int i2, int i3) {
        return INSTANCE.newInstance(i, i2, i3);
    }

    @NotNull
    /* JADX INFO: renamed from: getAnalyticsPageName, reason: from getter */
    public String getAnalyticsPage() {
        return this.analyticsPage;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    @NotNull
    protected String getHeaderContentDescription() {
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), this.headerContentDescriptionResourceId, new String[0]);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    @NotNull
    protected String getHeaderTitle() {
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), this.screenTitleResourceId, new String[0]);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle bundleRequireArguments = requireArguments();
        this.layoutResourceId = bundleRequireArguments.getInt(LAYOUT_RESOURCE_KEY);
        this.screenTitleResourceId = bundleRequireArguments.getInt(SCREEN_TITLE_KEY);
        this.headerContentDescriptionResourceId = bundleRequireArguments.getInt(SCREEN_CONTENT_DESCRIPTION);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(this.layoutResourceId, container, false);
    }

    public final void setAnalyticsPageName(@NotNull String analyticsPage) {
        Intrinsics.checkNotNullParameter(analyticsPage, "analyticsPage");
        this.analyticsPage = analyticsPage;
    }
}

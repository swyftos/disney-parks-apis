package com.disney.wdpro.family_and_friends_ui.ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.family_and_friends_ui.R;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0014J\b\u0010\u001a\u001a\u00020\u0019H\u0014J\u0010\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0007H\u0002J\u0010\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0007H\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0007X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00018DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/ExpandableContainerWithHeader;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/ExpandableLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "layoutResId", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "expandableHeaderContainer", "Landroid/widget/FrameLayout;", "containerHeaderFireExpandActions", "", "headerResourceId", "expandableContentResourceId", "getExpandableContentResourceId", "()I", "setExpandableContentResourceId", "(I)V", "expandableLayout", "getExpandableLayout", "()Lcom/disney/wdpro/family_and_friends_ui/ui/view/ExpandableLayout;", "extractArgs", "", "init", "setHeaderView", "layoutResourceId", "setExpandableView", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ExpandableContainerWithHeader extends ExpandableLayout {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int NO_RESOURCE_FOUND = -1;
    private boolean containerHeaderFireExpandActions;
    private int expandableContentResourceId;
    private FrameLayout expandableHeaderContainer;
    private int headerResourceId;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u00020\u00058\u0004X\u0085D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/ExpandableContainerWithHeader$Companion;", "", "<init>", "()V", "NO_RESOURCE_FOUND", "", "getNO_RESOURCE_FOUND$annotations", "getNO_RESOURCE_FOUND", "()I", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        protected static /* synthetic */ void getNO_RESOURCE_FOUND$annotations() {
        }

        protected final int getNO_RESOURCE_FOUND() {
            return ExpandableContainerWithHeader.NO_RESOURCE_FOUND;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExpandableContainerWithHeader(@NotNull Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    protected static final int getNO_RESOURCE_FOUND() {
        return INSTANCE.getNO_RESOURCE_FOUND();
    }

    private final void setExpandableView(int layoutResourceId) {
        if (getExpandableContainer().getChildCount() > 0) {
            getExpandableContainer().removeAllViews();
        }
        getInflaterService().inflate(layoutResourceId, (ViewGroup) getExpandableContainer(), true);
    }

    private final void setHeaderView(int layoutResourceId) {
        FrameLayout frameLayout = this.expandableHeaderContainer;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expandableHeaderContainer");
            frameLayout = null;
        }
        if (frameLayout.getChildCount() > 0) {
            getExpandableContainer().removeAllViews();
        }
        LayoutInflater inflaterService = getInflaterService();
        FrameLayout frameLayout3 = this.expandableHeaderContainer;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expandableHeaderContainer");
        } else {
            frameLayout2 = frameLayout3;
        }
        inflaterService.inflate(layoutResourceId, (ViewGroup) frameLayout2, true);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableLayout
    protected void extractArgs(@Nullable AttributeSet attrs) {
        super.extractArgs(attrs);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.ExpandableContainerWithHeader, 0, 0);
        int i = R.styleable.ExpandableContainerWithHeader_headerResourceId;
        int i2 = NO_RESOURCE_FOUND;
        this.headerResourceId = typedArrayObtainStyledAttributes.getResourceId(i, i2);
        this.expandableContentResourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.ExpandableContainerWithHeader_expandableContentResourceId, i2);
        this.containerHeaderFireExpandActions = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ExpandableContainerWithHeader_headerContainerFiresExpandActions, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    protected final int getExpandableContentResourceId() {
        return this.expandableContentResourceId;
    }

    @NotNull
    protected final ExpandableLayout getExpandableLayout() {
        FrameLayout expandableContainer = getExpandableContainer();
        Intrinsics.checkNotNull(expandableContainer, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableLayout");
        return (ExpandableLayout) expandableContainer;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableLayout
    protected void init() {
        super.init();
        View viewFindViewById = findViewById(R.id.expandable_visible_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.expandableHeaderContainer = (FrameLayout) viewFindViewById;
        int i = this.headerResourceId;
        int i2 = NO_RESOURCE_FOUND;
        if (i != i2) {
            setHeaderView(i);
        }
        int i3 = this.expandableContentResourceId;
        if (i3 != i2) {
            setExpandableView(i3);
        }
        if (this.containerHeaderFireExpandActions) {
            ExpandableLayout expandableLayout = getExpandableLayout();
            FrameLayout frameLayout = this.expandableHeaderContainer;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("expandableHeaderContainer");
                frameLayout = null;
            }
            expandableLayout.setViewToFireExpandCollapseActions(frameLayout);
        }
    }

    protected final void setExpandableContentResourceId(int i) {
        this.expandableContentResourceId = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExpandableContainerWithHeader(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExpandableContainerWithHeader(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExpandableContainerWithHeader(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ExpandableContainerWithHeader(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? R.layout.custom_expandable_container_with_header : i2);
    }
}

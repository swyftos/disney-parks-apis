package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.R;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.CollapsibleActionView;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.GravityCompat;
import androidx.core.view.MenuHost;
import androidx.core.view.MenuHostHelper;
import androidx.core.view.MenuProvider;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public class Toolbar extends ViewGroup implements MenuHost {
    private static final String TAG = "Toolbar";
    private MenuPresenter.Callback mActionMenuPresenterCallback;
    private OnBackInvokedCallback mBackInvokedCallback;
    private boolean mBackInvokedCallbackEnabled;
    private OnBackInvokedDispatcher mBackInvokedDispatcher;
    int mButtonGravity;
    ImageButton mCollapseButtonView;
    private CharSequence mCollapseDescription;
    private Drawable mCollapseIcon;
    private boolean mCollapsible;
    private int mContentInsetEndWithActions;
    private int mContentInsetStartWithNavigation;
    private RtlSpacingHelper mContentInsets;
    private boolean mEatingHover;
    private boolean mEatingTouch;
    View mExpandedActionView;
    private ExpandedActionViewMenuPresenter mExpandedMenuPresenter;
    private int mGravity;
    private final ArrayList<View> mHiddenViews;
    private ImageView mLogoView;
    private int mMaxButtonHeight;
    MenuBuilder.Callback mMenuBuilderCallback;
    final MenuHostHelper mMenuHostHelper;
    ActionMenuView mMenuView;
    private final ActionMenuView.OnMenuItemClickListener mMenuViewItemClickListener;
    private ImageButton mNavButtonView;
    OnMenuItemClickListener mOnMenuItemClickListener;
    private ActionMenuPresenter mOuterActionMenuPresenter;
    private Context mPopupContext;
    private int mPopupTheme;
    private ArrayList<MenuItem> mProvidedMenuItems;
    private final Runnable mShowOverflowMenuRunnable;
    private CharSequence mSubtitleText;
    private int mSubtitleTextAppearance;
    private ColorStateList mSubtitleTextColor;
    private TextView mSubtitleTextView;
    private final int[] mTempMargins;
    private final ArrayList<View> mTempViews;
    private int mTitleMarginBottom;
    private int mTitleMarginEnd;
    private int mTitleMarginStart;
    private int mTitleMarginTop;
    private CharSequence mTitleText;
    private int mTitleTextAppearance;
    private ColorStateList mTitleTextColor;
    private TextView mTitleTextView;
    private ToolbarWidgetWrapper mWrapper;

    static class Api33Impl {
        private Api33Impl() {
        }

        static void tryRegisterOnBackInvokedCallback(Object r1, Object r2) {
            ((OnBackInvokedDispatcher) r1).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) r2);
        }

        static void tryUnregisterOnBackInvokedCallback(Object r0, Object r1) {
            ((OnBackInvokedDispatcher) r0).unregisterOnBackInvokedCallback((OnBackInvokedCallback) r1);
        }

        static OnBackInvokedDispatcher findOnBackInvokedDispatcher(View r0) {
            return r0.findOnBackInvokedDispatcher();
        }

        static OnBackInvokedCallback newOnBackInvokedCallback(final Runnable r1) {
            Objects.requireNonNull(r1);
            return new Toolbar$Api33Impl$$ExternalSyntheticLambda0(r1);
        }
    }

    private class ExpandedActionViewMenuPresenter implements MenuPresenter {
        MenuItemImpl mCurrentExpandedItem;
        MenuBuilder mMenu;
        final /* synthetic */ Toolbar this$0;

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public boolean flagActionItems() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public int getId() {
            return 0;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public MenuView getMenuView(ViewGroup r1) {
            return null;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public void onCloseMenu(MenuBuilder r1, boolean r2) {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public void onRestoreInstanceState(Parcelable r1) {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public Parcelable onSaveInstanceState() {
            return null;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public boolean onSubMenuSelected(SubMenuBuilder r1) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public void setCallback(MenuPresenter.Callback r1) {
        }

        ExpandedActionViewMenuPresenter(Toolbar r1) {
            this.this$0 = r1;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public void initForMenu(Context r2, MenuBuilder r3) {
            MenuBuilder r4 = this.mMenu;
            if (r4 == null) goto L7;
            MenuItemImpl r0 = this.mCurrentExpandedItem;
            if (r0 == null) goto L7;
            r4.collapseItemActionView(r0);
        L7:
            this.mMenu = r3;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public void updateMenuView(boolean r4) {
            if (this.mCurrentExpandedItem == null) goto L16;
            MenuBuilder r5 = this.mMenu;
            if (r5 == null) goto L12;
            int r6 = r5.size();
            int r0 = 0;
        L7:
            if (r0 >= r6) goto L12;
            if (this.mMenu.getItem(r0) == this.mCurrentExpandedItem) goto L10;
            r0 = r0 + 1;
            goto L7
        L10:
            return;
        L12:
            collapseItemActionView(this.mMenu, this.mCurrentExpandedItem);
            return;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public boolean expandItemActionView(MenuBuilder r3, MenuItemImpl r4) {
            this.this$0.ensureCollapseButtonView();
            ViewParent r5 = this.this$0.mCollapseButtonView.getParent();
            Toolbar r0 = this.this$0;
            if (r5 != r0) goto L5;
        L8:
            Toolbar r6 = this.this$0;
            r6.mExpandedActionView = r4.getActionView();
            this.mCurrentExpandedItem = r4;
            ViewParent r7 = this.this$0.mExpandedActionView.getParent();
            Toolbar r1 = this.this$0;
            if (r7 != r1) goto L11;
        L14:
            this.this$0.removeChildrenForExpandedActionView();
            this.this$0.requestLayout();
            r4.setActionViewExpanded(true);
            if ((this.this$0.mExpandedActionView instanceof CollapsibleActionView) == false) goto L17;
            ((CollapsibleActionView) this.this$0.mExpandedActionView).onActionViewExpanded();
        L17:
            this.this$0.updateBackInvokedCallbackState();
            return true;
        L11:
            if ((r7 instanceof ViewGroup) == false) goto L13;
            ((ViewGroup) r7).removeView(r1.mExpandedActionView);
        L13:
            LayoutParams r8 = this.this$0.generateDefaultLayoutParams();
            r8.gravity = (this.this$0.mButtonGravity & 112) | GravityCompat.START;
            r8.mViewType = 2;
            this.this$0.mExpandedActionView.setLayoutParams(r8);
            Toolbar r9 = this.this$0;
            r9.addView(r9.mExpandedActionView);
            goto L14
        L5:
            if ((r5 instanceof ViewGroup) == false) goto L7;
            ((ViewGroup) r5).removeView(r0.mCollapseButtonView);
        L7:
            Toolbar r10 = this.this$0;
            r10.addView(r10.mCollapseButtonView);
            goto L8
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public boolean collapseItemActionView(MenuBuilder r2, MenuItemImpl r3) {
            if ((this.this$0.mExpandedActionView instanceof CollapsibleActionView) == false) goto L5;
            ((CollapsibleActionView) this.this$0.mExpandedActionView).onActionViewCollapsed();
        L5:
            Toolbar r4 = this.this$0;
            r4.removeView(r4.mExpandedActionView);
            Toolbar r5 = this.this$0;
            r5.removeView(r5.mCollapseButtonView);
            this.this$0.mExpandedActionView = null;
            this.this$0.addChildrenForExpandedActionView();
            this.mCurrentExpandedItem = null;
            this.this$0.requestLayout();
            r3.setActionViewExpanded(false);
            this.this$0.updateBackInvokedCallbackState();
            return true;
        }
    }

    public final class InspectionCompanion implements android.view.inspector.InspectionCompanion<Toolbar> {
        private int mCollapseContentDescriptionId;
        private int mCollapseIconId;
        private int mContentInsetEndId;
        private int mContentInsetEndWithActionsId;
        private int mContentInsetLeftId;
        private int mContentInsetRightId;
        private int mContentInsetStartId;
        private int mContentInsetStartWithNavigationId;
        private int mLogoDescriptionId;
        private int mLogoId;
        private int mMenuId;
        private int mNavigationContentDescriptionId;
        private int mNavigationIconId;
        private int mPopupThemeId;
        private boolean mPropertiesMapped;
        private int mSubtitleId;
        private int mTitleId;
        private int mTitleMarginBottomId;
        private int mTitleMarginEndId;
        private int mTitleMarginStartId;
        private int mTitleMarginTopId;

        @Override // android.view.inspector.InspectionCompanion
        public /* bridge */ /* synthetic */ void readProperties(Toolbar r1, PropertyReader r2) {
            readProperties2(r1, r2);
        }

        public InspectionCompanion() {
            this.mPropertiesMapped = false;
        }

        @Override // android.view.inspector.InspectionCompanion
        public void mapProperties(PropertyMapper r3) {
            this.mCollapseContentDescriptionId = r3.mapObject("collapseContentDescription", R.attr.collapseContentDescription);
            this.mCollapseIconId = r3.mapObject("collapseIcon", R.attr.collapseIcon);
            this.mContentInsetEndId = r3.mapInt("contentInsetEnd", R.attr.contentInsetEnd);
            this.mContentInsetEndWithActionsId = r3.mapInt("contentInsetEndWithActions", R.attr.contentInsetEndWithActions);
            this.mContentInsetLeftId = r3.mapInt("contentInsetLeft", R.attr.contentInsetLeft);
            this.mContentInsetRightId = r3.mapInt("contentInsetRight", R.attr.contentInsetRight);
            this.mContentInsetStartId = r3.mapInt("contentInsetStart", R.attr.contentInsetStart);
            this.mContentInsetStartWithNavigationId = r3.mapInt("contentInsetStartWithNavigation", R.attr.contentInsetStartWithNavigation);
            this.mLogoId = r3.mapObject("logo", R.attr.logo);
            this.mLogoDescriptionId = r3.mapObject("logoDescription", R.attr.logoDescription);
            this.mMenuId = r3.mapObject("menu", R.attr.menu);
            this.mNavigationContentDescriptionId = r3.mapObject("navigationContentDescription", R.attr.navigationContentDescription);
            this.mNavigationIconId = r3.mapObject("navigationIcon", R.attr.navigationIcon);
            this.mPopupThemeId = r3.mapResourceId("popupTheme", R.attr.popupTheme);
            this.mSubtitleId = r3.mapObject("subtitle", R.attr.subtitle);
            this.mTitleId = r3.mapObject("title", R.attr.title);
            this.mTitleMarginBottomId = r3.mapInt("titleMarginBottom", R.attr.titleMarginBottom);
            this.mTitleMarginEndId = r3.mapInt("titleMarginEnd", R.attr.titleMarginEnd);
            this.mTitleMarginStartId = r3.mapInt("titleMarginStart", R.attr.titleMarginStart);
            this.mTitleMarginTopId = r3.mapInt("titleMarginTop", R.attr.titleMarginTop);
            this.mPropertiesMapped = true;
        }

        /* JADX INFO: renamed from: readProperties, reason: avoid collision after fix types in other method */
        public void readProperties2(Toolbar r3, PropertyReader r4) {
            if (this.mPropertiesMapped == false) goto L7;
            r4.readObject(this.mCollapseContentDescriptionId, r3.getCollapseContentDescription());
            r4.readObject(this.mCollapseIconId, r3.getCollapseIcon());
            r4.readInt(this.mContentInsetEndId, r3.getContentInsetEnd());
            r4.readInt(this.mContentInsetEndWithActionsId, r3.getContentInsetEndWithActions());
            r4.readInt(this.mContentInsetLeftId, r3.getContentInsetLeft());
            r4.readInt(this.mContentInsetRightId, r3.getContentInsetRight());
            r4.readInt(this.mContentInsetStartId, r3.getContentInsetStart());
            r4.readInt(this.mContentInsetStartWithNavigationId, r3.getContentInsetStartWithNavigation());
            r4.readObject(this.mLogoId, r3.getLogo());
            r4.readObject(this.mLogoDescriptionId, r3.getLogoDescription());
            r4.readObject(this.mMenuId, r3.getMenu());
            r4.readObject(this.mNavigationContentDescriptionId, r3.getNavigationContentDescription());
            r4.readObject(this.mNavigationIconId, r3.getNavigationIcon());
            r4.readResourceId(this.mPopupThemeId, r3.getPopupTheme());
            r4.readObject(this.mSubtitleId, r3.getSubtitle());
            r4.readObject(this.mTitleId, r3.getTitle());
            r4.readInt(this.mTitleMarginBottomId, r3.getTitleMarginBottom());
            r4.readInt(this.mTitleMarginEndId, r3.getTitleMarginEnd());
            r4.readInt(this.mTitleMarginStartId, r3.getTitleMarginStart());
            r4.readInt(this.mTitleMarginTopId, r3.getTitleMarginTop());
            return;
        L7:
            throw new android.view.inspector.InspectionCompanion.UninitializedPropertyMapException();
        }
    }

    public static class LayoutParams extends ActionBar.LayoutParams {
        static final int CUSTOM = 0;
        static final int EXPANDED = 2;
        static final int SYSTEM = 1;
        int mViewType;

        public LayoutParams(Context r1, AttributeSet r2) {
            super(r1, r2);
            this.mViewType = 0;
        }

        public LayoutParams(int r1, int r2) {
            super(r1, r2);
            this.mViewType = 0;
            this.gravity = 8388627;
        }

        public LayoutParams(int r1, int r2, int r3) {
            super(r1, r2);
            this.mViewType = 0;
            this.gravity = r3;
        }

        public LayoutParams(int r3) {
            this(-2, -1, r3);
        }

        public LayoutParams(LayoutParams r2) {
            super(r2);
            this.mViewType = 0;
            this.mViewType = r2.mViewType;
        }

        public LayoutParams(ActionBar.LayoutParams r1) {
            super(r1);
            this.mViewType = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams r2) {
            super(r2);
            this.mViewType = 0;
            copyMarginsFromCompat(r2);
        }

        public LayoutParams(ViewGroup.LayoutParams r1) {
            super(r1);
            this.mViewType = 0;
        }

        void copyMarginsFromCompat(ViewGroup.MarginLayoutParams r2) {
            this.leftMargin = r2.leftMargin;
            this.topMargin = r2.topMargin;
            this.rightMargin = r2.rightMargin;
            this.bottomMargin = r2.bottomMargin;
        }
    }

    public interface OnMenuItemClickListener {
        boolean onMenuItemClick(MenuItem r1);
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        int expandedMenuItemId;
        boolean isOverflowOpen;

        public SavedState(Parcel r2) {
            this(r2, null);
        }

        public SavedState(Parcel r1, ClassLoader r2) {
            super(r1, r2);
            this.expandedMenuItemId = r1.readInt();
            if (r1.readInt() == 0) goto L5;
            boolean r3 = true;
        L6:
            this.isOverflowOpen = r3;
            return;
        L5:
            r3 = false;
            goto L6
        }

        public SavedState(Parcelable r1) {
            super(r1);
        }

        public void writeToParcel(Parcel r1, int r2) {
            super.writeToParcel(r1, r2);
            r1.writeInt(this.expandedMenuItemId);
            r1.writeInt(this.isOverflowOpen ? 1 : 0);
        }

        static {
            CREATOR = new AnonymousClass1();
        }
    }

    @Override // android.view.ViewGroup
    protected /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return generateDefaultLayoutParams();
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet r1) {
        return generateLayoutParams(r1);
    }

    @Override // android.view.ViewGroup
    protected /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r1) {
        return generateLayoutParams(r1);
    }

    public Toolbar(Context r2) {
        this(r2, null);
    }

    public Toolbar(Context r2, AttributeSet r3) {
        this(r2, r3, R.attr.toolbarStyle);
    }

    public Toolbar(Context r11, AttributeSet r12, int r13) {
        super(r11, r12, r13);
        this.mGravity = 8388627;
        this.mTempViews = new ArrayList();
        this.mHiddenViews = new ArrayList();
        this.mTempMargins = new int[2];
        this.mMenuHostHelper = new MenuHostHelper(new Toolbar$$ExternalSyntheticLambda1(this));
        this.mProvidedMenuItems = new ArrayList();
        this.mMenuViewItemClickListener = new AnonymousClass1(this);
        this.mShowOverflowMenuRunnable = new AnonymousClass2(this);
        TintTypedArray r0 = TintTypedArray.obtainStyledAttributes(getContext(), r12, R.styleable.Toolbar, r13, 0);
        ViewCompat.saveAttributeDataForStyleable(this, r11, R.styleable.Toolbar, r12, r0.getWrappedTypeArray(), r13, 0);
        this.mTitleTextAppearance = r0.getResourceId(R.styleable.Toolbar_titleTextAppearance, 0);
        this.mSubtitleTextAppearance = r0.getResourceId(R.styleable.Toolbar_subtitleTextAppearance, 0);
        this.mGravity = r0.getInteger(R.styleable.Toolbar_android_gravity, this.mGravity);
        this.mButtonGravity = r0.getInteger(R.styleable.Toolbar_buttonGravity, 48);
        int r10 = r0.getDimensionPixelOffset(R.styleable.Toolbar_titleMargin, 0);
        if (r0.hasValue(R.styleable.Toolbar_titleMargins) == false) goto L5;
        r10 = r0.getDimensionPixelOffset(R.styleable.Toolbar_titleMargins, r10);
    L5:
        this.mTitleMarginBottom = r10;
        this.mTitleMarginTop = r10;
        this.mTitleMarginEnd = r10;
        this.mTitleMarginStart = r10;
        int r14 = r0.getDimensionPixelOffset(R.styleable.Toolbar_titleMarginStart, -1);
        if (r14 < 0) goto L8;
        this.mTitleMarginStart = r14;
    L8:
        int r15 = r0.getDimensionPixelOffset(R.styleable.Toolbar_titleMarginEnd, -1);
        if (r15 < 0) goto L11;
        this.mTitleMarginEnd = r15;
    L11:
        int r16 = r0.getDimensionPixelOffset(R.styleable.Toolbar_titleMarginTop, -1);
        if (r16 < 0) goto L14;
        this.mTitleMarginTop = r16;
    L14:
        int r17 = r0.getDimensionPixelOffset(R.styleable.Toolbar_titleMarginBottom, -1);
        if (r17 < 0) goto L17;
        this.mTitleMarginBottom = r17;
    L17:
        this.mMaxButtonHeight = r0.getDimensionPixelSize(R.styleable.Toolbar_maxButtonHeight, -1);
        int r18 = r0.getDimensionPixelOffset(R.styleable.Toolbar_contentInsetStart, Integer.MIN_VALUE);
        int r19 = r0.getDimensionPixelOffset(R.styleable.Toolbar_contentInsetEnd, Integer.MIN_VALUE);
        int r110 = r0.getDimensionPixelSize(R.styleable.Toolbar_contentInsetLeft, 0);
        int r1 = r0.getDimensionPixelSize(R.styleable.Toolbar_contentInsetRight, 0);
        ensureContentInsets();
        this.mContentInsets.setAbsolute(r110, r1);
        if (r18 != Integer.MIN_VALUE) goto L20;
        if (r19 != Integer.MIN_VALUE) goto L20;
    L21:
        this.mContentInsetStartWithNavigation = r0.getDimensionPixelOffset(R.styleable.Toolbar_contentInsetStartWithNavigation, Integer.MIN_VALUE);
        this.mContentInsetEndWithActions = r0.getDimensionPixelOffset(R.styleable.Toolbar_contentInsetEndWithActions, Integer.MIN_VALUE);
        this.mCollapseIcon = r0.getDrawable(R.styleable.Toolbar_collapseIcon);
        this.mCollapseDescription = r0.getText(R.styleable.Toolbar_collapseContentDescription);
        CharSequence r111 = r0.getText(R.styleable.Toolbar_title);
        if (TextUtils.isEmpty(r111) == true) goto L24;
        setTitle(r111);
    L24:
        CharSequence r112 = r0.getText(R.styleable.Toolbar_subtitle);
        if (TextUtils.isEmpty(r112) == true) goto L27;
        setSubtitle(r112);
    L27:
        this.mPopupContext = getContext();
        setPopupTheme(r0.getResourceId(R.styleable.Toolbar_popupTheme, 0));
        Drawable r113 = r0.getDrawable(R.styleable.Toolbar_navigationIcon);
        if (r113 == null) goto L30;
        setNavigationIcon(r113);
    L30:
        CharSequence r114 = r0.getText(R.styleable.Toolbar_navigationContentDescription);
        if (TextUtils.isEmpty(r114) == true) goto L33;
        setNavigationContentDescription(r114);
    L33:
        Drawable r115 = r0.getDrawable(R.styleable.Toolbar_logo);
        if (r115 == null) goto L36;
        setLogo(r115);
    L36:
        CharSequence r116 = r0.getText(R.styleable.Toolbar_logoDescription);
        if (TextUtils.isEmpty(r116) == true) goto L40;
        setLogoDescription(r116);
    L40:
        if (r0.hasValue(R.styleable.Toolbar_titleTextColor) == false) goto L43;
        setTitleTextColor(r0.getColorStateList(R.styleable.Toolbar_titleTextColor));
    L43:
        if (r0.hasValue(R.styleable.Toolbar_subtitleTextColor) == false) goto L46;
        setSubtitleTextColor(r0.getColorStateList(R.styleable.Toolbar_subtitleTextColor));
    L46:
        if (r0.hasValue(R.styleable.Toolbar_menu) == false) goto L48;
        inflateMenu(r0.getResourceId(R.styleable.Toolbar_menu, 0));
    L48:
        r0.recycle();
        return;
    L20:
        this.mContentInsets.setRelative(r18, r19);
        goto L21
    }

    public void setBackInvokedCallbackEnabled(boolean r2) {
        if (this.mBackInvokedCallbackEnabled == r2) goto L6;
        this.mBackInvokedCallbackEnabled = r2;
        updateBackInvokedCallbackState();
        return;
    }

    public boolean isBackInvokedCallbackEnabled() {
        return this.mBackInvokedCallbackEnabled;
    }

    public void setPopupTheme(int r3) {
        if (this.mPopupTheme == r3) goto L10;
        this.mPopupTheme = r3;
        if (r3 != 0) goto L8;
        this.mPopupContext = getContext();
        return;
    L8:
        this.mPopupContext = new ContextThemeWrapper(getContext(), r3);
        return;
    }

    public int getPopupTheme() {
        return this.mPopupTheme;
    }

    public void setTitleMargin(int r1, int r2, int r3, int r4) {
        this.mTitleMarginStart = r1;
        this.mTitleMarginTop = r2;
        this.mTitleMarginEnd = r3;
        this.mTitleMarginBottom = r4;
        requestLayout();
    }

    public int getTitleMarginStart() {
        return this.mTitleMarginStart;
    }

    public void setTitleMarginStart(int r1) {
        this.mTitleMarginStart = r1;
        requestLayout();
    }

    public int getTitleMarginTop() {
        return this.mTitleMarginTop;
    }

    public void setTitleMarginTop(int r1) {
        this.mTitleMarginTop = r1;
        requestLayout();
    }

    public int getTitleMarginEnd() {
        return this.mTitleMarginEnd;
    }

    public void setTitleMarginEnd(int r1) {
        this.mTitleMarginEnd = r1;
        requestLayout();
    }

    public int getTitleMarginBottom() {
        return this.mTitleMarginBottom;
    }

    public void setTitleMarginBottom(int r1) {
        this.mTitleMarginBottom = r1;
        requestLayout();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int r2) {
        super.onRtlPropertiesChanged(r2);
        ensureContentInsets();
        RtlSpacingHelper r1 = this.mContentInsets;
        boolean r0 = true;
        if (r2 == 1) goto L6;
        r0 = false;
    L6:
        r1.setDirection(r0);
    }

    public void setLogo(int r2) {
        setLogo(AppCompatResources.getDrawable(getContext(), r2));
    }

    public boolean canShowOverflowMenu() {
        if (getVisibility() != 0) goto L10;
        ActionMenuView r1 = this.mMenuView;
        if (r1 != null) goto L7;
        return false;
    L7:
        if (r1.isOverflowReserved() == false) goto L13;
        return true;
    L13:
        return false;
    L10:
        return false;
    }

    public boolean isOverflowMenuShowing() {
        ActionMenuView r0 = this.mMenuView;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.isOverflowMenuShowing() == false) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean isOverflowMenuShowPending() {
        ActionMenuView r0 = this.mMenuView;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.isOverflowMenuShowPending() == false) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean showOverflowMenu() {
        ActionMenuView r0 = this.mMenuView;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.showOverflowMenu() == false) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean hideOverflowMenu() {
        ActionMenuView r0 = this.mMenuView;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.hideOverflowMenu() == false) goto L10;
        return true;
    L10:
        return false;
    }

    public void setMenu(MenuBuilder r4, ActionMenuPresenter r5) {
        if (r4 == null) goto L4;
    L6:
        ensureMenuView();
        MenuBuilder r0 = this.mMenuView.peekMenu();
        if (r0 != r4) goto L9;
        return;
    L9:
        if (r0 == null) goto L12;
        r0.removeMenuPresenter(this.mOuterActionMenuPresenter);
        r0.removeMenuPresenter(this.mExpandedMenuPresenter);
    L12:
        if (this.mExpandedMenuPresenter != null) goto L14;
        this.mExpandedMenuPresenter = new ExpandedActionViewMenuPresenter(this);
    L14:
        r5.setExpandedActionViewsExclusive(true);
        if (r4 == null) goto L17;
        r4.addMenuPresenter(r5, this.mPopupContext);
        r4.addMenuPresenter(this.mExpandedMenuPresenter, this.mPopupContext);
    L18:
        this.mMenuView.setPopupTheme(this.mPopupTheme);
        this.mMenuView.setPresenter(r5);
        this.mOuterActionMenuPresenter = r5;
        updateBackInvokedCallbackState();
        return;
    L17:
        r5.initForMenu(this.mPopupContext, null);
        this.mExpandedMenuPresenter.initForMenu(this.mPopupContext, null);
        r5.updateMenuView(true);
        this.mExpandedMenuPresenter.updateMenuView(true);
        goto L18
    L4:
        if (this.mMenuView != null) goto L6;
    }

    public void dismissPopupMenus() {
        ActionMenuView r0 = this.mMenuView;
        if (r0 == null) goto L6;
        r0.dismissPopupMenus();
        return;
    }

    public boolean isTitleTruncated() {
        TextView r4 = this.mTitleTextView;
        if (r4 != null) goto L5;
        return false;
    L5:
        Layout r5 = r4.getLayout();
        if (r5 != null) goto L8;
        return false;
    L8:
        int r1 = r5.getLineCount();
        int r2 = 0;
    L9:
        if (r2 >= r1) goto L15;
        if (r5.getEllipsisCount(r2) > 0) goto L12;
        r2 = r2 + 1;
        goto L9
    L12:
        return true;
    L15:
        return false;
    }

    public void setLogo(Drawable r3) {
        if (r3 == null) goto L6;
        ensureLogoView();
        if (isChildOrHidden(this.mLogoView) == true) goto L11;
        addSystemView(this.mLogoView, true);
    L11:
        ImageView r2 = this.mLogoView;
        if (r2 == null) goto L15;
        r2.setImageDrawable(r3);
        return;
    L15:
        return;
    L6:
        ImageView r0 = this.mLogoView;
        if (r0 == null) goto L11;
        if (isChildOrHidden(r0) == false) goto L11;
        removeView(this.mLogoView);
        this.mHiddenViews.remove(this.mLogoView);
        goto L11
    }

    public Drawable getLogo() {
        ImageView r0 = this.mLogoView;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getDrawable();
    }

    public void setLogoDescription(int r2) {
        setLogoDescription(getContext().getText(r2));
    }

    public void setLogoDescription(CharSequence r2) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
        ensureLogoView();
    L5:
        ImageView r1 = this.mLogoView;
        if (r1 == null) goto L9;
        r1.setContentDescription(r2);
        return;
    }

    public CharSequence getLogoDescription() {
        ImageView r0 = this.mLogoView;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getContentDescription();
    }

    private void ensureLogoView() {
        if (this.mLogoView != null) goto L6;
        this.mLogoView = new AppCompatImageView(getContext());
        return;
    }

    public boolean hasExpandedActionView() {
        ExpandedActionViewMenuPresenter r0 = this.mExpandedMenuPresenter;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.mCurrentExpandedItem == null) goto L10;
        return true;
    L10:
        return false;
    }

    public void collapseActionView() {
        ExpandedActionViewMenuPresenter r0 = this.mExpandedMenuPresenter;
        if (r0 != null) goto L5;
        MenuItemImpl r1 = null;
    L6:
        if (r1 == null) goto L9;
        r1.collapseActionView();
        return;
    L9:
        return;
    L5:
        r1 = r0.mCurrentExpandedItem;
        goto L6
    }

    public CharSequence getTitle() {
        return this.mTitleText;
    }

    public void setTitle(int r2) {
        setTitle(getContext().getText(r2));
    }

    public void setTitle(CharSequence r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        TextView r0 = this.mTitleTextView;
        if (r0 != null) goto L18;
    L20:
        TextView r1 = this.mTitleTextView;
        if (r1 == null) goto L23;
        r1.setText(r4);
    L23:
        this.mTitleText = r4;
        return;
    L18:
        if (isChildOrHidden(r0) == false) goto L20;
        removeView(this.mTitleTextView);
        this.mHiddenViews.remove(this.mTitleTextView);
        goto L20
    L5:
        if (this.mTitleTextView != null) goto L13;
        Context r2 = getContext();
        AppCompatTextView r3 = new AppCompatTextView(r2);
        this.mTitleTextView = r3;
        r3.setSingleLine();
        this.mTitleTextView.setEllipsize(TextUtils.TruncateAt.END);
        int r5 = this.mTitleTextAppearance;
        if (r5 == 0) goto L9;
        this.mTitleTextView.setTextAppearance(r2, r5);
    L9:
        ColorStateList r6 = this.mTitleTextColor;
        if (r6 == null) goto L13;
        this.mTitleTextView.setTextColor(r6);
    L13:
        if (isChildOrHidden(this.mTitleTextView) == true) goto L20;
        addSystemView(this.mTitleTextView, true);
        goto L20
    }

    public CharSequence getSubtitle() {
        return this.mSubtitleText;
    }

    public void setSubtitle(int r2) {
        setSubtitle(getContext().getText(r2));
    }

    public void setSubtitle(CharSequence r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        TextView r0 = this.mSubtitleTextView;
        if (r0 != null) goto L18;
    L20:
        TextView r1 = this.mSubtitleTextView;
        if (r1 == null) goto L23;
        r1.setText(r4);
    L23:
        this.mSubtitleText = r4;
        return;
    L18:
        if (isChildOrHidden(r0) == false) goto L20;
        removeView(this.mSubtitleTextView);
        this.mHiddenViews.remove(this.mSubtitleTextView);
        goto L20
    L5:
        if (this.mSubtitleTextView != null) goto L13;
        Context r2 = getContext();
        AppCompatTextView r3 = new AppCompatTextView(r2);
        this.mSubtitleTextView = r3;
        r3.setSingleLine();
        this.mSubtitleTextView.setEllipsize(TextUtils.TruncateAt.END);
        int r5 = this.mSubtitleTextAppearance;
        if (r5 == 0) goto L9;
        this.mSubtitleTextView.setTextAppearance(r2, r5);
    L9:
        ColorStateList r6 = this.mSubtitleTextColor;
        if (r6 == null) goto L13;
        this.mSubtitleTextView.setTextColor(r6);
    L13:
        if (isChildOrHidden(this.mSubtitleTextView) == true) goto L20;
        addSystemView(this.mSubtitleTextView, true);
        goto L20
    }

    public void setTitleTextAppearance(Context r1, int r2) {
        this.mTitleTextAppearance = r2;
        TextView r0 = this.mTitleTextView;
        if (r0 == null) goto L6;
        r0.setTextAppearance(r1, r2);
        return;
    }

    public void setSubtitleTextAppearance(Context r1, int r2) {
        this.mSubtitleTextAppearance = r2;
        TextView r0 = this.mSubtitleTextView;
        if (r0 == null) goto L6;
        r0.setTextAppearance(r1, r2);
        return;
    }

    public void setTitleTextColor(int r1) {
        setTitleTextColor(ColorStateList.valueOf(r1));
    }

    public void setTitleTextColor(ColorStateList r1) {
        this.mTitleTextColor = r1;
        TextView r0 = this.mTitleTextView;
        if (r0 == null) goto L6;
        r0.setTextColor(r1);
        return;
    }

    public void setSubtitleTextColor(int r1) {
        setSubtitleTextColor(ColorStateList.valueOf(r1));
    }

    public void setSubtitleTextColor(ColorStateList r1) {
        this.mSubtitleTextColor = r1;
        TextView r0 = this.mSubtitleTextView;
        if (r0 == null) goto L6;
        r0.setTextColor(r1);
        return;
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton r0 = this.mNavButtonView;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getContentDescription();
    }

    public void setNavigationContentDescription(int r2) {
        if (r2 == 0) goto L4;
        CharSequence r3 = getContext().getText(r2);
    L5:
        setNavigationContentDescription(r3);
        return;
    L4:
        r3 = null;
        goto L5
    }

    public void setNavigationContentDescription(CharSequence r2) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
        ensureNavButtonView();
    L5:
        ImageButton r0 = this.mNavButtonView;
        if (r0 == null) goto L9;
        r0.setContentDescription(r2);
        TooltipCompat.setTooltipText(this.mNavButtonView, r2);
        return;
    }

    public void setNavigationIcon(int r2) {
        setNavigationIcon(AppCompatResources.getDrawable(getContext(), r2));
    }

    public void setNavigationIcon(Drawable r3) {
        if (r3 == null) goto L6;
        ensureNavButtonView();
        if (isChildOrHidden(this.mNavButtonView) == true) goto L11;
        addSystemView(this.mNavButtonView, true);
    L11:
        ImageButton r2 = this.mNavButtonView;
        if (r2 == null) goto L15;
        r2.setImageDrawable(r3);
        return;
    L15:
        return;
    L6:
        ImageButton r0 = this.mNavButtonView;
        if (r0 == null) goto L11;
        if (isChildOrHidden(r0) == false) goto L11;
        removeView(this.mNavButtonView);
        this.mHiddenViews.remove(this.mNavButtonView);
        goto L11
    }

    public Drawable getNavigationIcon() {
        ImageButton r0 = this.mNavButtonView;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getDrawable();
    }

    public void setNavigationOnClickListener(View.OnClickListener r1) {
        ensureNavButtonView();
        this.mNavButtonView.setOnClickListener(r1);
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton r0 = this.mCollapseButtonView;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getContentDescription();
    }

    public void setCollapseContentDescription(int r2) {
        if (r2 == 0) goto L4;
        CharSequence r3 = getContext().getText(r2);
    L5:
        setCollapseContentDescription(r3);
        return;
    L4:
        r3 = null;
        goto L5
    }

    public void setCollapseContentDescription(CharSequence r2) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
        ensureCollapseButtonView();
    L5:
        ImageButton r1 = this.mCollapseButtonView;
        if (r1 == null) goto L9;
        r1.setContentDescription(r2);
        return;
    }

    public Drawable getCollapseIcon() {
        ImageButton r0 = this.mCollapseButtonView;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getDrawable();
    }

    public void setCollapseIcon(int r2) {
        setCollapseIcon(AppCompatResources.getDrawable(getContext(), r2));
    }

    public void setCollapseIcon(Drawable r1) {
        if (r1 == null) goto L5;
        ensureCollapseButtonView();
        this.mCollapseButtonView.setImageDrawable(r1);
        return;
    L5:
        ImageButton r2 = this.mCollapseButtonView;
        if (r2 == null) goto L9;
        r2.setImageDrawable(this.mCollapseIcon);
        return;
    }

    public Menu getMenu() {
        ensureMenu();
        return this.mMenuView.getMenu();
    }

    public void setOverflowIcon(Drawable r1) {
        ensureMenu();
        this.mMenuView.setOverflowIcon(r1);
    }

    public Drawable getOverflowIcon() {
        ensureMenu();
        return this.mMenuView.getOverflowIcon();
    }

    private void ensureMenu() {
        ensureMenuView();
        if (this.mMenuView.peekMenu() != null) goto L9;
        MenuBuilder r0 = (MenuBuilder) this.mMenuView.getMenu();
        if (this.mExpandedMenuPresenter != null) goto L7;
        this.mExpandedMenuPresenter = new ExpandedActionViewMenuPresenter(this);
    L7:
        this.mMenuView.setExpandedActionViewsExclusive(true);
        r0.addMenuPresenter(this.mExpandedMenuPresenter, this.mPopupContext);
        updateBackInvokedCallbackState();
        return;
    }

    private void ensureMenuView() {
        if (this.mMenuView != null) goto L6;
        ActionMenuView r0 = new ActionMenuView(getContext());
        this.mMenuView = r0;
        r0.setPopupTheme(this.mPopupTheme);
        this.mMenuView.setOnMenuItemClickListener(this.mMenuViewItemClickListener);
        this.mMenuView.setMenuCallbacks(this.mActionMenuPresenterCallback, new AnonymousClass3(this));
        LayoutParams r1 = generateDefaultLayoutParams();
        r1.gravity = (this.mButtonGravity & 112) | GravityCompat.END;
        this.mMenuView.setLayoutParams(r1);
        addSystemView(this.mMenuView, false);
        return;
    }

    private MenuInflater getMenuInflater() {
        return new SupportMenuInflater(getContext());
    }

    public void inflateMenu(int r2) {
        getMenuInflater().inflate(r2, getMenu());
    }

    public void setOnMenuItemClickListener(OnMenuItemClickListener r1) {
        this.mOnMenuItemClickListener = r1;
    }

    public void setContentInsetsRelative(int r1, int r2) {
        ensureContentInsets();
        this.mContentInsets.setRelative(r1, r2);
    }

    public int getContentInsetStart() {
        RtlSpacingHelper r0 = this.mContentInsets;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.getStart();
    }

    public int getContentInsetEnd() {
        RtlSpacingHelper r0 = this.mContentInsets;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.getEnd();
    }

    public void setContentInsetsAbsolute(int r1, int r2) {
        ensureContentInsets();
        this.mContentInsets.setAbsolute(r1, r2);
    }

    public int getContentInsetLeft() {
        RtlSpacingHelper r0 = this.mContentInsets;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.getLeft();
    }

    public int getContentInsetRight() {
        RtlSpacingHelper r0 = this.mContentInsets;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.getRight();
    }

    public int getContentInsetStartWithNavigation() {
        int r0 = this.mContentInsetStartWithNavigation;
        if (r0 == Integer.MIN_VALUE) goto L6;
        return r0;
    L6:
        return getContentInsetStart();
    }

    public void setContentInsetStartWithNavigation(int r2) {
        if (r2 >= 0) goto L5;
        r2 = Integer.MIN_VALUE;
    L5:
        if (r2 == this.mContentInsetStartWithNavigation) goto L10;
        this.mContentInsetStartWithNavigation = r2;
        if (getNavigationIcon() == null) goto L11;
        requestLayout();
        return;
    L11:
        return;
    }

    public int getContentInsetEndWithActions() {
        int r0 = this.mContentInsetEndWithActions;
        if (r0 == Integer.MIN_VALUE) goto L6;
        return r0;
    L6:
        return getContentInsetEnd();
    }

    public void setContentInsetEndWithActions(int r2) {
        if (r2 >= 0) goto L5;
        r2 = Integer.MIN_VALUE;
    L5:
        if (r2 == this.mContentInsetEndWithActions) goto L10;
        this.mContentInsetEndWithActions = r2;
        if (getNavigationIcon() == null) goto L11;
        requestLayout();
        return;
    L11:
        return;
    }

    public int getCurrentContentInsetStart() {
        if (getNavigationIcon() == null) goto L7;
        return Math.max(getContentInsetStart(), Math.max(this.mContentInsetStartWithNavigation, 0));
    L7:
        return getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        ActionMenuView r0 = this.mMenuView;
        if (r0 == null) goto L11;
        MenuBuilder r1 = r0.peekMenu();
        if (r1 == null) goto L11;
        if (r1.hasVisibleItems() == false) goto L11;
        return Math.max(getContentInsetEnd(), Math.max(this.mContentInsetEndWithActions, 0));
    L11:
        return getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        if (getLayoutDirection() != 1) goto L7;
        return getCurrentContentInsetEnd();
    L7:
        return getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        if (getLayoutDirection() != 1) goto L7;
        return getCurrentContentInsetStart();
    L7:
        return getCurrentContentInsetEnd();
    }

    private void ensureNavButtonView() {
        if (this.mNavButtonView != null) goto L6;
        this.mNavButtonView = new AppCompatImageButton(getContext(), null, R.attr.toolbarNavigationButtonStyle);
        LayoutParams r0 = generateDefaultLayoutParams();
        r0.gravity = (this.mButtonGravity & 112) | GravityCompat.START;
        this.mNavButtonView.setLayoutParams(r0);
        return;
    }

    View getNavButtonView() {
        return this.mNavButtonView;
    }

    void ensureCollapseButtonView() {
        if (this.mCollapseButtonView != null) goto L6;
        AppCompatImageButton r0 = new AppCompatImageButton(getContext(), null, R.attr.toolbarNavigationButtonStyle);
        this.mCollapseButtonView = r0;
        r0.setImageDrawable(this.mCollapseIcon);
        this.mCollapseButtonView.setContentDescription(this.mCollapseDescription);
        LayoutParams r1 = generateDefaultLayoutParams();
        r1.gravity = (this.mButtonGravity & 112) | GravityCompat.START;
        r1.mViewType = 2;
        this.mCollapseButtonView.setLayoutParams(r1);
        this.mCollapseButtonView.setOnClickListener(new AnonymousClass4(this));
        return;
    }

    private void addSystemView(View r3, boolean r4) {
        ViewGroup.LayoutParams r0 = r3.getLayoutParams();
        if (r0 != null) goto L6;
        LayoutParams r1 = generateDefaultLayoutParams();
    L9:
        r1.mViewType = 1;
        if (r4 == true) goto L12;
    L15:
        addView(r3, r1);
        return;
    L12:
        if (this.mExpandedActionView == null) goto L15;
        r3.setLayoutParams(r1);
        this.mHiddenViews.add(r3);
        return;
    L6:
        if (checkLayoutParams(r0) == true) goto L8;
        r1 = generateLayoutParams(r0);
        goto L9
    L8:
        r1 = (LayoutParams) r0;
        goto L9
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.os.Parcelable, androidx.appcompat.widget.Toolbar$SavedState] */
    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        ?? r0 = new SavedState(super.onSaveInstanceState());
        ExpandedActionViewMenuPresenter r1 = this.mExpandedMenuPresenter;
        if (r1 != null) goto L5;
    L7:
        r0.isOverflowOpen = isOverflowMenuShowing();
        return r0;
    L5:
        if (r1.mCurrentExpandedItem == null) goto L7;
        r0.expandedMenuItemId = this.mExpandedMenuPresenter.mCurrentExpandedItem.getItemId();
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable r3) {
        if ((r3 instanceof SavedState) == true) goto L6;
        super.onRestoreInstanceState(r3);
        return;
    L6:
        SavedState r4 = (SavedState) r3;
        super.onRestoreInstanceState(r4.getSuperState());
        ActionMenuView r0 = this.mMenuView;
        if (r0 == null) goto L9;
        SupportMenu r1 = r0.peekMenu();
    L11:
        if (r4.expandedMenuItemId == 0) goto L19;
        if (this.mExpandedMenuPresenter == null) goto L19;
        if (r1 == null) goto L19;
        MenuItem r2 = r1.findItem(r4.expandedMenuItemId);
        if (r2 == null) goto L19;
        r2.expandActionView();
    L19:
        if (r4.isOverflowOpen == false) goto L22;
        postShowOverflowMenu();
        return;
    L22:
        return;
    L9:
        r1 = null;
        goto L11
    }

    private void postShowOverflowMenu() {
        removeCallbacks(this.mShowOverflowMenuRunnable);
        post(this.mShowOverflowMenuRunnable);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.mShowOverflowMenuRunnable);
        updateBackInvokedCallbackState();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        updateBackInvokedCallbackState();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r5) {
        int r0 = r5.getActionMasked();
        if (r0 != 0) goto L6;
        this.mEatingTouch = false;
    L6:
        if (this.mEatingTouch == true) goto L11;
        boolean r6 = super.onTouchEvent(r5);
        if (r0 != 0) goto L11;
        if (r6 == true) goto L11;
        this.mEatingTouch = true;
    L11:
        if (r0 != 1) goto L13;
    L14:
        this.mEatingTouch = false;
    L15:
        return true;
    L13:
        if (r0 != 3) goto L15;
        goto L14
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent r6) {
        int r0 = r6.getActionMasked();
        if (r0 != 9) goto L6;
        this.mEatingHover = false;
    L6:
        if (this.mEatingHover == true) goto L12;
        boolean r7 = super.onHoverEvent(r6);
        if (r0 != 9) goto L12;
        if (r7 == true) goto L12;
        this.mEatingHover = true;
    L12:
        if (r0 != 10) goto L14;
    L15:
        this.mEatingHover = false;
    L16:
        return true;
    L14:
        if (r0 != 3) goto L16;
        goto L15
    }

    private void measureChildConstrained(View r4, int r5, int r6, int r7, int r8, int r9) {
        ViewGroup.MarginLayoutParams r0 = (ViewGroup.MarginLayoutParams) r4.getLayoutParams();
        int r10 = getChildMeasureSpec(r5, (((getPaddingLeft() + getPaddingRight()) + r0.leftMargin) + r0.rightMargin) + r6, r0.width);
        int r3 = getChildMeasureSpec(r7, (((getPaddingTop() + getPaddingBottom()) + r0.topMargin) + r0.bottomMargin) + r8, r0.height);
        int r11 = View.MeasureSpec.getMode(r3);
        if (r11 == 1073741824) goto L8;
        if (r9 < 0) goto L8;
        if (r11 == 0) goto L7;
        r9 = Math.min(View.MeasureSpec.getSize(r3), r9);
    L7:
        r3 = View.MeasureSpec.makeMeasureSpec(r9, 1073741824);
    L8:
        r4.measure(r10, r3);
    }

    private int measureChildCollapseMargins(View r8, int r9, int r10, int r11, int r12, int[] r13) {
        ViewGroup.MarginLayoutParams r0 = (ViewGroup.MarginLayoutParams) r8.getLayoutParams();
        int r1 = r0.leftMargin - r13[0];
        int r3 = r0.rightMargin - r13[1];
        int r5 = Math.max(0, r1) + Math.max(0, r3);
        r13[0] = Math.max(0, -r1);
        r13[1] = Math.max(0, -r3);
        r8.measure(getChildMeasureSpec(r9, ((getPaddingLeft() + getPaddingRight()) + r5) + r10, r0.width), getChildMeasureSpec(r11, (((getPaddingTop() + getPaddingBottom()) + r0.topMargin) + r0.bottomMargin) + r12, r0.height));
        return r8.getMeasuredWidth() + r5;
    }

    private boolean shouldCollapse() {
        if (this.mCollapsible == true) goto L5;
        return false;
    L5:
        int r0 = getChildCount();
        int r2 = 0;
    L6:
        if (r2 >= r0) goto L15;
        View r3 = getChildAt(r2);
        if (shouldLayout(r3) == false) goto L14;
        if (r3.getMeasuredWidth() <= 0) goto L14;
        if (r3.getMeasuredHeight() <= 0) goto L14;
        return false;
    L14:
        r2 = r2 + 1;
        goto L6
    L15:
        return true;
    }

    @Override // android.view.View
    protected void onMeasure(int r15, int r16) {
        int[] r7 = this.mTempMargins;
        boolean r8 = ViewUtils.isLayoutRtl(this);
        int r9 = 0;
        int r10 = !r8 ? 1 : 0;
        if (shouldLayout(this.mNavButtonView) == false) goto L5;
        measureChildConstrained(this.mNavButtonView, r15, 0, r16, 0, this.mMaxButtonHeight);
        int r1 = this.mNavButtonView.getMeasuredWidth() + getHorizontalMargins(this.mNavButtonView);
        int r11 = Math.max(0, this.mNavButtonView.getMeasuredHeight() + getVerticalMargins(this.mNavButtonView));
        int r12 = View.combineMeasuredStates(0, this.mNavButtonView.getMeasuredState());
    L7:
        if (shouldLayout(this.mCollapseButtonView) == false) goto L9;
        measureChildConstrained(this.mCollapseButtonView, r15, 0, r16, 0, this.mMaxButtonHeight);
        r1 = this.mCollapseButtonView.getMeasuredWidth() + getHorizontalMargins(this.mCollapseButtonView);
        r11 = Math.max(r11, this.mCollapseButtonView.getMeasuredHeight() + getVerticalMargins(this.mCollapseButtonView));
        r12 = View.combineMeasuredStates(r12, this.mCollapseButtonView.getMeasuredState());
    L9:
        int r2 = getCurrentContentInsetStart();
        int r3 = Math.max(r2, r1);
        r7[r8 ? 1 : 0] = Math.max(0, r2 - r1);
        if (shouldLayout(this.mMenuView) == false) goto L12;
        measureChildConstrained(this.mMenuView, r15, r3, r16, 0, this.mMaxButtonHeight);
        int r4 = this.mMenuView.getMeasuredWidth() + getHorizontalMargins(this.mMenuView);
        r11 = Math.max(r11, this.mMenuView.getMeasuredHeight() + getVerticalMargins(this.mMenuView));
        r12 = View.combineMeasuredStates(r12, this.mMenuView.getMeasuredState());
    L13:
        int r5 = getCurrentContentInsetEnd();
        int r6 = r3 + Math.max(r5, r4);
        r7[r10] = Math.max(0, r5 - r4);
        if (shouldLayout(this.mExpandedActionView) == false) goto L16;
        int[] r13 = r7;
        r6 = r6 + measureChildCollapseMargins(this.mExpandedActionView, r15, r6, r16, 0, r13);
        r11 = Math.max(r11, this.mExpandedActionView.getMeasuredHeight() + getVerticalMargins(this.mExpandedActionView));
        r12 = View.combineMeasuredStates(r12, this.mExpandedActionView.getMeasuredState());
    L18:
        if (shouldLayout(this.mLogoView) == false) goto L20;
        r6 = r6 + measureChildCollapseMargins(this.mLogoView, r15, r6, r16, 0, r13);
        r11 = Math.max(r11, this.mLogoView.getMeasuredHeight() + getVerticalMargins(this.mLogoView));
        r12 = View.combineMeasuredStates(r12, this.mLogoView.getMeasuredState());
    L20:
        int r14 = getChildCount();
        int r17 = 0;
    L21:
        if (r17 >= r14) goto L30;
        View r18 = getChildAt(r17);
        if (((LayoutParams) r18.getLayoutParams()).mViewType == 0) goto L25;
    L28:
        r6 = r6;
    L29:
        r17 = r17 + 1;
        goto L21
    L25:
        if (shouldLayout(r18) == false) goto L28;
        r6 = r6 + measureChildCollapseMargins(r18, r15, r6, r16, 0, r13);
        int r19 = Math.max(r11, r18.getMeasuredHeight() + getVerticalMargins(r18));
        r12 = View.combineMeasuredStates(r12, r18.getMeasuredState());
        r11 = r19;
        goto L29
    L30:
        int r110 = r6;
        int r20 = this.mTitleMarginTop + this.mTitleMarginBottom;
        int r21 = this.mTitleMarginStart + this.mTitleMarginEnd;
        if (shouldLayout(this.mTitleTextView) == false) goto L33;
        measureChildCollapseMargins(this.mTitleTextView, r15, r110 + r21, r16, r20, r13);
        int r22 = this.mTitleTextView.getMeasuredWidth() + getHorizontalMargins(this.mTitleTextView);
        int r23 = this.mTitleTextView.getMeasuredHeight() + getVerticalMargins(this.mTitleTextView);
        int r24 = r22;
        int r111 = View.combineMeasuredStates(r12, this.mTitleTextView.getMeasuredState());
        int r112 = r23;
    L35:
        if (shouldLayout(this.mSubtitleTextView) == false) goto L37;
        r24 = Math.max(r24, measureChildCollapseMargins(this.mSubtitleTextView, r15, r110 + r21, r16, r20 + r112, r13));
        r112 = r112 + (this.mSubtitleTextView.getMeasuredHeight() + getVerticalMargins(this.mSubtitleTextView));
        r111 = View.combineMeasuredStates(r111, this.mSubtitleTextView.getMeasuredState());
    L37:
        int r25 = Math.max(r11, r112);
        int r26 = (r110 + r24) + (getPaddingLeft() + getPaddingRight());
        int r27 = r25 + (getPaddingTop() + getPaddingBottom());
        int r28 = View.resolveSizeAndState(Math.max(r26, getSuggestedMinimumWidth()), r15, (-16777216) & r111);
        int r29 = View.resolveSizeAndState(Math.max(r27, getSuggestedMinimumHeight()), r16, r111 << 16);
        if (shouldCollapse() == true) goto L41;
        r9 = r29;
    L41:
        setMeasuredDimension(r28, r9);
        return;
    L33:
        r24 = 0;
        r111 = r12;
        r112 = 0;
        goto L35
    L16:
        r13 = r7;
        goto L18
    L12:
        r4 = 0;
        goto L13
    L5:
        r1 = 0;
        r11 = 0;
        r12 = 0;
        goto L7
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        if (getLayoutDirection() != 1) goto L5;
        boolean r1 = true;
    L6:
        int r4 = getWidth();
        int r5 = getHeight();
        int r6 = getPaddingLeft();
        int r7 = getPaddingRight();
        int r8 = getPaddingTop();
        int r9 = getPaddingBottom();
        int r10 = r4 - r7;
        int[] r11 = this.mTempMargins;
        r11[1] = 0;
        r11[0] = 0;
        int r12 = ViewCompat.getMinimumHeight(this);
        if (r12 < 0) goto L9;
        int r13 = Math.min(r12, r23 - r21);
    L11:
        if (shouldLayout(this.mNavButtonView) == false) goto L15;
        if (r1 == false) goto L14;
        int r14 = layoutChildRight(this.mNavButtonView, r10, r11, r13);
        int r15 = r6;
    L18:
        if (shouldLayout(this.mCollapseButtonView) == false) goto L23;
        if (r1 == false) goto L21;
        r14 = layoutChildRight(this.mCollapseButtonView, r14, r11, r13);
        goto L23
    L21:
        r15 = layoutChildLeft(this.mCollapseButtonView, r15, r11, r13);
    L23:
        if (shouldLayout(this.mMenuView) == false) goto L27;
        if (r1 == false) goto L26;
        r15 = layoutChildLeft(this.mMenuView, r15, r11, r13);
        goto L27
    L26:
        r14 = layoutChildRight(this.mMenuView, r14, r11, r13);
    L27:
        int r16 = getCurrentContentInsetLeft();
        int r17 = getCurrentContentInsetRight();
        r11[0] = Math.max(0, r16 - r15);
        r11[1] = Math.max(0, r17 - (r10 - r14));
        int r3 = Math.max(r15, r16);
        int r18 = Math.min(r14, r10 - r17);
        if (shouldLayout(this.mExpandedActionView) == false) goto L33;
        if (r1 == false) goto L31;
        r18 = layoutChildRight(this.mExpandedActionView, r18, r11, r13);
        goto L33
    L31:
        r3 = layoutChildLeft(this.mExpandedActionView, r3, r11, r13);
    L33:
        if (shouldLayout(this.mLogoView) == false) goto L37;
        if (r1 == false) goto L36;
        r18 = layoutChildRight(this.mLogoView, r18, r11, r13);
        goto L37
    L36:
        r3 = layoutChildLeft(this.mLogoView, r3, r11, r13);
    L37:
        boolean r110 = shouldLayout(this.mTitleTextView);
        boolean r111 = shouldLayout(this.mSubtitleTextView);
        if (r110 == false) goto L40;
        LayoutParams r112 = (LayoutParams) this.mTitleTextView.getLayoutParams();
        int r2 = r112.bottomMargin + (r112.topMargin + this.mTitleTextView.getMeasuredHeight());
    L41:
        if (r111 == false) goto L44;
        LayoutParams r24 = (LayoutParams) this.mSubtitleTextView.getLayoutParams();
        r2 = r2 + ((r24.topMargin + this.mSubtitleTextView.getMeasuredHeight()) + r24.bottomMargin);
    L44:
        if (r110 == true) goto L48;
        if (r111 == true) goto L48;
    L47:
        int r25 = 0;
    L102:
        addCustomViewsWithGravity(this.mTempViews, 3);
        int r26 = this.mTempViews.size();
        int r27 = r3;
        int r28 = r25;
    L103:
        if (r28 >= r26) goto L105;
        r27 = layoutChildLeft(this.mTempViews.get(r28), r27, r11, r13);
        r28 = r28 + 1;
        goto L103
    L105:
        addCustomViewsWithGravity(this.mTempViews, 5);
        int r29 = this.mTempViews.size();
        int r30 = r25;
    L106:
        if (r30 >= r29) goto L108;
        r18 = layoutChildRight(this.mTempViews.get(r30), r18, r11, r13);
        r30 = r30 + 1;
        goto L106
    L108:
        addCustomViewsWithGravity(this.mTempViews, 1);
        int r31 = getViewListMeasuredWidth(this.mTempViews, r11);
        int r32 = (r6 + (((r4 - r6) - r7) / 2)) - (r31 / 2);
        int r33 = r31 + r32;
        if (r32 < r27) goto L114;
        if (r33 <= r18) goto L113;
        r27 = r32 - (r33 - r18);
        goto L114
    L113:
        r27 = r32;
    L114:
        int r34 = this.mTempViews.size();
    L115:
        if (r25 >= r34) goto L117;
        r27 = layoutChildLeft(this.mTempViews.get(r25), r27, r11, r13);
        r25 = r25 + 1;
        goto L115
    L117:
        this.mTempViews.clear();
        return;
    L48:
        if (r110 == false) goto L50;
        TextView r35 = this.mTitleTextView;
    L51:
        if (r111 == false) goto L53;
        TextView r113 = this.mSubtitleTextView;
    L54:
        LayoutParams r36 = (LayoutParams) r35.getLayoutParams();
        LayoutParams r114 = (LayoutParams) r113.getLayoutParams();
        int r210 = r2;
        if (r110 == true) goto L57;
    L58:
        if (r111 == true) goto L60;
    L62:
        boolean r211 = false;
    L63:
        int r37 = this.mGravity & 112;
        int r115 = r3;
        if (r37 != 48) goto L66;
        int r38 = (getPaddingTop() + r36.topMargin) + this.mTitleMarginTop;
    L76:
        if (r1 == false) goto L90;
        if (r211 == false) goto L79;
        int r39 = this.mTitleMarginStart;
    L80:
        int r40 = r39 - r11[1];
        r18 = r18 - Math.max(0, r40);
        r11[1] = Math.max(0, -r40);
        if (r110 == false) goto L83;
        LayoutParams r41 = (LayoutParams) this.mTitleTextView.getLayoutParams();
        int r42 = r18 - this.mTitleTextView.getMeasuredWidth();
        int r43 = this.mTitleTextView.getMeasuredHeight() + r38;
        this.mTitleTextView.layout(r42, r38, r18, r43);
        int r44 = r42 - this.mTitleMarginEnd;
        r38 = r43 + r41.bottomMargin;
    L84:
        if (r111 == false) goto L86;
        LayoutParams r45 = (LayoutParams) this.mSubtitleTextView.getLayoutParams();
        int r46 = r38 + r45.topMargin;
        this.mSubtitleTextView.layout(r18 - this.mSubtitleTextView.getMeasuredWidth(), r46, r18, this.mSubtitleTextView.getMeasuredHeight() + r46);
        int r47 = r18 - this.mTitleMarginEnd;
        int r48 = r45.bottomMargin;
    L87:
        if (r211 == false) goto L89;
        r18 = Math.min(r44, r47);
    L89:
        r3 = r115;
        goto L47
    L86:
        r47 = r18;
        goto L87
    L83:
        r44 = r18;
        goto L84
    L79:
        r39 = 0;
        goto L80
    L90:
        if (r211 == false) goto L92;
        int r49 = this.mTitleMarginStart;
    L93:
        r25 = 0;
        int r50 = r49 - r11[0];
        r3 = r115 + Math.max(0, r50);
        r11[0] = Math.max(0, -r50);
        if (r110 == false) goto L96;
        LayoutParams r51 = (LayoutParams) this.mTitleTextView.getLayoutParams();
        int r52 = this.mTitleTextView.getMeasuredWidth() + r3;
        int r53 = this.mTitleTextView.getMeasuredHeight() + r38;
        this.mTitleTextView.layout(r3, r38, r52, r53);
        int r54 = r52 + this.mTitleMarginEnd;
        r38 = r53 + r51.bottomMargin;
    L97:
        if (r111 == false) goto L99;
        LayoutParams r55 = (LayoutParams) this.mSubtitleTextView.getLayoutParams();
        int r56 = r38 + r55.topMargin;
        int r57 = this.mSubtitleTextView.getMeasuredWidth() + r3;
        this.mSubtitleTextView.layout(r3, r56, r57, this.mSubtitleTextView.getMeasuredHeight() + r56);
        int r58 = r57 + this.mTitleMarginEnd;
        int r59 = r55.bottomMargin;
    L100:
        if (r211 == false) goto L102;
        r3 = Math.max(r54, r58);
        goto L102
    L99:
        r58 = r3;
        goto L100
    L96:
        r54 = r3;
        goto L97
    L92:
        r49 = 0;
        goto L93
    L66:
        if (r37 == 80) goto L74;
        int r60 = (((r5 - r8) - r9) - r210) / 2;
        if (r60 >= (r36.topMargin + this.mTitleMarginTop)) goto L70;
        r60 = r36.topMargin + this.mTitleMarginTop;
    L73:
        r38 = r8 + r60;
        goto L76
    L70:
        int r61 = (((r5 - r9) - r210) - r60) - r8;
        if (r61 >= (r36.bottomMargin + this.mTitleMarginBottom)) goto L73;
        r60 = Math.max(0, r60 - ((r114.bottomMargin + this.mTitleMarginBottom) - r61));
        goto L73
    L74:
        r38 = (((r5 - r9) - r114.bottomMargin) - this.mTitleMarginBottom) - r210;
        goto L76
    L60:
        if (this.mSubtitleTextView.getMeasuredWidth() <= 0) goto L62;
    L61:
        r211 = true;
        goto L63
    L57:
        if (this.mTitleTextView.getMeasuredWidth() > 0) goto L61;
    L53:
        r113 = this.mTitleTextView;
        goto L54
    L50:
        r35 = this.mSubtitleTextView;
        goto L51
    L40:
        r2 = 0;
        goto L41
    L14:
        r15 = layoutChildLeft(this.mNavButtonView, r6, r11, r13);
    L16:
        r14 = r10;
        goto L18
    L15:
        r15 = r6;
        goto L16
    L9:
        r13 = 0;
        goto L11
    L5:
        r1 = false;
        goto L6
    }

    private int getViewListMeasuredWidth(List<View> r8, int[] r9) {
        int r0 = r9[0];
        int r10 = r9[1];
        int r1 = r8.size();
        int r2 = 0;
        int r3 = 0;
    L3:
        if (r2 >= r1) goto L5;
        View r4 = r8.get(r2);
        LayoutParams r5 = (LayoutParams) r4.getLayoutParams();
        int r6 = r5.leftMargin - r0;
        int r7 = r5.rightMargin - r10;
        int r11 = Math.max(0, r6);
        int r12 = Math.max(0, r7);
        int r13 = Math.max(0, -r6);
        int r14 = Math.max(0, -r7);
        r3 = r3 + ((r11 + r4.getMeasuredWidth()) + r12);
        r2 = r2 + 1;
        r10 = r14;
        r0 = r13;
        goto L3
    L5:
        return r3;
    }

    private int layoutChildLeft(View r5, int r6, int[] r7, int r8) {
        LayoutParams r0 = (LayoutParams) r5.getLayoutParams();
        int r1 = r0.leftMargin - r7[0];
        int r9 = r6 + Math.max(0, r1);
        r7[0] = Math.max(0, -r1);
        int r4 = getChildTop(r5, r8);
        int r10 = r5.getMeasuredWidth();
        r5.layout(r9, r4, r9 + r10, r5.getMeasuredHeight() + r4);
        return r9 + (r10 + r0.rightMargin);
    }

    private int layoutChildRight(View r6, int r7, int[] r8, int r9) {
        LayoutParams r0 = (LayoutParams) r6.getLayoutParams();
        int r1 = r0.rightMargin - r8[1];
        int r10 = r7 - Math.max(0, r1);
        r8[1] = Math.max(0, -r1);
        int r5 = getChildTop(r6, r9);
        int r11 = r6.getMeasuredWidth();
        r6.layout(r10 - r11, r5, r10, r6.getMeasuredHeight() + r5);
        return r10 - (r11 + r0.leftMargin);
    }

    private int getChildTop(View r6, int r7) {
        LayoutParams r0 = (LayoutParams) r6.getLayoutParams();
        int r8 = r6.getMeasuredHeight();
        if (r7 <= 0) goto L5;
        int r9 = (r8 - r7) / 2;
    L6:
        int r2 = getChildVerticalGravity(r0.gravity);
        if (r2 == 48) goto L21;
        if (r2 == 80) goto L19;
        int r10 = getPaddingTop();
        int r3 = getPaddingBottom();
        int r5 = getHeight();
        int r4 = (((r5 - r10) - r3) - r8) / 2;
        if (r4 >= r0.topMargin) goto L13;
        r4 = r0.topMargin;
    L17:
        return r10 + r4;
    L13:
        int r11 = (((r5 - r3) - r8) - r4) - r10;
        if (r11 >= r0.bottomMargin) goto L17;
        r4 = Math.max(0, r4 - (r0.bottomMargin - r11));
        goto L17
    L19:
        return (((getHeight() - getPaddingBottom()) - r8) - r0.bottomMargin) - r9;
    L21:
        return getPaddingTop() - r9;
    L5:
        r9 = 0;
        goto L6
    }

    private int getChildVerticalGravity(int r2) {
        int r3 = r2 & 112;
        if (r3 != 16) goto L5;
    L10:
        return r3;
    L5:
        if (r3 == 48) goto L10;
        if (r3 == 80) goto L10;
        return this.mGravity & 112;
    }

    private void addCustomViewsWithGravity(List<View> r6, int r7) {
        int r1 = 0;
        if (getLayoutDirection() != 1) goto L5;
        boolean r0 = true;
    L6:
        int r3 = getChildCount();
        int r8 = GravityCompat.getAbsoluteGravity(r7, getLayoutDirection());
        r6.clear();
        if (r0 == false) goto L18;
        int r4 = r3 - 1;
    L9:
        if (r4 < 0) goto L27;
        View r2 = getChildAt(r4);
        LayoutParams r5 = (LayoutParams) r2.getLayoutParams();
        if (r5.mViewType != 0) goto L17;
        if (shouldLayout(r2) == false) goto L17;
        if (getChildHorizontalGravity(r5.gravity) != r8) goto L17;
        r6.add(r2);
    L17:
        r4 = r4 - 1;
        goto L9
    L27:
        return;
    L18:
        if (r1 >= r3) goto L38;
        View r9 = getChildAt(r1);
        LayoutParams r10 = (LayoutParams) r9.getLayoutParams();
        if (r10.mViewType != 0) goto L26;
        if (shouldLayout(r9) == false) goto L26;
        if (getChildHorizontalGravity(r10.gravity) != r8) goto L26;
        r6.add(r9);
    L26:
        r1 = r1 + 1;
        goto L18
    L38:
        return;
    L5:
        r0 = false;
        goto L6
    }

    private int getChildHorizontalGravity(int r4) {
        int r3 = getLayoutDirection();
        int r5 = GravityCompat.getAbsoluteGravity(r4, r3) & 7;
        if (r5 != 1) goto L5;
    L11:
        return r5;
    L5:
        if (r5 == 3) goto L11;
        if (r5 == 5) goto L11;
        if (r3 != 1) goto L10;
        return 5;
    L10:
        return 3;
    }

    private boolean shouldLayout(View r2) {
        if (r2 != null) goto L4;
        return false;
    L4:
        if (r2.getParent() == this) goto L6;
        return false;
    L6:
        if (r2.getVisibility() == 8) goto L12;
        return true;
    L12:
        return false;
    }

    private int getHorizontalMargins(View r1) {
        ViewGroup.MarginLayoutParams r0 = (ViewGroup.MarginLayoutParams) r1.getLayoutParams();
        return r0.getMarginStart() + r0.getMarginEnd();
    }

    private int getVerticalMargins(View r1) {
        ViewGroup.MarginLayoutParams r0 = (ViewGroup.MarginLayoutParams) r1.getLayoutParams();
        return r0.topMargin + r0.bottomMargin;
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet r2) {
        return new LayoutParams(getContext(), r2);
    }

    @Override // android.view.ViewGroup
    protected LayoutParams generateLayoutParams(ViewGroup.LayoutParams r1) {
        if ((r1 instanceof LayoutParams) == false) goto L7;
        return new LayoutParams((LayoutParams) r1);
    L7:
        if ((r1 instanceof ActionBar.LayoutParams) == false) goto L11;
        return new LayoutParams((ActionBar.LayoutParams) r1);
    L11:
        if ((r1 instanceof ViewGroup.MarginLayoutParams) == false) goto L15;
        return new LayoutParams((ViewGroup.MarginLayoutParams) r1);
    L15:
        return new LayoutParams(r1);
    }

    @Override // android.view.ViewGroup
    protected LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams r1) {
        if (super.checkLayoutParams(r1) == true) goto L5;
        return false;
    L5:
        if ((r1 instanceof LayoutParams) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public DecorToolbar getWrapper() {
        if (this.mWrapper != null) goto L6;
        this.mWrapper = new ToolbarWidgetWrapper(this, true);
    L6:
        return this.mWrapper;
    }

    void removeChildrenForExpandedActionView() {
        int r0 = getChildCount() - 1;
    L3:
        if (r0 < 0) goto L10;
        View r1 = getChildAt(r0);
        if (((LayoutParams) r1.getLayoutParams()).mViewType == 2) goto L9;
        if (r1 == this.mMenuView) goto L9;
        removeViewAt(r0);
        this.mHiddenViews.add(r1);
    L9:
        r0 = r0 - 1;
        goto L3
    }

    void addChildrenForExpandedActionView() {
        int r0 = this.mHiddenViews.size() - 1;
    L3:
        if (r0 < 0) goto L5;
        addView(this.mHiddenViews.get(r0));
        r0 = r0 - 1;
        goto L3
    L5:
        this.mHiddenViews.clear();
    }

    private boolean isChildOrHidden(View r2) {
        if (r2.getParent() != this) goto L5;
        return true;
    L5:
        if (this.mHiddenViews.contains(r2) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public void setCollapsible(boolean r1) {
        this.mCollapsible = r1;
        requestLayout();
    }

    public void setMenuCallbacks(MenuPresenter.Callback r1, MenuBuilder.Callback r2) {
        this.mActionMenuPresenterCallback = r1;
        this.mMenuBuilderCallback = r2;
        ActionMenuView r0 = this.mMenuView;
        if (r0 == null) goto L6;
        r0.setMenuCallbacks(r1, r2);
        return;
    }

    private void ensureContentInsets() {
        if (this.mContentInsets != null) goto L6;
        this.mContentInsets = new RtlSpacingHelper();
        return;
    }

    final TextView getTitleTextView() {
        return this.mTitleTextView;
    }

    final TextView getSubtitleTextView() {
        return this.mSubtitleTextView;
    }

    ActionMenuPresenter getOuterActionMenuPresenter() {
        return this.mOuterActionMenuPresenter;
    }

    Context getPopupContext() {
        return this.mPopupContext;
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> r0 = new ArrayList();
        Menu r3 = getMenu();
        int r1 = 0;
    L4:
        if (r1 >= r3.size()) goto L6;
        r0.add(r3.getItem(r1));
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    private void onCreateMenu() {
        Menu r0 = getMenu();
        ArrayList<MenuItem> r1 = getCurrentMenuItems();
        this.mMenuHostHelper.onCreateMenu(r0, getMenuInflater());
        ArrayList<MenuItem> r2 = getCurrentMenuItems();
        r2.removeAll(r1);
        this.mProvidedMenuItems = r2;
    }

    @Override // androidx.core.view.MenuHost
    public void addMenuProvider(MenuProvider r1) {
        this.mMenuHostHelper.addMenuProvider(r1);
    }

    @Override // androidx.core.view.MenuHost
    public void addMenuProvider(MenuProvider r1, LifecycleOwner r2) {
        this.mMenuHostHelper.addMenuProvider(r1, r2);
    }

    @Override // androidx.core.view.MenuHost
    public void addMenuProvider(MenuProvider r1, LifecycleOwner r2, Lifecycle.State r3) {
        this.mMenuHostHelper.addMenuProvider(r1, r2, r3);
    }

    @Override // androidx.core.view.MenuHost
    public void removeMenuProvider(MenuProvider r1) {
        this.mMenuHostHelper.removeMenuProvider(r1);
    }

    @Override // androidx.core.view.MenuHost
    public void invalidateMenu() {
        Iterator<MenuItem> r0 = this.mProvidedMenuItems.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        MenuItem r1 = r0.next();
        getMenu().removeItem(r1.getItemId());
        goto L4
    L6:
        onCreateMenu();
    }

    void updateBackInvokedCallbackState() {
        if (Build.VERSION.SDK_INT < 33) goto L26;
        OnBackInvokedDispatcher r0 = Api33Impl.findOnBackInvokedDispatcher(this);
        if (hasExpandedActionView() == false) goto L12;
        if (r0 == null) goto L12;
        if (isAttachedToWindow() == false) goto L12;
        if (this.mBackInvokedCallbackEnabled == false) goto L12;
        boolean r1 = true;
    L13:
        if (r1 == true) goto L15;
    L21:
        if (r1 == true) goto L27;
        OnBackInvokedDispatcher r2 = this.mBackInvokedDispatcher;
        if (r2 == null) goto L28;
        Api33Impl.tryUnregisterOnBackInvokedCallback(r2, this.mBackInvokedCallback);
        this.mBackInvokedDispatcher = null;
        return;
    L28:
        return;
    L27:
        return;
    L15:
        if (this.mBackInvokedDispatcher != null) goto L21;
        if (this.mBackInvokedCallback != null) goto L19;
        this.mBackInvokedCallback = Api33Impl.newOnBackInvokedCallback(new Toolbar$$ExternalSyntheticLambda0(this));
    L19:
        Api33Impl.tryRegisterOnBackInvokedCallback(r0, this.mBackInvokedCallback);
        this.mBackInvokedDispatcher = r0;
        return;
    L12:
        r1 = false;
        goto L13
    }
}

package com.disney.wdpro.family_and_friends_ui.ui.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u0000 62\u00020\u0001:\u00016B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u00020\n2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n0\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0016\u0010!\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001fR$\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010$\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u001fR\u0016\u0010%\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\u001fR\u0016\u0010&\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u001fR\u0016\u0010'\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010\u001fR\u0016\u0010(\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\u001fR\u0016\u0010)\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010\u001fR\u0016\u0010*\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010\u001fR\u0016\u0010+\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010\u001fR\u0016\u0010,\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010\u001fR\u0016\u0010-\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010\u001fR\u0016\u0010.\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010\u001fR\u0016\u0010/\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010\u001fR\u0016\u00100\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010\u001fR\u0016\u00101\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010\u001fR\u0016\u0010\u001a\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u00102R\u0016\u00103\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00105\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00104¨\u00067"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/ExpandableGlueTextViewIcons;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "extractAttributes", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "onExpandClick", "()V", "expand", "collapse", "Lcom/disney/wdpro/qr_core/ui/a;", "texts", "setDisclaimer", "(Lcom/disney/wdpro/qr_core/ui/a;)V", "Lkotlin/Function1;", "", "action", "setExpandCallback", "(Lkotlin/jvm/functions/Function1;)V", "expanded", "setState", "(Z)V", "Landroid/widget/TextView;", "expandIcon", "Landroid/widget/TextView;", "expandText", "expandQRCodeDisclaimer", "expandCallback", "Lkotlin/jvm/functions/Function1;", "expandQRCodeDisclaimerTwo", "expandIconIconLink", "expandQRCodeDisclaimerThree", "expandIconAllParks", "expandQRCodeDisclaimerFour", "expandIconAllParksTwo", "expandQRCodeDisclaimerBullet", "expandQRCodeDisclaimerBulletTwo", "expandQRCodeDisclaimerBulletThree", "expandQRCodeDisclaimerBulletFour", "expandQRCodeDisclaimerBulletFive", "expandIconFriendsFamily", "expandQRCodeDisclaimerFive", "expandQRCodeDisclaimerSix", "Z", "expandAnimation", "I", "collapseAnimation", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExpandableGlueTextViewIcons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExpandableGlueTextViewIcons.kt\ncom/disney/wdpro/family_and_friends_ui/ui/view/ExpandableGlueTextViewIcons\n+ 2 TypedArray.kt\nandroidx/core/content/res/TypedArrayKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,232:1\n228#2:233\n228#2:235\n228#2:236\n1#3:234\n1#3:237\n1#3:238\n*S KotlinDebug\n*F\n+ 1 ExpandableGlueTextViewIcons.kt\ncom/disney/wdpro/family_and_friends_ui/ui/view/ExpandableGlueTextViewIcons\n*L\n78#1:233\n96#1:235\n98#1:236\n78#1:234\n98#1:237\n96#1:238\n*E\n"})
public final class ExpandableGlueTextViewIcons extends LinearLayout {
    private static final int ICON_LEFT = 0;
    private static final int ICON_RIGHT = 1;
    private int collapseAnimation;
    private int expandAnimation;

    @Nullable
    private Function1<? super Boolean, Unit> expandCallback;

    @NotNull
    private TextView expandIcon;

    @NotNull
    private TextView expandIconAllParks;

    @NotNull
    private TextView expandIconAllParksTwo;

    @NotNull
    private TextView expandIconFriendsFamily;

    @NotNull
    private TextView expandIconIconLink;

    @NotNull
    private TextView expandQRCodeDisclaimer;

    @NotNull
    private TextView expandQRCodeDisclaimerBullet;

    @NotNull
    private TextView expandQRCodeDisclaimerBulletFive;

    @NotNull
    private TextView expandQRCodeDisclaimerBulletFour;

    @NotNull
    private TextView expandQRCodeDisclaimerBulletThree;

    @NotNull
    private TextView expandQRCodeDisclaimerBulletTwo;

    @NotNull
    private TextView expandQRCodeDisclaimerFive;

    @NotNull
    private TextView expandQRCodeDisclaimerFour;

    @NotNull
    private TextView expandQRCodeDisclaimerSix;

    @NotNull
    private TextView expandQRCodeDisclaimerThree;

    @NotNull
    private TextView expandQRCodeDisclaimerTwo;

    @NotNull
    private TextView expandText;
    private boolean expanded;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExpandableGlueTextViewIcons(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void collapse() {
        this.expanded = false;
        this.expandQRCodeDisclaimer.setVisibility(8);
        this.expandQRCodeDisclaimerTwo.setVisibility(8);
        this.expandIconIconLink.setVisibility(8);
        this.expandQRCodeDisclaimerThree.setVisibility(8);
        this.expandIconAllParks.setVisibility(8);
        this.expandIconAllParksTwo.setVisibility(8);
        this.expandQRCodeDisclaimerFour.setVisibility(8);
        this.expandQRCodeDisclaimerBullet.setVisibility(8);
        this.expandQRCodeDisclaimerBulletTwo.setVisibility(8);
        this.expandQRCodeDisclaimerBulletThree.setVisibility(8);
        this.expandQRCodeDisclaimerBulletFour.setVisibility(8);
        this.expandQRCodeDisclaimerBulletFive.setVisibility(8);
        this.expandIconFriendsFamily.setVisibility(8);
        this.expandQRCodeDisclaimerFive.setVisibility(8);
        this.expandQRCodeDisclaimerSix.setVisibility(8);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), this.collapseAnimation);
        animationLoadAnimation.setFillAfter(true);
        this.expandIcon.startAnimation(animationLoadAnimation);
        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableGlueTextViewIcons$collapse$1$1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                Function1 function1 = this.this$0.expandCallback;
                if (function1 != null) {
                    function1.invoke(Boolean.valueOf(this.this$0.expanded));
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        });
    }

    private final void expand() {
        this.expanded = true;
        this.expandQRCodeDisclaimer.setVisibility(0);
        this.expandQRCodeDisclaimerTwo.setVisibility(0);
        this.expandIconIconLink.setVisibility(0);
        this.expandQRCodeDisclaimerThree.setVisibility(0);
        this.expandIconAllParks.setVisibility(0);
        this.expandIconAllParksTwo.setVisibility(0);
        this.expandQRCodeDisclaimerFour.setVisibility(0);
        this.expandQRCodeDisclaimerBullet.setVisibility(0);
        this.expandQRCodeDisclaimerBulletTwo.setVisibility(0);
        this.expandQRCodeDisclaimerBulletThree.setVisibility(0);
        this.expandQRCodeDisclaimerBulletFour.setVisibility(0);
        this.expandQRCodeDisclaimerBulletFive.setVisibility(0);
        this.expandIconFriendsFamily.setVisibility(0);
        this.expandQRCodeDisclaimerFive.setVisibility(0);
        this.expandQRCodeDisclaimerSix.setVisibility(0);
        setDisclaimer(new com.disney.wdpro.qr_core.ui.a(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_accept_invitation_legal_disclaimer_1, new String[0]), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_accept_invitation_legal_disclaimer_2, new String[0]), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_accept_invitation_legal_disclaimer_3, new String[0]), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_accept_invitation_legal_disclaimer_4, new String[0]), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_accept_invitation_legal_disclaimer_5, new String[0]), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_accept_invitation_legal_disclaimer_6, new String[0]), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_accept_invitation_legal_disclaimer_bullet_1, new String[0]), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_accept_invitation_legal_disclaimer_bullet_2, new String[0]), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_accept_invitation_legal_disclaimer_bullet_3, new String[0]), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_accept_invitation_legal_disclaimer_bullet_4, new String[0]), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_accept_invitation_legal_disclaimer_bullet_5, new String[0]), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.qr_what_information_my_fnf_can_see_header, new String[0]), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.qr_what_information_my_fnf_can_see_expanded_accessibility, new String[0])));
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), this.expandAnimation);
        animationLoadAnimation.setFillAfter(true);
        this.expandIcon.startAnimation(animationLoadAnimation);
    }

    @SuppressLint({"ResourceType"})
    private final void extractAttributes(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.ExpandableGlueTextView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attrs, R.styleable.TextAppearance);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes2, "obtainStyledAttributes(...)");
        int color = typedArrayObtainStyledAttributes2.getColor(R.styleable.TextAppearance_android_textColor, -16777216);
        typedArrayObtainStyledAttributes2.recycle();
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.ExpandableGlueTextView_expandGlueText, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.ExpandableGlueTextView_expandAccessibilityGlueText, 0);
        if (resourceId != 0) {
            this.expandText.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, resourceId, new String[0]));
        }
        if (resourceId2 != 0) {
            this.expandText.setContentDescription(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, resourceId2, new String[0]));
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(R.styleable.ExpandableGlueTextView_expandGlueTextStyle);
        if (typedValuePeekValue != null) {
            this.expandText.setTextAppearance(typedValuePeekValue.resourceId);
        }
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(R.styleable.ExpandableGlueTextView_expandGlueTextColor);
        if (typedValuePeekValue2 != null) {
            color = getResources().getColor(typedValuePeekValue2.resourceId, null);
        }
        this.expandIcon.setTextColor(color);
        this.expandText.setTextColor(color);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onExpandClick() {
        if (this.expanded) {
            collapse();
        } else {
            expand();
        }
    }

    public final void setDisclaimer(@NotNull com.disney.wdpro.qr_core.ui.a texts) {
        Intrinsics.checkNotNullParameter(texts, "texts");
        this.expandQRCodeDisclaimer.setText(texts.f());
        this.expandQRCodeDisclaimerTwo.setText(texts.g());
        this.expandQRCodeDisclaimerThree.setText(texts.h());
        this.expandQRCodeDisclaimerFour.setText(texts.i());
        this.expandQRCodeDisclaimerBullet.setText(texts.a());
        this.expandQRCodeDisclaimerBulletTwo.setText(texts.b());
        this.expandQRCodeDisclaimerBulletThree.setText(texts.c());
        this.expandQRCodeDisclaimerBulletFour.setText(texts.d());
        this.expandQRCodeDisclaimerBulletFive.setText(texts.e());
        this.expandQRCodeDisclaimerFive.setText(texts.j());
        this.expandQRCodeDisclaimerSix.setText(texts.k());
        this.expandText.setText(texts.m());
        this.expandText.setContentDescription(texts.l());
    }

    public final void setExpandCallback(@NotNull Function1<? super Boolean, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.expandCallback = action;
    }

    public final void setState(boolean expanded) {
        this.expanded = expanded;
        onExpandClick();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExpandableGlueTextViewIcons(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExpandableGlueTextViewIcons(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.expandAnimation = R.anim.left_expand_textview;
        this.collapseAnimation = R.anim.left_collapse_textview;
        e50.d dVarC = e50.d.c(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(dVarC, "inflate(...)");
        TextView textView = dVarC.expandIconLeft;
        Intrinsics.checkNotNullExpressionValue(textView, "expandIconLeft");
        this.expandIcon = textView;
        TextView textView2 = dVarC.expandText;
        Intrinsics.checkNotNullExpressionValue(textView2, "expandText");
        this.expandText = textView2;
        TextView textView3 = dVarC.tvQrDisclaimer1;
        Intrinsics.checkNotNullExpressionValue(textView3, "tvQrDisclaimer1");
        this.expandQRCodeDisclaimer = textView3;
        TextView textView4 = dVarC.tvQrDisclaimer2;
        Intrinsics.checkNotNullExpressionValue(textView4, "tvQrDisclaimer2");
        this.expandQRCodeDisclaimerTwo = textView4;
        TextView textView5 = dVarC.iconLinkExistingReservation;
        Intrinsics.checkNotNullExpressionValue(textView5, "iconLinkExistingReservation");
        this.expandIconIconLink = textView5;
        TextView textView6 = dVarC.tvQrDisclaimer3;
        Intrinsics.checkNotNullExpressionValue(textView6, "tvQrDisclaimer3");
        this.expandQRCodeDisclaimerThree = textView6;
        TextView textView7 = dVarC.allParksIcon;
        Intrinsics.checkNotNullExpressionValue(textView7, "allParksIcon");
        this.expandIconAllParks = textView7;
        TextView textView8 = dVarC.tvQrDisclaimer4;
        Intrinsics.checkNotNullExpressionValue(textView8, "tvQrDisclaimer4");
        this.expandQRCodeDisclaimerFour = textView8;
        TextView textView9 = dVarC.allParksIconTwo;
        Intrinsics.checkNotNullExpressionValue(textView9, "allParksIconTwo");
        this.expandIconAllParksTwo = textView9;
        TextView textView10 = dVarC.tvDisclaimerBullet1;
        Intrinsics.checkNotNullExpressionValue(textView10, "tvDisclaimerBullet1");
        this.expandQRCodeDisclaimerBullet = textView10;
        TextView textView11 = dVarC.tvDisclaimerBullet2;
        Intrinsics.checkNotNullExpressionValue(textView11, "tvDisclaimerBullet2");
        this.expandQRCodeDisclaimerBulletTwo = textView11;
        TextView textView12 = dVarC.tvDisclaimerBullet3;
        Intrinsics.checkNotNullExpressionValue(textView12, "tvDisclaimerBullet3");
        this.expandQRCodeDisclaimerBulletThree = textView12;
        TextView textView13 = dVarC.tvDisclaimerBullet4;
        Intrinsics.checkNotNullExpressionValue(textView13, "tvDisclaimerBullet4");
        this.expandQRCodeDisclaimerBulletFour = textView13;
        TextView textView14 = dVarC.tvDisclaimerBullet5;
        Intrinsics.checkNotNullExpressionValue(textView14, "tvDisclaimerBullet5");
        this.expandQRCodeDisclaimerBulletFive = textView14;
        TextView textView15 = dVarC.tvQrDisclaimer5;
        Intrinsics.checkNotNullExpressionValue(textView15, "tvQrDisclaimer5");
        this.expandQRCodeDisclaimerFive = textView15;
        TextView textView16 = dVarC.iconFriendsFamily;
        Intrinsics.checkNotNullExpressionValue(textView16, "iconFriendsFamily");
        this.expandIconFriendsFamily = textView16;
        TextView textView17 = dVarC.tvQrDisclamer6;
        Intrinsics.checkNotNullExpressionValue(textView17, "tvQrDisclamer6");
        this.expandQRCodeDisclaimerSix = textView17;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ExpandableGlueTextView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        if (typedArrayObtainStyledAttributes.getInt(R.styleable.ExpandableGlueTextView_expandGlueIcon, 0) == 1) {
            this.expandIcon.setVisibility(8);
            TextView textView18 = dVarC.expandIconRight;
            Intrinsics.checkNotNullExpressionValue(textView18, "expandIconRight");
            this.expandIcon = textView18;
            textView18.setVisibility(0);
            this.expandAnimation = R.anim.right_expand_textview;
            this.collapseAnimation = R.anim.right_collapse_textview;
        }
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        extractAttributes(context, attributeSet);
        this.expandIcon.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.view.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.onExpandClick();
            }
        });
        this.expandText.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.view.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.onExpandClick();
            }
        });
    }

    public /* synthetic */ ExpandableGlueTextViewIcons(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}

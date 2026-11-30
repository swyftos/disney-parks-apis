package com.disney.wdpro.dinecheckin.partymix;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationManagerCompat;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.hkdlprofile.constants.ProfileConstants;
import com.disney.id.android.OneIDSCALPController;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.dinecheckin.checkin.CheckInActivity;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInNameFloatLabelTextField;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInPhoneNumberFloatLabelTextField;
import com.disney.wdpro.dinecheckin.model.SelectableOptionWrapper;
import com.disney.wdpro.dinecheckin.model.SingleSelectionWrapper;
import com.disney.wdpro.dinecheckin.model.StepperOptionsWrapper;
import com.disney.wdpro.dinecheckin.partymix.QuestionnaireFragment;
import com.disney.wdpro.dinecheckin.partymix.sections.ContactSection;
import com.disney.wdpro.dinecheckin.partymix.sections.DropDownMenuSectionView;
import com.disney.wdpro.dinecheckin.partymix.sections.MultipleSelectionSectionView;
import com.disney.wdpro.dinecheckin.partymix.sections.MultipleSelectionWithFooterSectionView;
import com.disney.wdpro.dinecheckin.partymix.sections.ParentSingleStepperSectionView;
import com.disney.wdpro.dinecheckin.partymix.sections.SingleStepperSectionView;
import com.disney.wdpro.dinecheckin.partymix.sections.StandaloneMessageSectionView;
import com.disney.wdpro.dinecheckin.views.SectionInlineMessage;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import gq.n;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nq.l;
import pq.ParentSingleStepperSectionData;
import pq.StandaloneMessageSectionData;
import pq.k;
import pq.m;
import pu.i;
import yp.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u008c\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 ®\u00012\u00020\u00012\u00020\u0002:\u0002¯\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u0019\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0013\u0010\u001c\u001a\u00020\u0005*\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u0004J#\u0010\"\u001a\u00020\u0005*\u00020\u001f2\u0006\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b$\u0010\u0019J\u0017\u0010%\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b%\u0010\u0013J\u0017\u0010'\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u001bH\u0002¢\u0006\u0004\b'\u0010\u001dJ\u0017\u0010(\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u001bH\u0002¢\u0006\u0004\b(\u0010\u001dJ\u001f\u0010*\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010)2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b*\u0010+J\u0019\u0010,\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b.\u0010-J\u0019\u0010/\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b/\u0010-J)\u00104\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u00102\u0006\u00101\u001a\u00020\u00102\b\b\u0002\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u0010H\u0002¢\u0006\u0004\b7\u0010\u0013J\u0017\u00108\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u0010H\u0002¢\u0006\u0004\b8\u0010\u0013J\u0019\u0010:\u001a\u0004\u0018\u0001092\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b:\u0010;J\u0019\u0010=\u001a\u0004\u0018\u00010<2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b=\u0010>J\u001f\u0010@\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010?\u001a\u00020\u0010H\u0002¢\u0006\u0004\b@\u0010AJ\u001f\u0010D\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\bF\u0010\u0013J\u0017\u0010G\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\bG\u0010\u0013J\u0019\u0010I\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010HH\u0002¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020KH\u0002¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020\u00052\u0006\u0010?\u001a\u00020\u0010H\u0002¢\u0006\u0004\bN\u0010\u0013J\u000f\u0010O\u001a\u00020\u0005H\u0002¢\u0006\u0004\bO\u0010\u0004J\u0017\u0010Q\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020PH\u0002¢\u0006\u0004\bQ\u0010RJ\u0017\u0010T\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020SH\u0002¢\u0006\u0004\bT\u0010UJ\u0019\u0010X\u001a\u0004\u0018\u00010\u001b2\u0006\u0010W\u001a\u00020VH\u0002¢\u0006\u0004\bX\u0010YJ\u0019\u0010[\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010ZH\u0002¢\u0006\u0004\b[\u0010\\J\u0017\u0010^\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020]H\u0002¢\u0006\u0004\b^\u0010_J\u0017\u0010a\u001a\u00020\u00052\u0006\u0010`\u001a\u00020\u0010H\u0002¢\u0006\u0004\ba\u0010\u0013J\u0017\u0010b\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020]H\u0002¢\u0006\u0004\bb\u0010_J\u000f\u0010c\u001a\u00020\u0005H\u0002¢\u0006\u0004\bc\u0010\u0004J\u000f\u0010d\u001a\u00020\u0005H\u0002¢\u0006\u0004\bd\u0010\u0004J\u000f\u0010e\u001a\u00020\u0005H\u0002¢\u0006\u0004\be\u0010\u0004J\u0017\u0010h\u001a\u0002022\u0006\u0010g\u001a\u00020fH\u0002¢\u0006\u0004\bh\u0010iJ\u0017\u0010k\u001a\u00020\u00052\u0006\u0010j\u001a\u00020]H\u0002¢\u0006\u0004\bk\u0010_J\u0019\u0010l\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010BH\u0002¢\u0006\u0004\bl\u0010mJ'\u0010r\u001a\u00020\u00052\u0006\u0010o\u001a\u00020n2\u0006\u0010p\u001a\u00020\u00102\u0006\u0010q\u001a\u00020\u0010H\u0002¢\u0006\u0004\br\u0010sJ\u000f\u0010u\u001a\u00020tH\u0016¢\u0006\u0004\bu\u0010vJ\u0019\u0010x\u001a\u00020\u00052\b\u0010w\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\bx\u0010\nJ+\u0010}\u001a\u00020\u001b2\u0006\u0010z\u001a\u00020y2\b\u0010|\u001a\u0004\u0018\u00010{2\b\u0010w\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b}\u0010~J\u0019\u0010\u007f\u001a\u00020\u00052\b\u0010w\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u007f\u0010\nJ\u0011\u0010\u0080\u0001\u001a\u00020\u0005H\u0016¢\u0006\u0005\b\u0080\u0001\u0010\u0004J%\u0010\u0082\u0001\u001a\u00020\u00052\u0007\u0010\u0081\u0001\u001a\u00020\u001b2\b\u0010w\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001a\u0010\u0085\u0001\u001a\u00020\u00052\u0007\u0010\u0084\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u0085\u0001\u0010\nR\u001a\u0010\u0087\u0001\u001a\u00030\u0086\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001c\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R7\u0010\u008f\u0001\u001a\"\u0012\u0004\u0012\u00020\u0010\u0012\u0005\u0012\u00030\u008d\u00010\u008c\u0001j\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0005\u0012\u00030\u008d\u0001`\u008e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R!\u0010\u0096\u0001\u001a\u00030\u0091\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R!\u0010\u009b\u0001\u001a\u00030\u0097\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0098\u0001\u0010\u0093\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R!\u0010 \u0001\u001a\u00030\u009c\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009d\u0001\u0010\u0093\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R1\u0010¢\u0001\u001a\n\u0012\u0005\u0012\u00030\u0091\u00010¡\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R1\u0010¨\u0001\u001a\n\u0012\u0005\u0012\u00030\u0097\u00010¡\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¨\u0001\u0010£\u0001\u001a\u0006\b©\u0001\u0010¥\u0001\"\u0006\bª\u0001\u0010§\u0001R1\u0010«\u0001\u001a\n\u0012\u0005\u0012\u00030\u009c\u00010¡\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b«\u0001\u0010£\u0001\u001a\u0006\b¬\u0001\u0010¥\u0001\"\u0006\b\u00ad\u0001\u0010§\u0001¨\u0006°\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireFragment;", "Lqp/c;", "Landroidx/lifecycle/d0;", "<init>", "()V", "", "U3", "Landroid/os/Bundle;", "bundle", "Z3", "(Landroid/os/Bundle;)V", "W3", "Lcom/disney/wdpro/dinecheckin/partymix/a;", "state", "N3", "(Lcom/disney/wdpro/dinecheckin/partymix/a;)V", "", "sectionId", "h4", "(Ljava/lang/String;)V", "X3", "v3", "Lnq/j;", "modelWrapper", "O3", "(Lnq/j;)V", "T3", "Landroid/view/View;", "y3", "(Landroid/view/View;)V", ProfileConstants.PROFILE_SVC_VERSION_V3, "Landroidx/constraintlayout/widget/c;", "section", "sectionAbove", "f3", "(Landroidx/constraintlayout/widget/c;Landroid/view/View;Landroid/view/View;)V", "P3", "z3", "divider", "a3", "c3", "", "u3", "(Ljava/lang/String;)Ljava/util/List;", "i3", "(Ljava/lang/String;)Landroid/view/View;", "s3", "q3", "fromId", "toId", "", "revertHeaderToInactive", "b4", "(Ljava/lang/String;Ljava/lang/String;Z)V", "targetSectionId", "R3", "c4", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader;", "k3", "(Ljava/lang/String;)Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader;", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "l3", "(Ljava/lang/String;)Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "subtitle", "i4", "(Ljava/lang/String;Ljava/lang/String;)V", "Loq/a;", "buttonState", "g4", "(Ljava/lang/String;Loq/a;)V", "Y3", "w3", "Lxp/b;", "E3", "(Lxp/b;)V", "Lxp/a;", "F3", "(Lxp/a;)V", "D3", "C3", "Lxp/b$d;", "x3", "(Lxp/b$d;)V", "Lxp/b$e;", "f4", "(Lxp/b$e;)V", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$b;", "nameType", "r3", "(Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$b;)Landroid/view/View;", "Lvq/b;", "I3", "(Lvq/b;)V", "Lvq/a;", "L3", "(Lvq/a;)V", "privacyPolicyString", "h3", "J3", "M3", "e3", "G3", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "A3", "(Landroid/content/Context;)Z", "notificationsModelWrapper", "a4", "H3", "(Loq/a;)V", "Landroid/widget/TextView;", "icon", "iconNumber", OneIDSCALPController.USE_VERSION_DEFAULT, "S3", "(Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;)V", "Lsp/b;", "G2", "()Lsp/b;", "savedInstanceState", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "onResume", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "Lyp/j;", "binding", "Lyp/j;", "Lcom/disney/wdpro/dinecheckin/partymix/sections/ContactSection;", "contactSection", "Lcom/disney/wdpro/dinecheckin/partymix/sections/ContactSection;", "Ljava/util/LinkedHashMap;", "Lpq/m;", "Lkotlin/collections/LinkedHashMap;", "sections", "Ljava/util/LinkedHashMap;", "Lcom/disney/wdpro/dinecheckin/partymix/b;", "viewModel$delegate", "Lkotlin/Lazy;", "t3", "()Lcom/disney/wdpro/dinecheckin/partymix/b;", "viewModel", "Lxp/c;", "contactViewModel$delegate", "j3", "()Lxp/c;", "contactViewModel", "Lvq/c;", "notificationViewModel$delegate", "m3", "()Lvq/c;", "notificationViewModel", "Lpu/i;", "questionnaireViewModelFactory", "Lpu/i;", "p3", "()Lpu/i;", "setQuestionnaireViewModelFactory", "(Lpu/i;)V", "questionnaireContactViewModelFactory", "o3", "setQuestionnaireContactViewModelFactory", "notificationViewModelFactory", "n3", "setNotificationViewModelFactory", "Companion", "a", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuestionnaireFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuestionnaireFragment.kt\ncom/disney/wdpro/dinecheckin/partymix/QuestionnaireFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,752:1\n41#2,2:753\n29#2:755\n43#2:756\n41#2,2:757\n29#2:759\n43#2:760\n41#2,2:761\n29#2:763\n43#2:764\n41#2,2:765\n29#2:767\n43#2:768\n41#2,2:769\n29#2:771\n43#2:772\n13#2,3:791\n16#2:795\n13#2,3:796\n16#2:800\n13#2,3:801\n16#2:805\n1#3:773\n327#4,4:774\n1878#5,3:778\n1869#5,2:781\n1869#5,2:783\n1869#5,2:785\n1869#5,2:787\n1869#5,2:789\n1869#5,2:806\n1869#5,2:808\n13#6:794\n13#6:799\n13#6:804\n*S KotlinDebug\n*F\n+ 1 QuestionnaireFragment.kt\ncom/disney/wdpro/dinecheckin/partymix/QuestionnaireFragment\n*L\n150#1:753,2\n150#1:755\n150#1:756\n151#1:757,2\n151#1:759\n151#1:760\n152#1:761,2\n152#1:763\n152#1:764\n157#1:765,2\n157#1:767\n157#1:768\n158#1:769,2\n158#1:771\n158#1:772\n112#1:791,3\n112#1:795\n116#1:796,3\n116#1:800\n120#1:801,3\n120#1:805\n253#1:774,4\n269#1:778,3\n364#1:781,2\n403#1:783,2\n493#1:785,2\n501#1:787,2\n543#1:789,2\n393#1:806,2\n549#1:808,2\n112#1:794\n116#1:799\n120#1:804\n*E\n"})
public final class QuestionnaireFragment extends qp.c implements d0 {
    private j binding;
    private ContactSection contactSection;
    public static final int $stable = 8;
    private final LinkedHashMap<String, m> sections = new LinkedHashMap<>();

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = gq.e.c(new Function0() { // from class: nq.e
        public final Object invoke() {
            return QuestionnaireFragment.j4(this.a);
        }
    });

    /* JADX INFO: renamed from: contactViewModel$delegate, reason: from kotlin metadata */
    private final Lazy contactViewModel = gq.e.c(new Function0() { // from class: nq.f
        public final Object invoke() {
            return QuestionnaireFragment.g3(this.a);
        }
    });

    /* JADX INFO: renamed from: notificationViewModel$delegate, reason: from kotlin metadata */
    private final Lazy notificationViewModel = gq.e.c(new Function0() { // from class: nq.g
        public final Object invoke() {
            return QuestionnaireFragment.B3(this.a);
        }
    });

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[hq.b.values().length];
            try {
                iArr[hq.b.CHECK_IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[hq.b.WALK_UP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CheckInNameFloatLabelTextField.b.values().length];
            try {
                iArr2[CheckInNameFloatLabelTextField.b.FIRST.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[CheckInNameFloatLabelTextField.b.LAST.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$observe$1\n+ 2 QuestionnaireFragment.kt\ncom/disney/wdpro/dinecheckin/partymix/QuestionnaireFragment\n*L\n1#1,43:1\n150#2:44\n*E\n"})
    public static final class c<T> implements s0 {
        public c() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Multi-variable type inference failed */
        public final void onChanged(T t) throws NoWhenBranchMatchedException {
            QuestionnaireFragment.this.N3((a) t);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$observe$1\n+ 2 QuestionnaireFragment.kt\ncom/disney/wdpro/dinecheckin/partymix/QuestionnaireFragment\n*L\n1#1,43:1\n151#2:44\n*E\n"})
    public static final class d<T> implements s0 {
        public d() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Multi-variable type inference failed */
        public final void onChanged(T t) throws NoWhenBranchMatchedException {
            QuestionnaireFragment.this.E3((xp.b) t);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$observe$1\n+ 2 QuestionnaireFragment.kt\ncom/disney/wdpro/dinecheckin/partymix/QuestionnaireFragment\n*L\n1#1,43:1\n153#2,4:44\n*E\n"})
    public static final class e<T> implements s0 {
        public e() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void onChanged(T t) {
            gq.e.a(QuestionnaireFragment.this.contactSection, (oq.a) t, h.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$observe$1\n+ 2 QuestionnaireFragment.kt\ncom/disney/wdpro/dinecheckin/partymix/QuestionnaireFragment\n*L\n1#1,43:1\n157#2:44\n*E\n"})
    public static final class f<T> implements s0 {
        public f() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void onChanged(T t) {
            QuestionnaireFragment.this.I3((vq.b) t);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$observe$1\n+ 2 QuestionnaireFragment.kt\ncom/disney/wdpro/dinecheckin/partymix/QuestionnaireFragment\n*L\n1#1,43:1\n158#2:44\n*E\n"})
    public static final class g<T> implements s0 {
        public g() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void onChanged(T t) {
            QuestionnaireFragment.this.H3((oq.a) t);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class h implements Function2<ContactSection, oq.a, Unit> {
        public static final h INSTANCE = new h();

        h() {
        }

        public final void a(ContactSection contactSection, oq.a aVar) {
            Intrinsics.checkNotNullParameter(contactSection, "section");
            Intrinsics.checkNotNullParameter(aVar, "state");
            contactSection.b(aVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((ContactSection) obj, (oq.a) obj2);
            return Unit.INSTANCE;
        }
    }

    private final boolean A3(Context context) {
        return NotificationManagerCompat.from(context.getApplicationContext()).areNotificationsEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final vq.c B3(QuestionnaireFragment questionnaireFragment) {
        questionnaireFragment.n3();
        return (vq.c) v1.c(questionnaireFragment, (u1.c) null).a(vq.c.class);
    }

    private final void C3() {
        t3().u("contact");
    }

    private final void D3(String subtitle) {
        t3().R("contact", subtitle);
        com.disney.wdpro.dinecheckin.partymix.b.O(t3(), null, pp.b.Review, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void E3(xp.b state) throws NoWhenBranchMatchedException {
        if (state instanceof xp.b.C0148b) {
            F3(((xp.b.C0148b) state).getModelWrapper());
            return;
        }
        if (state instanceof xp.b.c) {
            D3(((xp.b.c) state).a());
            return;
        }
        if (state instanceof xp.b.a) {
            C3();
            return;
        }
        if (state instanceof xp.b.f) {
            t3().R("contact", ((xp.b.f) state).a());
        } else if (state instanceof xp.b.d) {
            x3((xp.b.d) state);
        } else if (state instanceof xp.b.e) {
            f4((xp.b.e) state);
        }
    }

    private final void F3(xp.a modelWrapper) {
        ContactSection contactSection = this.contactSection;
        if (contactSection != null) {
            contactSection.f(modelWrapper, t3(), j3());
        }
    }

    private final void G3() {
        j jVar = this.binding;
        if (jVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jVar = null;
        }
        TextView textView = jVar.phoneNumberErrorMessage;
        Intrinsics.checkNotNullExpressionValue(textView, "phoneNumberErrorMessage");
        gq.m.p(textView);
        TextView textView2 = jVar.phoneNumberErrorIcon;
        Intrinsics.checkNotNullExpressionValue(textView2, "phoneNumberErrorIcon");
        gq.m.p(textView2);
        View view = jVar.phoneNumberErrorLine;
        Intrinsics.checkNotNullExpressionValue(view, "phoneNumberErrorLine");
        gq.m.p(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H3(oq.a state) {
        j jVar = null;
        if (state instanceof oq.a.b) {
            j jVar2 = this.binding;
            if (jVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                jVar = jVar2;
            }
            jVar.contactInformationButton.setEnabled(true);
            return;
        }
        if (state instanceof oq.a.C0108a) {
            j jVar3 = this.binding;
            if (jVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                jVar = jVar3;
            }
            jVar.contactInformationButton.setEnabled(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I3(vq.b state) {
        if (state instanceof vq.b.C0140b) {
            J3(((vq.b.C0140b) state).getModelWrapper());
            return;
        }
        if (state instanceof vq.b.e) {
            a4(((vq.b.e) state).getNotificationsModel());
            return;
        }
        if (state instanceof vq.b.d) {
            M3();
        } else if (state instanceof vq.b.a) {
            G3();
        } else if (state instanceof vq.b.c) {
            L3(((vq.b.c) state).a());
        }
    }

    private final void J3(vq.a modelWrapper) {
        j jVar = this.binding;
        j jVar2 = null;
        if (jVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jVar = null;
        }
        jVar.notificationHeader.setText(modelWrapper.getNotificationsModuleTitle());
        j jVar3 = this.binding;
        if (jVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jVar3 = null;
        }
        jVar3.notificationSubHeader.setText(modelWrapper.getNotificationsModuleNotificationsEnabledReminder());
        j jVar4 = this.binding;
        if (jVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jVar4 = null;
        }
        TextView textView = jVar4.usPhoneNumberPromptIcon;
        Intrinsics.checkNotNullExpressionValue(textView, "usPhoneNumberPromptIcon");
        String notificationsModuleSmsIcon = modelWrapper.getNotificationsModuleSmsIcon();
        String string = getString(op.g.dine_questionnaire_notifications_module_sms_icon);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        S3(textView, notificationsModuleSmsIcon, string);
        j jVar5 = this.binding;
        if (jVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jVar5 = null;
        }
        TextView textView2 = jVar5.notificationSubHeaderIcon;
        Intrinsics.checkNotNullExpressionValue(textView2, "notificationSubHeaderIcon");
        String notificationsModuleNotificationsEnabledIcon = modelWrapper.getNotificationsModuleNotificationsEnabledIcon();
        String string2 = getString(op.g.dine_questionnaire_notifications_module_notifications_enabled_icon);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        S3(textView2, notificationsModuleNotificationsEnabledIcon, string2);
        j jVar6 = this.binding;
        if (jVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jVar6 = null;
        }
        Button button = jVar6.contactInformationButton;
        button.setText(modelWrapper.getSubmitButtonText());
        button.setOnClickListener(new View.OnClickListener() { // from class: nq.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QuestionnaireFragment.K3(this.a, view);
            }
        });
        e3();
        j jVar7 = this.binding;
        if (jVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jVar7 = null;
        }
        jVar7.usPhoneNumberPrompt.setText(modelWrapper.getNotificationsModuleSmsReminder());
        j jVar8 = this.binding;
        if (jVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jVar8 = null;
        }
        jVar8.textMessageContactDisclaimer.setText(modelWrapper.getNotificationsModuleSmsDisclaimer());
        j jVar9 = this.binding;
        if (jVar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jVar9 = null;
        }
        CheckInPhoneNumberFloatLabelTextField checkInPhoneNumberFloatLabelTextField = jVar9.phoneNumberTextField;
        checkInPhoneNumberFloatLabelTextField.setListener(m3());
        checkInPhoneNumberFloatLabelTextField.setText(modelWrapper.getProfilePhoneNumber());
        j jVar10 = this.binding;
        if (jVar10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jVar10 = null;
        }
        jVar10.phoneNumberErrorMessage.setText(modelWrapper.getPhoneNumberErrorMessage());
        h3(modelWrapper.getNotificationsModulePrivacyRights());
        j jVar11 = this.binding;
        if (jVar11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            jVar2 = jVar11;
        }
        SectionInlineMessage sectionInlineMessage = jVar2.inlineMessage;
        Intrinsics.checkNotNullExpressionValue(sectionInlineMessage, "inlineMessage");
        zq.a.a(sectionInlineMessage, modelWrapper.getInlineMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K3(QuestionnaireFragment questionnaireFragment, View view) {
        questionnaireFragment.m3().H();
    }

    private final void L3(vq.a modelWrapper) {
        j jVar = this.binding;
        if (jVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jVar = null;
        }
        jVar.notificationSubHeader.setText(modelWrapper.getNotificationsModuleNotificationsEnabledReminder());
    }

    private final void M3() {
        j jVar = this.binding;
        if (jVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jVar = null;
        }
        jVar.phoneNumberTextField.showNotValid(true);
        TextView textView = jVar.phoneNumberErrorMessage;
        Intrinsics.checkNotNullExpressionValue(textView, "phoneNumberErrorMessage");
        gq.m.r(textView);
        TextView textView2 = jVar.phoneNumberErrorIcon;
        Intrinsics.checkNotNullExpressionValue(textView2, "phoneNumberErrorIcon");
        gq.m.r(textView2);
        View view = jVar.phoneNumberErrorLine;
        Intrinsics.checkNotNullExpressionValue(view, "phoneNumberErrorLine");
        gq.m.r(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void N3(a state) throws NoWhenBranchMatchedException {
        if (state instanceof a.c) {
            O3(((a.c) state).a());
            return;
        }
        if (state instanceof a.g) {
            a.g gVar = (a.g) state;
            if (Intrinsics.areEqual(gVar.getToId(), "notification")) {
                c4(gVar.getFromId());
                return;
            } else {
                b4(gVar.getFromId(), gVar.getToId(), gVar.getRevertHeaderToInactive());
                return;
            }
        }
        if (state instanceof a.j) {
            a.j jVar = (a.j) state;
            i4(jVar.getSectionId(), jVar.getSubtitle());
            return;
        }
        if (state instanceof a.h) {
            a.h hVar = (a.h) state;
            g4(hVar.getSectionId(), hVar.getButtonState());
            return;
        }
        if (state instanceof a.e) {
            Y3(((a.e) state).a());
            return;
        }
        if (state instanceof a.C0041a) {
            w3(((a.C0041a) state).a());
            return;
        }
        if (state instanceof a.i) {
            h4(((a.i) state).getSectionId());
            return;
        }
        if (state instanceof a.f) {
            X3(((a.f) state).getSectionId());
        } else if (state instanceof a.b) {
            v3(((a.b) state).getSectionId());
        } else if (state instanceof a.d) {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((a.d) state).getUrl())));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11, types: [android.view.View, com.disney.wdpro.dinecheckin.partymix.sections.ContactSection] */
    private final void O3(nq.j modelWrapper) throws NoWhenBranchMatchedException {
        Drawable drawable;
        j jVar = this.binding;
        j jVar2 = null;
        if (jVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jVar = null;
        }
        jVar.facilityName.setText(modelWrapper.g());
        j jVar3 = this.binding;
        if (jVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jVar3 = null;
        }
        jVar3.facilityLocation.setText(modelWrapper.f());
        Context context = getContext();
        if (context != null && (drawable = context.getDrawable(modelWrapper.j().getGradientResource())) != null) {
            j jVar4 = this.binding;
            if (jVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                jVar4 = null;
            }
            jVar4.gradient.setBackground(drawable);
        }
        Context context2 = getContext();
        if (context2 != null && modelWrapper.k() == hq.b.WALK_UP) {
            ?? contactSection = new ContactSection(context2);
            y3(contactSection);
            this.contactSection = contactSection;
        }
        T3(modelWrapper);
        V3();
        int i = b.$EnumSwitchMapping$0[modelWrapper.k().ordinal()];
        if (i == 1) {
            j jVar5 = this.binding;
            if (jVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                jVar5 = null;
            }
            LinearLayout linearLayout = jVar5.checkInHeader;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "checkInHeader");
            gq.m.r(linearLayout);
            j jVar6 = this.binding;
            if (jVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                jVar6 = null;
            }
            jVar6.checkInTime.setText(modelWrapper.o());
            j jVar7 = this.binding;
            if (jVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                jVar2 = jVar7;
            }
            jVar2.checkInTimeSubtitle.setText(modelWrapper.n());
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (modelWrapper.p()) {
                j jVar8 = this.binding;
                if (jVar8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    jVar8 = null;
                }
                LinearLayout linearLayout2 = jVar8.walkUpHeader;
                Intrinsics.checkNotNullExpressionValue(linearLayout2, "walkUpHeader");
                gq.m.r(linearLayout2);
                j jVar9 = this.binding;
                if (jVar9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    jVar9 = null;
                }
                jVar9.walkUpTime.setText(modelWrapper.o());
                j jVar10 = this.binding;
                if (jVar10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    jVar2 = jVar10;
                }
                jVar2.walkUpTimeSubtitle.setText(modelWrapper.n());
            } else {
                j jVar11 = this.binding;
                if (jVar11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    jVar11 = null;
                }
                LinearLayout linearLayout3 = jVar11.walkUpHeader;
                Intrinsics.checkNotNullExpressionValue(linearLayout3, "walkUpHeader");
                gq.m.p(linearLayout3);
                j jVar12 = this.binding;
                if (jVar12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    jVar12 = null;
                }
                TextView textView = jVar12.clockIcon;
                Intrinsics.checkNotNullExpressionValue(textView, "clockIcon");
                gq.m.p(textView);
                j jVar13 = this.binding;
                if (jVar13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    jVar13 = null;
                }
                jVar13.clockContainer.setBackground(null);
                j jVar14 = this.binding;
                if (jVar14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    jVar2 = jVar14;
                }
                View view = jVar2.gradient;
                Intrinsics.checkNotNullExpressionValue(view, "gradient");
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = 0;
                view.setLayoutParams(marginLayoutParams);
            }
        }
        if (modelWrapper.a() == null) {
            P3(modelWrapper);
        } else {
            z3(modelWrapper.a());
        }
    }

    private final void P3(final nq.j modelWrapper) {
        j jVar = this.binding;
        j jVar2 = null;
        if (jVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jVar = null;
        }
        LayoutTransition layoutTransition = jVar.checkInRootLayout.getLayoutTransition();
        layoutTransition.setDuration(350L);
        layoutTransition.setInterpolator(2, new DecelerateInterpolator());
        layoutTransition.setInterpolator(0, new DecelerateInterpolator());
        Intrinsics.checkNotNull(layoutTransition);
        j jVar3 = this.binding;
        if (jVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            jVar2 = jVar3;
        }
        ConstraintLayout constraintLayout = jVar2.checkInRootLayout;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "checkInRootLayout");
        gq.h.d(layoutTransition, constraintLayout, null, null, 6, null);
        new Handler().postDelayed(new Runnable() { // from class: nq.d
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // java.lang.Runnable
            public final void run() throws NoWhenBranchMatchedException {
                QuestionnaireFragment.Q3(modelWrapper, this);
            }
        }, 850L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void Q3(nq.j jVar, QuestionnaireFragment questionnaireFragment) throws NoWhenBranchMatchedException {
        m mVar;
        Collection<l> collectionValues = jVar.e().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        l lVar = (l) CollectionsKt.firstOrNull(collectionValues);
        if (lVar == null || (mVar = questionnaireFragment.sections.get(lVar.getSection().getId())) == null) {
            return;
        }
        mVar.d();
        Iterator<T> it = mVar.getViews().iterator();
        while (it.hasNext()) {
            gq.m.r((View) it.next());
        }
        questionnaireFragment.a3(mVar.getBottomDivider());
        View viewS3 = questionnaireFragment.s3(lVar.getSection().getId());
        if (viewS3 != null) {
            questionnaireFragment.a3(viewS3);
        }
        CheckInCollapsibleSectionHeader.u(mVar.getCollapsibleHeader(), lVar.getHeaderModel(), false, false, 2, null);
        questionnaireFragment.t3().I();
    }

    private final void R3(String targetSectionId) {
        View viewQ3 = q3(targetSectionId);
        if (viewQ3 != null) {
            j jVar = this.binding;
            if (jVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                jVar = null;
            }
            jVar.questionnaireScrollView.scrollToDescendant(viewQ3);
        }
    }

    private final void S3(TextView icon, String iconNumber, String str) {
        ViewExtKt.k(icon, iconNumber, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v11, types: [android.view.View, com.disney.wdpro.dinecheckin.partymix.sections.MultipleSelectionWithFooterSectionView] */
    /* JADX WARN: Type inference failed for: r7v5, types: [android.view.View, com.disney.wdpro.dinecheckin.partymix.sections.StandaloneMessageSectionView] */
    /* JADX WARN: Type inference failed for: r7v6, types: [android.view.View, com.disney.wdpro.dinecheckin.partymix.sections.ParentSingleStepperSectionView] */
    /* JADX WARN: Type inference failed for: r7v7, types: [android.view.View, com.disney.wdpro.dinecheckin.partymix.sections.SingleStepperSectionView] */
    /* JADX WARN: Type inference failed for: r7v8, types: [android.view.View, com.disney.wdpro.dinecheckin.partymix.sections.DropDownMenuSectionView] */
    /* JADX WARN: Type inference failed for: r7v9, types: [android.view.View, com.disney.wdpro.dinecheckin.partymix.sections.MultipleSelectionSectionView] */
    private final void T3(nq.j modelWrapper) {
        ContactSection contactSection;
        Context context;
        Collection<SelectableOptionWrapper> collectionValues;
        List list;
        Object obj;
        Collection<SelectableOptionWrapper> collectionValues2;
        List list2;
        LinkedHashMap<String, m> linkedHashMap = this.sections;
        Collection<l> collectionValues3 = modelWrapper.e().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues3, "<get-values>(...)");
        int i = 0;
        for (Object obj2 : collectionValues3) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            l lVar = (l) obj2;
            xq.f section = lVar.getSection();
            if (section instanceof xq.c) {
                Context context2 = getContext();
                if (context2 != null) {
                    ?? multipleSelectionWithFooterSectionView = new MultipleSelectionWithFooterSectionView(context2);
                    xq.c cVar = (xq.c) lVar.getSection();
                    HashMap<String, SelectableOptionWrapper> map = modelWrapper.l().get(lVar.getSection().getId());
                    if (map != null && (collectionValues2 = map.values()) != null && (list2 = CollectionsKt.toList(collectionValues2)) != null) {
                        multipleSelectionWithFooterSectionView.n(cVar, list2, t3(), i, lVar.getNextCta());
                        y3(multipleSelectionWithFooterSectionView);
                        multipleSelectionWithFooterSectionView.s(lVar.getHeaderModel(), t3());
                        obj = multipleSelectionWithFooterSectionView;
                        linkedHashMap.put(lVar.getSection().getId(), (m) obj);
                    }
                }
            } else if (section instanceof xq.b) {
                Context context3 = getContext();
                if (context3 != null) {
                    ?? multipleSelectionSectionView = new MultipleSelectionSectionView(context3);
                    xq.b bVar = (xq.b) lVar.getSection();
                    HashMap<String, SelectableOptionWrapper> map2 = modelWrapper.l().get(lVar.getSection().getId());
                    if (map2 != null && (collectionValues = map2.values()) != null && (list = CollectionsKt.toList(collectionValues)) != null) {
                        multipleSelectionSectionView.f(bVar, list, t3(), i, lVar.getNextCta());
                        y3(multipleSelectionSectionView);
                        multipleSelectionSectionView.k(lVar.getHeaderModel(), t3());
                        obj = multipleSelectionSectionView;
                        linkedHashMap.put(lVar.getSection().getId(), (m) obj);
                    }
                }
            } else if (section instanceof xq.a) {
                Context context4 = getContext();
                if (context4 != null) {
                    ?? dropDownMenuSectionView = new DropDownMenuSectionView(context4);
                    xq.a aVar = (xq.a) lVar.getSection();
                    SingleSelectionWrapper singleSelectionWrapper = modelWrapper.d().get(lVar.getSection().getId());
                    if (singleSelectionWrapper != null) {
                        dropDownMenuSectionView.g(aVar, singleSelectionWrapper, t3(), i, lVar.getNextCta());
                        y3(dropDownMenuSectionView);
                        dropDownMenuSectionView.m(lVar.getHeaderModel(), t3());
                        obj = dropDownMenuSectionView;
                        linkedHashMap.put(lVar.getSection().getId(), (m) obj);
                    }
                }
            } else if (section instanceof xq.g) {
                Context context5 = getContext();
                if (context5 != null) {
                    ?? singleStepperSectionView = new SingleStepperSectionView(context5);
                    xq.g gVar = (xq.g) lVar.getSection();
                    StepperOptionsWrapper stepperOptionsWrapper = modelWrapper.m().get(lVar.getSection().getId());
                    if (stepperOptionsWrapper != null) {
                        singleStepperSectionView.g(gVar, stepperOptionsWrapper, t3(), t3(), i, lVar.getNextCta());
                        y3(singleStepperSectionView);
                        singleStepperSectionView.n(lVar.getHeaderModel(), t3());
                        obj = singleStepperSectionView;
                        linkedHashMap.put(lVar.getSection().getId(), (m) obj);
                    }
                }
            } else if (section instanceof xq.e) {
                Context context6 = getContext();
                if (context6 != null) {
                    ?? parentSingleStepperSectionView = new ParentSingleStepperSectionView(context6);
                    xq.e eVar = (xq.e) lVar.getSection();
                    String strB = modelWrapper.b();
                    StepperOptionsWrapper stepperOptionsWrapper2 = modelWrapper.m().get(lVar.getSection().getId());
                    if (stepperOptionsWrapper2 != null) {
                        parentSingleStepperSectionView.g(new ParentSingleStepperSectionData(eVar, strB, stepperOptionsWrapper2, lVar.getNestedSection(), lVar.getNestedSection() != null ? modelWrapper.m().get(lVar.getNestedSection().getId()) : null, t3(), t3(), modelWrapper.h(), modelWrapper.i(), !modelWrapper.p(), i), lVar.getNextCta());
                        y3(parentSingleStepperSectionView);
                        parentSingleStepperSectionView.m(lVar.getHeaderModel(), t3());
                        obj = parentSingleStepperSectionView;
                        linkedHashMap.put(lVar.getSection().getId(), (m) obj);
                    }
                }
            } else if ((section instanceof xq.h) && (context = getContext()) != null) {
                ?? standaloneMessageSectionView = new StandaloneMessageSectionView(context);
                standaloneMessageSectionView.f(new StandaloneMessageSectionData((xq.h) lVar.getSection(), t3(), i), lVar.getNextCta());
                y3(standaloneMessageSectionView);
                standaloneMessageSectionView.k(lVar.getHeaderModel(), t3());
                obj = standaloneMessageSectionView;
                linkedHashMap.put(lVar.getSection().getId(), (m) obj);
            }
            i = i2;
        }
        if (modelWrapper.k() != hq.b.WALK_UP || (contactSection = this.contactSection) == null) {
            return;
        }
        linkedHashMap.put("contact", contactSection);
        contactSection.k(modelWrapper.c(), j3());
    }

    private final void U3() {
        m0<a> stateLiveData = t3().getStateLiveData();
        n.a(this, stateLiveData);
        stateLiveData.observe(this, new c());
        m0<xp.b> stateLiveData2 = j3().getStateLiveData();
        n.a(this, stateLiveData2);
        stateLiveData2.observe(this, new d());
        m0<oq.a> m0VarF = j3().F();
        n.a(this, m0VarF);
        m0VarF.observe(this, new e());
        m0<vq.b> stateLiveData3 = m3().getStateLiveData();
        n.a(this, stateLiveData3);
        stateLiveData3.observe(this, new f());
        m0<oq.a> m0VarF2 = m3().F();
        n.a(this, m0VarF2);
        m0VarF2.observe(this, new g());
    }

    private final void V3() {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        j jVar = this.binding;
        j jVar2 = null;
        if (jVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jVar = null;
        }
        cVar.p(jVar.questionnaireScrollContentLayout);
        j jVar3 = this.binding;
        if (jVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jVar3 = null;
        }
        ConstraintLayout constraintLayout = jVar3.questionnaireHeader;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "questionnaireHeader");
        Collection<m> collectionValues = this.sections.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ConstraintLayout constraintLayout2 = (m) it.next();
            Intrinsics.checkNotNull(constraintLayout2, "null cannot be cast to non-null type android.view.View");
            f3(cVar, (View) constraintLayout2, (View) constraintLayout);
            constraintLayout = constraintLayout2;
        }
        j jVar4 = this.binding;
        if (jVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jVar4 = null;
        }
        ConstraintLayout constraintLayout3 = jVar4.notificationLayout;
        Intrinsics.checkNotNullExpressionValue(constraintLayout3, "notificationLayout");
        f3(cVar, constraintLayout3, (View) constraintLayout);
        j jVar5 = this.binding;
        if (jVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            jVar2 = jVar5;
        }
        cVar.i(jVar2.questionnaireScrollContentLayout);
    }

    private final void W3() {
        j jVar = this.binding;
        if (jVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jVar = null;
        }
        jVar.notificationLayout.getLayoutTransition().enableTransitionType(4);
    }

    private final void X3(String sectionId) {
        m mVar = this.sections.get(sectionId);
        ParentSingleStepperSectionView parentSingleStepperSectionView = mVar instanceof ParentSingleStepperSectionView ? (ParentSingleStepperSectionView) mVar : null;
        if (parentSingleStepperSectionView != null) {
            parentSingleStepperSectionView.q();
        }
    }

    private final void Y3(String sectionId) {
        m mVar = this.sections.get(sectionId);
        MultipleSelectionWithFooterSectionView multipleSelectionWithFooterSectionView = mVar instanceof MultipleSelectionWithFooterSectionView ? (MultipleSelectionWithFooterSectionView) mVar : null;
        if (multipleSelectionWithFooterSectionView != null) {
            multipleSelectionWithFooterSectionView.t();
        }
    }

    private final void Z3(Bundle bundle) {
        t3().L(bundle);
        j3().G();
        m3().I();
    }

    private final void a3(final View divider) {
        divider.animate().setStartDelay(100L).withStartAction(new Runnable() { // from class: nq.b
            @Override // java.lang.Runnable
            public final void run() {
                QuestionnaireFragment.b3(divider);
            }
        }).start();
    }

    private final void a4(vq.a notificationsModelWrapper) {
        Context context = getContext();
        if (context != null) {
            if (!A3(context)) {
                j jVar = this.binding;
                if (jVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    jVar = null;
                }
                String text = jVar.phoneNumberTextField.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                if (text.length() == 0) {
                    CheckInActivity activity = getActivity();
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.checkin.CheckInActivity");
                    activity.q2(new k.Model(notificationsModelWrapper.getSubmitHalfStackMessage(), notificationsModelWrapper.getSubmitHalfStackConfirmCTA(), notificationsModelWrapper.getSubmitHalfStackCancelCTA()));
                    return;
                }
            }
            CheckInActivity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.checkin.CheckInActivity");
            activity2.r2();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b3(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = gq.m.e(10);
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void b4(String fromId, String toId, boolean revertHeaderToInactive) throws NoWhenBranchMatchedException {
        CheckInCollapsibleSectionHeader.SummaryModel summaryModelL3;
        CheckInCollapsibleSectionHeader.SummaryModel summaryModelL4;
        j jVar = this.binding;
        j jVar2 = null;
        if (jVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jVar = null;
        }
        LayoutTransition layoutTransition = jVar.checkInRootLayout.getLayoutTransition();
        layoutTransition.setInterpolator(3, new AccelerateDecelerateInterpolator());
        layoutTransition.setInterpolator(1, new AccelerateDecelerateInterpolator());
        layoutTransition.setInterpolator(2, new AccelerateDecelerateInterpolator());
        layoutTransition.setInterpolator(0, new AccelerateDecelerateInterpolator());
        layoutTransition.setDuration(400L);
        Intrinsics.checkNotNull(layoutTransition);
        j jVar3 = this.binding;
        if (jVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            jVar2 = jVar3;
        }
        ConstraintLayout constraintLayout = jVar2.checkInRootLayout;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "checkInRootLayout");
        gq.h.d(layoutTransition, constraintLayout, null, null, 6, null);
        CheckInCollapsibleSectionHeader checkInCollapsibleSectionHeaderK3 = k3(fromId);
        if (checkInCollapsibleSectionHeaderK3 != null && (summaryModelL4 = l3(fromId)) != null) {
            CheckInCollapsibleSectionHeader.u(checkInCollapsibleSectionHeaderK3, summaryModelL4, revertHeaderToInactive, false, 4, null);
        }
        CheckInCollapsibleSectionHeader checkInCollapsibleSectionHeaderK4 = k3(toId);
        if (checkInCollapsibleSectionHeaderK4 != null && (summaryModelL3 = l3(toId)) != null) {
            CheckInCollapsibleSectionHeader.u(checkInCollapsibleSectionHeaderK4, summaryModelL3, false, false, 6, null);
        }
        List<View> listU3 = u3(fromId);
        if (listU3 != null) {
            for (View view : listU3) {
                if (Intrinsics.areEqual(fromId, "notification")) {
                    gq.m.q(view);
                } else {
                    gq.m.p(view);
                }
            }
        }
        List<View> listU4 = u3(toId);
        if (listU4 != null) {
            Iterator<T> it = listU4.iterator();
            while (it.hasNext()) {
                gq.m.r((View) it.next());
            }
        }
        View viewS3 = s3(fromId);
        View viewI3 = i3(fromId);
        View viewS4 = s3(toId);
        View viewI4 = i3(toId);
        if (!Intrinsics.areEqual(viewI3, viewS4) && viewI3 != null) {
            c3(viewI3);
        }
        if (!Intrinsics.areEqual(viewS3, viewI4) && viewS3 != null) {
            c3(viewS3);
        }
        if (viewS4 != null) {
            a3(viewS4);
        }
        if (viewI4 != null) {
            a3(viewI4);
        }
        R3(toId);
    }

    private final void c3(final View divider) {
        divider.animate().setStartDelay(100L).withStartAction(new Runnable() { // from class: nq.c
            @Override // java.lang.Runnable
            public final void run() {
                QuestionnaireFragment.d3(divider);
            }
        }).start();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void c4(String fromId) throws NoWhenBranchMatchedException {
        CheckInCollapsibleSectionHeader.SummaryModel summaryModelL3;
        CheckInCollapsibleSectionHeader checkInCollapsibleSectionHeaderK3 = k3(fromId);
        if (checkInCollapsibleSectionHeaderK3 != null && (summaryModelL3 = l3(fromId)) != null) {
            CheckInCollapsibleSectionHeader.u(checkInCollapsibleSectionHeaderK3, summaryModelL3, false, false, 4, null);
        }
        View viewI3 = i3(fromId);
        if (viewI3 != null) {
            c3(viewI3);
        }
        View viewS3 = s3(fromId);
        if (viewS3 != null) {
            c3(viewS3);
        }
        List<View> listU3 = u3(fromId);
        if (listU3 != null) {
            Iterator<T> it = listU3.iterator();
            while (it.hasNext()) {
                gq.m.p((View) it.next());
            }
        }
        j jVar = this.binding;
        if (jVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jVar = null;
        }
        jVar.questionnaireScrollContentLayout.postDelayed(new Runnable() { // from class: nq.a
            @Override // java.lang.Runnable
            public final void run() {
                QuestionnaireFragment.d4(this.a);
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d3(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = gq.m.e(1);
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d4(final QuestionnaireFragment questionnaireFragment) {
        j jVar = questionnaireFragment.binding;
        j jVar2 = null;
        if (jVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jVar = null;
        }
        ScrollView scrollView = jVar.questionnaireScrollView;
        j jVar3 = questionnaireFragment.binding;
        if (jVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jVar3 = null;
        }
        scrollView.smoothScrollTo(0, jVar3.questionnaireScrollContentLayout.getBottom());
        j jVar4 = questionnaireFragment.binding;
        if (jVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            jVar2 = jVar4;
        }
        jVar2.questionnaireScrollContentLayout.postDelayed(new Runnable() { // from class: nq.i
            @Override // java.lang.Runnable
            public final void run() {
                QuestionnaireFragment.e4(this.a);
            }
        }, 200L);
    }

    private final void e3() {
        Context context = getContext();
        if (context != null) {
            j jVar = null;
            if (A3(context)) {
                j jVar2 = this.binding;
                if (jVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    jVar2 = null;
                }
                TextView textView = jVar2.notificationSubHeader;
                Intrinsics.checkNotNullExpressionValue(textView, "notificationSubHeader");
                gq.m.r(textView);
                j jVar3 = this.binding;
                if (jVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    jVar = jVar3;
                }
                TextView textView2 = jVar.notificationSubHeaderIcon;
                Intrinsics.checkNotNullExpressionValue(textView2, "notificationSubHeaderIcon");
                gq.m.r(textView2);
                return;
            }
            j jVar4 = this.binding;
            if (jVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                jVar4 = null;
            }
            TextView textView3 = jVar4.notificationSubHeader;
            Intrinsics.checkNotNullExpressionValue(textView3, "notificationSubHeader");
            gq.m.p(textView3);
            j jVar5 = this.binding;
            if (jVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                jVar = jVar5;
            }
            TextView textView4 = jVar.notificationSubHeaderIcon;
            Intrinsics.checkNotNullExpressionValue(textView4, "notificationSubHeaderIcon");
            gq.m.p(textView4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e4(QuestionnaireFragment questionnaireFragment) {
        View viewS3 = questionnaireFragment.s3("notification");
        if (viewS3 != null) {
            questionnaireFragment.a3(viewS3);
        }
        List<View> listU3 = questionnaireFragment.u3("notification");
        if (listU3 != null) {
            for (View view : listU3) {
                view.setAlpha(0.0f);
                gq.m.r(view);
                view.animate().alpha(1.0f).setDuration(500L).start();
            }
        }
        j jVar = questionnaireFragment.binding;
        if (jVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jVar = null;
        }
        TextView textView = jVar.notificationHeader;
        Intrinsics.checkNotNullExpressionValue(textView, "notificationHeader");
        gq.m.l(textView, 100L);
    }

    private final void f3(androidx.constraintlayout.widget.c cVar, View view, View view2) {
        cVar.s(view.getId(), 3, view2.getId(), 4);
        cVar.s(view.getId(), 6, 0, 6);
        cVar.s(view.getId(), 7, 0, 7);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void f4(xp.b.e state) throws NoWhenBranchMatchedException {
        View viewR3 = r3(state.getNameType());
        if (viewR3 != null) {
            gq.m.q(viewR3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final xp.c g3(QuestionnaireFragment questionnaireFragment) {
        questionnaireFragment.o3();
        return (xp.c) v1.c(questionnaireFragment, (u1.c) null).a(xp.c.class);
    }

    private final void g4(String sectionId, oq.a buttonState) {
        m mVar = this.sections.get(sectionId);
        if (mVar != null) {
            mVar.b(buttonState);
        }
    }

    private final void h3(String privacyPolicyString) {
        int iRgb = Color.rgb(0, 121, 188);
        j jVar = this.binding;
        if (jVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jVar = null;
        }
        TextView textView = jVar.privacyInformationMessage;
        textView.setText(gq.k.e(privacyPolicyString));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        Intrinsics.checkNotNull(textView);
        ViewExtKt.o(textView, iRgb, false, 2, null);
    }

    private final void h4(String sectionId) {
        m mVar = this.sections.get(sectionId);
        if (mVar instanceof SingleStepperSectionView) {
            ((SingleStepperSectionView) mVar).s();
            return;
        }
        if (mVar instanceof ParentSingleStepperSectionView) {
            ((ParentSingleStepperSectionView) mVar).r();
            return;
        }
        if (Intrinsics.areEqual(sectionId, "seatingOptions")) {
            m mVar2 = this.sections.get("partyMix");
            ParentSingleStepperSectionView parentSingleStepperSectionView = mVar2 instanceof ParentSingleStepperSectionView ? (ParentSingleStepperSectionView) mVar2 : null;
            if (parentSingleStepperSectionView != null) {
                parentSingleStepperSectionView.r();
            }
        }
    }

    private final View i3(String sectionId) {
        m mVar = this.sections.get(sectionId);
        if (mVar != null) {
            return mVar.getBottomDivider();
        }
        return null;
    }

    private final void i4(String sectionId, String subtitle) {
        m mVar;
        if (Intrinsics.areEqual(sectionId, "contact")) {
            ContactSection contactSection = this.contactSection;
            if (contactSection != null) {
                contactSection.a(subtitle);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(sectionId, "notification") || (mVar = this.sections.get(sectionId)) == null) {
            return;
        }
        mVar.a(subtitle);
    }

    private final xp.c j3() {
        return (xp.c) this.contactViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.dinecheckin.partymix.b j4(QuestionnaireFragment questionnaireFragment) {
        questionnaireFragment.p3();
        return (com.disney.wdpro.dinecheckin.partymix.b) v1.c(questionnaireFragment, (u1.c) null).a(com.disney.wdpro.dinecheckin.partymix.b.class);
    }

    private final CheckInCollapsibleSectionHeader k3(String sectionId) {
        m mVar = this.sections.get(sectionId);
        if (mVar != null) {
            return mVar.getCollapsibleHeader();
        }
        return null;
    }

    private final CheckInCollapsibleSectionHeader.SummaryModel l3(String sectionId) {
        return t3().G(sectionId);
    }

    private final vq.c m3() {
        return (vq.c) this.notificationViewModel.getValue();
    }

    private final View q3(String sectionId) {
        m mVar = this.sections.get(sectionId);
        if (mVar != null) {
            return mVar.getRootLayout();
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final View r3(CheckInNameFloatLabelTextField.b nameType) throws NoWhenBranchMatchedException {
        int i = b.$EnumSwitchMapping$1[nameType.ordinal()];
        if (i == 1) {
            ContactSection contactSection = this.contactSection;
            if (contactSection != null) {
                return contactSection.getFirstNameActiveLine();
            }
            return null;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        ContactSection contactSection2 = this.contactSection;
        if (contactSection2 != null) {
            return contactSection2.getLastNameActiveLine();
        }
        return null;
    }

    private final View s3(String sectionId) {
        Set<String> setKeySet = this.sections.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        int iIndexOf = CollectionsKt.indexOf(setKeySet, sectionId) - 1;
        if (iIndexOf < 0 || iIndexOf >= this.sections.size()) {
            return null;
        }
        Collection<m> collectionValues = this.sections.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return ((m) CollectionsKt.toList(collectionValues).get(iIndexOf)).getBottomDivider();
    }

    private final com.disney.wdpro.dinecheckin.partymix.b t3() {
        return (com.disney.wdpro.dinecheckin.partymix.b) this.viewModel.getValue();
    }

    private final List<View> u3(String sectionId) {
        j jVar = null;
        if (!Intrinsics.areEqual(sectionId, "notification")) {
            m mVar = this.sections.get(sectionId);
            if (mVar != null) {
                return mVar.getViews();
            }
            return null;
        }
        j jVar2 = this.binding;
        if (jVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            jVar = jVar2;
        }
        return CollectionsKt.listOf(jVar.notificationLayout);
    }

    private final void v3(String sectionId) {
        m mVar = this.sections.get(sectionId);
        ParentSingleStepperSectionView parentSingleStepperSectionView = mVar instanceof ParentSingleStepperSectionView ? (ParentSingleStepperSectionView) mVar : null;
        if (parentSingleStepperSectionView != null) {
            parentSingleStepperSectionView.f();
        }
    }

    private final void w3(String sectionId) {
        m mVar = this.sections.get(sectionId);
        MultipleSelectionWithFooterSectionView multipleSelectionWithFooterSectionView = mVar instanceof MultipleSelectionWithFooterSectionView ? (MultipleSelectionWithFooterSectionView) mVar : null;
        if (multipleSelectionWithFooterSectionView != null) {
            multipleSelectionWithFooterSectionView.k();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void x3(xp.b.d state) throws NoWhenBranchMatchedException {
        View viewR3 = r3(state.getNameType());
        if (viewR3 != null) {
            gq.m.r(viewR3);
        }
    }

    private final void y3(View view) {
        view.setId(View.generateViewId());
        j jVar = this.binding;
        if (jVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jVar = null;
        }
        jVar.questionnaireScrollContentLayout.addView(view, -1, -2);
    }

    private final void z3(String sectionId) {
        List<View> listU3 = u3(sectionId);
        if (listU3 != null) {
            Iterator<T> it = listU3.iterator();
            while (it.hasNext()) {
                gq.m.r((View) it.next());
            }
        }
        View viewI3 = i3(sectionId);
        if (viewI3 != null) {
            a3(viewI3);
        }
        View viewS3 = s3(sectionId);
        if (viewS3 != null) {
            a3(viewS3);
        }
    }

    @Override // qp.c
    public sp.b G2() {
        return sp.b.c.INSTANCE;
    }

    public final i<vq.c> n3() {
        Intrinsics.throwUninitializedPropertyAccessException("notificationViewModelFactory");
        return null;
    }

    public final i<xp.c> o3() {
        Intrinsics.throwUninitializedPropertyAccessException("questionnaireContactViewModelFactory");
        return null;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        U3();
        Z3(savedInstanceState);
    }

    @Override // com.disney.wdpro.commons.f
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        t3().M(savedInstanceState);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        j jVarC = j.c(inflater);
        Intrinsics.checkNotNullExpressionValue(jVarC, "inflate(...)");
        this.binding = jVarC;
        if (jVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jVarC = null;
        }
        ConstraintLayout root = jVarC.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.disney.wdpro.commons.f
    public void onResume() {
        super.onResume();
        e3();
    }

    @Override // com.disney.wdpro.commons.f
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        t3().H(outState);
    }

    @Override // qp.c
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        W3();
    }

    public final i<com.disney.wdpro.dinecheckin.partymix.b> p3() {
        Intrinsics.throwUninitializedPropertyAccessException("questionnaireViewModelFactory");
        return null;
    }
}

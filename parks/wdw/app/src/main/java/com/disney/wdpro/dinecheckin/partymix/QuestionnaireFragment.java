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
import androidx.lifecycle.v1;
import com.disney.wdpro.commons.monitor.KotlinExtKt;
import com.disney.wdpro.commons.monitor.LayoutTransitionExtKt;
import com.disney.wdpro.commons.monitor.StringExtKt;
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.commons.monitor.ViewModelExtKt;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.analytics.QuestionnaireSectionAction;
import com.disney.wdpro.dinecheckin.checkin.BaseCheckInFragment;
import com.disney.wdpro.dinecheckin.checkin.CheckInActivity;
import com.disney.wdpro.dinecheckin.checkin.model.CheckInFlowState;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInNameFloatLabelTextField;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInPhoneNumberFloatLabelTextField;
import com.disney.wdpro.dinecheckin.contact.ContactModelWrapper;
import com.disney.wdpro.dinecheckin.contact.ContactState;
import com.disney.wdpro.dinecheckin.contact.QuestionnaireContactViewModel;
import com.disney.wdpro.dinecheckin.databinding.DineCheckInQuestionnaireFragmentBinding;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.model.QuestionnaireType;
import com.disney.wdpro.dinecheckin.model.SelectableOptionWrapper;
import com.disney.wdpro.dinecheckin.model.SingleSelectionWrapper;
import com.disney.wdpro.dinecheckin.model.StepperOptionsWrapper;
import com.disney.wdpro.dinecheckin.partymix.model.QuestionnaireButtonState;
import com.disney.wdpro.dinecheckin.partymix.sections.ContactSection;
import com.disney.wdpro.dinecheckin.partymix.sections.DropDownMenuSectionView;
import com.disney.wdpro.dinecheckin.partymix.sections.MultipleSelectionSectionView;
import com.disney.wdpro.dinecheckin.partymix.sections.MultipleSelectionWithFooterSectionView;
import com.disney.wdpro.dinecheckin.partymix.sections.ParentSingleStepperSectionData;
import com.disney.wdpro.dinecheckin.partymix.sections.ParentSingleStepperSectionView;
import com.disney.wdpro.dinecheckin.partymix.sections.PersistentBottomSheet;
import com.disney.wdpro.dinecheckin.partymix.sections.SectionView;
import com.disney.wdpro.dinecheckin.partymix.sections.SingleStepperSectionView;
import com.disney.wdpro.dinecheckin.partymix.sections.StandaloneMessageSectionData;
import com.disney.wdpro.dinecheckin.partymix.sections.StandaloneMessageSectionView;
import com.disney.wdpro.dinecheckin.review.NotificationModelWrapper;
import com.disney.wdpro.dinecheckin.review.NotificationState;
import com.disney.wdpro.dinecheckin.review.NotificationViewModel;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.DropDownMenuSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.MultipleSelectionSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.MultipleSelectionWithFooterSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.ParentSingleStepperSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.Section;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.SingleStepperSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.StandaloneMessageSection;
import com.disney.wdpro.dinecheckin.views.SectionInlineMessage;
import com.disney.wdpro.dinecheckin.views.SectionInlineMessageKt;
import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.fnb.commons.k;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000\u008c\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 ²\u00012\u00020\u00012\u00020\u0002:\u0002²\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u0019\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0013\u0010\u001c\u001a\u00020\u0005*\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u0004J#\u0010\"\u001a\u00020\u0005*\u00020\u001f2\u0006\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b$\u0010\u0019J\u0017\u0010%\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b%\u0010\u0013J!\u0010)\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010&2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u001bH\u0002¢\u0006\u0004\b,\u0010\u001dJ\u0017\u0010-\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u001bH\u0002¢\u0006\u0004\b-\u0010\u001dJ\u001f\u0010/\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010.2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b/\u00100J\u0019\u00101\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b1\u00102J\u0019\u00103\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b3\u00102J\u0019\u00104\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b4\u00102J)\u00109\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u00102\u0006\u00106\u001a\u00020\u00102\b\b\u0002\u00108\u001a\u000207H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u00052\u0006\u0010;\u001a\u00020\u0010H\u0002¢\u0006\u0004\b<\u0010\u0013J\u0017\u0010=\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u0010H\u0002¢\u0006\u0004\b=\u0010\u0013J\u0019\u0010?\u001a\u0004\u0018\u00010>2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b?\u0010@J\u0019\u0010B\u001a\u0004\u0018\u00010A2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\bB\u0010CJ\u001f\u0010E\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010D\u001a\u00020\u0010H\u0002¢\u0006\u0004\bE\u0010FJ\u001f\u0010H\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010G\u001a\u00020&H\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\bJ\u0010\u0013J\u0017\u0010K\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\bK\u0010\u0013J\u0019\u0010M\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010LH\u0002¢\u0006\u0004\bM\u0010NJ\u0017\u0010P\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020OH\u0002¢\u0006\u0004\bP\u0010QJ\u0017\u0010R\u001a\u00020\u00052\u0006\u0010D\u001a\u00020\u0010H\u0002¢\u0006\u0004\bR\u0010\u0013J\u000f\u0010S\u001a\u00020\u0005H\u0002¢\u0006\u0004\bS\u0010\u0004J\u0017\u0010U\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020TH\u0002¢\u0006\u0004\bU\u0010VJ\u0017\u0010X\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020WH\u0002¢\u0006\u0004\bX\u0010YJ\u0019\u0010\\\u001a\u0004\u0018\u00010\u001b2\u0006\u0010[\u001a\u00020ZH\u0002¢\u0006\u0004\b\\\u0010]J\u0019\u0010_\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010^H\u0002¢\u0006\u0004\b_\u0010`J\u0017\u0010b\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020aH\u0002¢\u0006\u0004\bb\u0010cJ\u0017\u0010e\u001a\u00020\u00052\u0006\u0010d\u001a\u00020\u0010H\u0002¢\u0006\u0004\be\u0010\u0013J\u0017\u0010f\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020aH\u0002¢\u0006\u0004\bf\u0010cJ\u000f\u0010g\u001a\u00020\u0005H\u0002¢\u0006\u0004\bg\u0010\u0004J\u000f\u0010h\u001a\u00020\u0005H\u0002¢\u0006\u0004\bh\u0010\u0004J\u000f\u0010i\u001a\u00020\u0005H\u0002¢\u0006\u0004\bi\u0010\u0004J\u0017\u0010l\u001a\u0002072\u0006\u0010k\u001a\u00020jH\u0002¢\u0006\u0004\bl\u0010mJ\u0017\u0010o\u001a\u00020\u00052\u0006\u0010n\u001a\u00020aH\u0002¢\u0006\u0004\bo\u0010cJ\u0019\u0010p\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\bp\u0010qJ'\u0010v\u001a\u00020\u00052\u0006\u0010s\u001a\u00020r2\u0006\u0010t\u001a\u00020\u00102\u0006\u0010u\u001a\u00020\u0010H\u0002¢\u0006\u0004\bv\u0010wJ\u000f\u0010y\u001a\u00020xH\u0016¢\u0006\u0004\by\u0010zJ\u0019\u0010|\u001a\u00020\u00052\b\u0010{\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b|\u0010\nJ/\u0010\u0081\u0001\u001a\u00020\u001b2\u0006\u0010~\u001a\u00020}2\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007f2\b\u0010{\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001b\u0010\u0083\u0001\u001a\u00020\u00052\b\u0010{\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0005\b\u0083\u0001\u0010\nJ\u0011\u0010\u0084\u0001\u001a\u00020\u0005H\u0016¢\u0006\u0005\b\u0084\u0001\u0010\u0004J%\u0010\u0086\u0001\u001a\u00020\u00052\u0007\u0010\u0085\u0001\u001a\u00020\u001b2\b\u0010{\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u001a\u0010\u0089\u0001\u001a\u00020\u00052\u0007\u0010\u0088\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u0089\u0001\u0010\nR\u001a\u0010\u008b\u0001\u001a\u00030\u008a\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R1\u0010\u008f\u0001\u001a\n\u0012\u0005\u0012\u00030\u008e\u00010\u008d\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R1\u0010\u0096\u0001\u001a\n\u0012\u0005\u0012\u00030\u0095\u00010\u008d\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0096\u0001\u0010\u0090\u0001\u001a\u0006\b\u0097\u0001\u0010\u0092\u0001\"\u0006\b\u0098\u0001\u0010\u0094\u0001R1\u0010\u009a\u0001\u001a\n\u0012\u0005\u0012\u00030\u0099\u00010\u008d\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u0090\u0001\u001a\u0006\b\u009b\u0001\u0010\u0092\u0001\"\u0006\b\u009c\u0001\u0010\u0094\u0001R\u001c\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R7\u0010£\u0001\u001a\"\u0012\u0004\u0012\u00020\u0010\u0012\u0005\u0012\u00030¡\u00010 \u0001j\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0005\u0012\u00030¡\u0001`¢\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R!\u0010©\u0001\u001a\u00030\u008e\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0006\b§\u0001\u0010¨\u0001R!\u0010\u00ad\u0001\u001a\u00030\u0095\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bª\u0001\u0010¦\u0001\u001a\u0006\b«\u0001\u0010¬\u0001R!\u0010±\u0001\u001a\u00030\u0099\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b®\u0001\u0010¦\u0001\u001a\u0006\b¯\u0001\u0010°\u0001¨\u0006³\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireFragment;", "Lcom/disney/wdpro/dinecheckin/checkin/BaseCheckInFragment;", "Landroidx/lifecycle/d0;", "<init>", "()V", "", "setupObservers", "Landroid/os/Bundle;", "bundle", "startViewModels", "(Landroid/os/Bundle;)V", "setupSectionLayoutTransitions", "Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState;", "state", "onStateChanged", "(Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState;)V", "", "sectionId", "updateStepperValues", "(Ljava/lang/String;)V", "showGratuityWarning", "hideGratuityWarning", "Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireModelWrapper;", "modelWrapper", "onStateInitialized", "(Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireModelWrapper;)V", "setupDynamicSections", "Landroid/view/View;", "initializeSection", "(Landroid/view/View;)V", "setupSectionConnections", "Landroidx/constraintlayout/widget/c;", CheckInServiceConstantsKt.PROPERTY_SECTION, "sectionAbove", "connectSection", "(Landroidx/constraintlayout/widget/c;Landroid/view/View;Landroid/view/View;)V", "performInitialTransition", "initializeTo", "Lcom/disney/wdpro/dinecheckin/partymix/model/QuestionnaireButtonState;", "Landroid/widget/Button;", "button", "updateNextButton", "(Lcom/disney/wdpro/dinecheckin/partymix/model/QuestionnaireButtonState;Landroid/widget/Button;)V", "divider", "animateDividerToLarge", "animateDividerToSmall", "", "getViewsFor", "(Ljava/lang/String;)Ljava/util/List;", "getBottomDividerFor", "(Ljava/lang/String;)Landroid/view/View;", "getTopDividerFor", "getRootLayoutFor", "fromId", "toId", "", "revertHeaderToInactive", "transition", "(Ljava/lang/String;Ljava/lang/String;Z)V", "targetSectionId", "scrollToSectionIfNecessary", "transitionToNotification", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader;", "getHeaderFor", "(Ljava/lang/String;)Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader;", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "getHeaderModelFor", "(Ljava/lang/String;)Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "subtitle", "updateSubtitleFor", "(Ljava/lang/String;Ljava/lang/String;)V", "buttonState", "updateButtonFor", "(Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/partymix/model/QuestionnaireButtonState;)V", "showMultiSelectionFooter", "hideMultiSelectionFooter", "Lcom/disney/wdpro/dinecheckin/contact/ContactState;", "onContactStateChanged", "(Lcom/disney/wdpro/dinecheckin/contact/ContactState;)V", "Lcom/disney/wdpro/dinecheckin/contact/ContactModelWrapper;", "onContactStateInitialized", "(Lcom/disney/wdpro/dinecheckin/contact/ContactModelWrapper;)V", "onContactNextButtonClicked", "onContactEditButtonClicked", "Lcom/disney/wdpro/dinecheckin/contact/ContactState$OnNameTextFieldFocused;", "highlightTextField", "(Lcom/disney/wdpro/dinecheckin/contact/ContactState$OnNameTextFieldFocused;)V", "Lcom/disney/wdpro/dinecheckin/contact/ContactState$OnNameTextFieldLostFocus;", "unHighlightTextField", "(Lcom/disney/wdpro/dinecheckin/contact/ContactState$OnNameTextFieldLostFocus;)V", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$NameType;", "nameType", "getTextFieldActiveLineFor", "(Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$NameType;)Landroid/view/View;", "Lcom/disney/wdpro/dinecheckin/review/NotificationState;", "onNotificationStateChanged", "(Lcom/disney/wdpro/dinecheckin/review/NotificationState;)V", "Lcom/disney/wdpro/dinecheckin/review/NotificationModelWrapper;", "onShowNoNotificationSelectionText", "(Lcom/disney/wdpro/dinecheckin/review/NotificationModelWrapper;)V", "privacyPolicyString", "displayPrivacyPolicyDisclaimer", "onNotificationStateInitialized", "onShowPhoneNumberError", "checkNotificationSettingsAndUpdateSection", "onDismissPhoneNumberError", "Landroid/content/Context;", "context", "isNotificationEnabled", "(Landroid/content/Context;)Z", "notificationsModelWrapper", "submitCheckIn", "onNotificationButtonStateChanged", "(Lcom/disney/wdpro/dinecheckin/partymix/model/QuestionnaireButtonState;)V", "Landroid/widget/TextView;", ResortConfigurationModel.MB_ICON, "iconNumber", AccessManager.DEFAULT_STATE, "setIconWithNumber", "(Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInFlowState;", "checkInFlowState", "()Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInFlowState;", "savedInstanceState", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "onResume", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInQuestionnaireFragmentBinding;", "binding", "Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInQuestionnaireFragmentBinding;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireViewModel;", "questionnaireViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getQuestionnaireViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setQuestionnaireViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "Lcom/disney/wdpro/dinecheckin/contact/QuestionnaireContactViewModel;", "questionnaireContactViewModelFactory", "getQuestionnaireContactViewModelFactory", "setQuestionnaireContactViewModelFactory", "Lcom/disney/wdpro/dinecheckin/review/NotificationViewModel;", "notificationViewModelFactory", "getNotificationViewModelFactory", "setNotificationViewModelFactory", "Lcom/disney/wdpro/dinecheckin/partymix/sections/ContactSection;", "contactSection", "Lcom/disney/wdpro/dinecheckin/partymix/sections/ContactSection;", "Ljava/util/LinkedHashMap;", "Lcom/disney/wdpro/dinecheckin/partymix/sections/SectionView;", "Lkotlin/collections/LinkedHashMap;", "sections", "Ljava/util/LinkedHashMap;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireViewModel;", "viewModel", "contactViewModel$delegate", "getContactViewModel", "()Lcom/disney/wdpro/dinecheckin/contact/QuestionnaireContactViewModel;", "contactViewModel", "notificationViewModel$delegate", "getNotificationViewModel", "()Lcom/disney/wdpro/dinecheckin/review/NotificationViewModel;", "notificationViewModel", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuestionnaireFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuestionnaireFragment.kt\ncom/disney/wdpro/dinecheckin/partymix/QuestionnaireFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,752:1\n41#2,2:753\n29#2:755\n43#2:756\n41#2,2:757\n29#2:759\n43#2:760\n41#2,2:761\n29#2:763\n43#2:764\n41#2,2:765\n29#2:767\n43#2:768\n41#2,2:769\n29#2:771\n43#2:772\n13#2,3:791\n16#2:795\n13#2,3:796\n16#2:800\n13#2,3:801\n16#2:805\n1#3:773\n327#4,4:774\n1878#5,3:778\n1869#5,2:781\n1869#5,2:783\n1869#5,2:785\n1869#5,2:787\n1869#5,2:789\n1869#5,2:806\n1869#5,2:808\n13#6:794\n13#6:799\n13#6:804\n*S KotlinDebug\n*F\n+ 1 QuestionnaireFragment.kt\ncom/disney/wdpro/dinecheckin/partymix/QuestionnaireFragment\n*L\n150#1:753,2\n150#1:755\n150#1:756\n151#1:757,2\n151#1:759\n151#1:760\n152#1:761,2\n152#1:763\n152#1:764\n157#1:765,2\n157#1:767\n157#1:768\n158#1:769,2\n158#1:771\n158#1:772\n112#1:791,3\n112#1:795\n116#1:796,3\n116#1:800\n120#1:801,3\n120#1:805\n253#1:774,4\n269#1:778,3\n364#1:781,2\n403#1:783,2\n493#1:785,2\n501#1:787,2\n543#1:789,2\n393#1:806,2\n549#1:808,2\n112#1:794\n116#1:799\n120#1:804\n*E\n"})
public final class QuestionnaireFragment extends BaseCheckInFragment implements d0 {
    public static final long DIVIDER_ANIMATION_DELAY = 100;
    public static final int DIVIDER_COLLAPSED_HEIGHT = 1;
    public static final int DIVIDER_EXPANDED_HEIGHT = 10;
    public static final long INITIAL_ENTRY_ANIMATION_DELAY = 350;
    public static final long INITIAL_ENTRY_ANIMATION_DURATION = 350;
    public static final long SECTION_TRANSITION_ANIMATION_DURATION = 400;
    public static final long SLIDE_UP_ENTRY_ANIM_DURATION = 500;
    private DineCheckInQuestionnaireFragmentBinding binding;

    @Nullable
    private ContactSection contactSection;

    @Inject
    public k<NotificationViewModel> notificationViewModelFactory;

    @Inject
    public k<QuestionnaireContactViewModel> questionnaireContactViewModelFactory;

    @Inject
    public k<QuestionnaireViewModel> questionnaireViewModelFactory;
    public static final int $stable = 8;

    @NotNull
    private final LinkedHashMap<String, SectionView> sections = new LinkedHashMap<>();

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dinecheckin.partymix.f
        public final Object invoke() {
            return QuestionnaireFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: contactViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy contactViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dinecheckin.partymix.g
        public final Object invoke() {
            return QuestionnaireFragment.contactViewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: notificationViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy notificationViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dinecheckin.partymix.h
        public final Object invoke() {
            return QuestionnaireFragment.notificationViewModel_delegate$lambda$0(this.a);
        }
    });

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[QuestionnaireType.values().length];
            try {
                iArr[QuestionnaireType.CHECK_IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QuestionnaireType.WALK_UP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CheckInNameFloatLabelTextField.NameType.values().length];
            try {
                iArr2[CheckInNameFloatLabelTextField.NameType.FIRST.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[CheckInNameFloatLabelTextField.NameType.LAST.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private final void animateDividerToLarge(final View divider) {
        divider.animate().setStartDelay(100L).withStartAction(new Runnable() { // from class: com.disney.wdpro.dinecheckin.partymix.b
            @Override // java.lang.Runnable
            public final void run() {
                QuestionnaireFragment.animateDividerToLarge$lambda$0(divider);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateDividerToLarge$lambda$0(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = ViewExtKt.dpToPx(10);
        view.setLayoutParams(layoutParams);
    }

    private final void animateDividerToSmall(final View divider) {
        divider.animate().setStartDelay(100L).withStartAction(new Runnable() { // from class: com.disney.wdpro.dinecheckin.partymix.c
            @Override // java.lang.Runnable
            public final void run() {
                QuestionnaireFragment.animateDividerToSmall$lambda$0(divider);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateDividerToSmall$lambda$0(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = ViewExtKt.dpToPx(1);
        view.setLayoutParams(layoutParams);
    }

    private final void checkNotificationSettingsAndUpdateSection() {
        Context context = getContext();
        if (context != null) {
            DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding = null;
            if (isNotificationEnabled(context)) {
                DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding2 = this.binding;
                if (dineCheckInQuestionnaireFragmentBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    dineCheckInQuestionnaireFragmentBinding2 = null;
                }
                TextView textView = dineCheckInQuestionnaireFragmentBinding2.notificationSubHeader;
                Intrinsics.checkNotNullExpressionValue(textView, "notificationSubHeader");
                ViewExtKt.setAsVisible(textView);
                DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding3 = this.binding;
                if (dineCheckInQuestionnaireFragmentBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    dineCheckInQuestionnaireFragmentBinding = dineCheckInQuestionnaireFragmentBinding3;
                }
                TextView textView2 = dineCheckInQuestionnaireFragmentBinding.notificationSubHeaderIcon;
                Intrinsics.checkNotNullExpressionValue(textView2, "notificationSubHeaderIcon");
                ViewExtKt.setAsVisible(textView2);
                return;
            }
            DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding4 = this.binding;
            if (dineCheckInQuestionnaireFragmentBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dineCheckInQuestionnaireFragmentBinding4 = null;
            }
            TextView textView3 = dineCheckInQuestionnaireFragmentBinding4.notificationSubHeader;
            Intrinsics.checkNotNullExpressionValue(textView3, "notificationSubHeader");
            ViewExtKt.setAsGone(textView3);
            DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding5 = this.binding;
            if (dineCheckInQuestionnaireFragmentBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                dineCheckInQuestionnaireFragmentBinding = dineCheckInQuestionnaireFragmentBinding5;
            }
            TextView textView4 = dineCheckInQuestionnaireFragmentBinding.notificationSubHeaderIcon;
            Intrinsics.checkNotNullExpressionValue(textView4, "notificationSubHeaderIcon");
            ViewExtKt.setAsGone(textView4);
        }
    }

    private final void connectSection(androidx.constraintlayout.widget.c cVar, View view, View view2) {
        cVar.s(view.getId(), 3, view2.getId(), 4);
        cVar.s(view.getId(), 6, 0, 6);
        cVar.s(view.getId(), 7, 0, 7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final QuestionnaireContactViewModel contactViewModel_delegate$lambda$0(QuestionnaireFragment questionnaireFragment) {
        return (QuestionnaireContactViewModel) v1.d(questionnaireFragment, questionnaireFragment.getQuestionnaireContactViewModelFactory()).a(QuestionnaireContactViewModel.class);
    }

    private final void displayPrivacyPolicyDisclaimer(String privacyPolicyString) {
        int iRgb = Color.rgb(0, 121, 188);
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding = this.binding;
        if (dineCheckInQuestionnaireFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInQuestionnaireFragmentBinding = null;
        }
        TextView textView = dineCheckInQuestionnaireFragmentBinding.privacyInformationMessage;
        textView.setText(StringExtKt.toHtml(privacyPolicyString));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        Intrinsics.checkNotNull(textView);
        com.disney.wdpro.fnb.commons.views.ViewExtKt.w(textView, iRgb, false, 2, (Object) null);
    }

    private final View getBottomDividerFor(String sectionId) {
        SectionView sectionView = this.sections.get(sectionId);
        if (sectionView != null) {
            return sectionView.getBottomDivider();
        }
        return null;
    }

    private final QuestionnaireContactViewModel getContactViewModel() {
        return (QuestionnaireContactViewModel) this.contactViewModel.getValue();
    }

    private final CheckInCollapsibleSectionHeader getHeaderFor(String sectionId) {
        SectionView sectionView = this.sections.get(sectionId);
        if (sectionView != null) {
            return sectionView.getCollapsibleHeader();
        }
        return null;
    }

    private final CheckInCollapsibleSectionHeader.SummaryModel getHeaderModelFor(String sectionId) {
        return getViewModel().getSummaryModelFor(sectionId);
    }

    private final NotificationViewModel getNotificationViewModel() {
        return (NotificationViewModel) this.notificationViewModel.getValue();
    }

    private final View getRootLayoutFor(String sectionId) {
        SectionView sectionView = this.sections.get(sectionId);
        if (sectionView != null) {
            return sectionView.getRootLayout();
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final View getTextFieldActiveLineFor(CheckInNameFloatLabelTextField.NameType nameType) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$1[nameType.ordinal()];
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

    private final View getTopDividerFor(String sectionId) {
        Set<String> setKeySet = this.sections.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        int iIndexOf = CollectionsKt.indexOf(setKeySet, sectionId) - 1;
        if (iIndexOf < 0 || iIndexOf >= this.sections.size()) {
            return null;
        }
        Collection<SectionView> collectionValues = this.sections.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return ((SectionView) CollectionsKt.toList(collectionValues).get(iIndexOf)).getBottomDivider();
    }

    private final QuestionnaireViewModel getViewModel() {
        return (QuestionnaireViewModel) this.viewModel.getValue();
    }

    private final List<View> getViewsFor(String sectionId) {
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding = null;
        if (!Intrinsics.areEqual(sectionId, CheckInSession.NOTIFICATION_SECTION_ID)) {
            SectionView sectionView = this.sections.get(sectionId);
            if (sectionView != null) {
                return sectionView.getViews();
            }
            return null;
        }
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding2 = this.binding;
        if (dineCheckInQuestionnaireFragmentBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dineCheckInQuestionnaireFragmentBinding = dineCheckInQuestionnaireFragmentBinding2;
        }
        return CollectionsKt.listOf(dineCheckInQuestionnaireFragmentBinding.notificationLayout);
    }

    private final void hideGratuityWarning(String sectionId) {
        SectionView sectionView = this.sections.get(sectionId);
        ParentSingleStepperSectionView parentSingleStepperSectionView = sectionView instanceof ParentSingleStepperSectionView ? (ParentSingleStepperSectionView) sectionView : null;
        if (parentSingleStepperSectionView != null) {
            parentSingleStepperSectionView.hideWarning();
        }
    }

    private final void hideMultiSelectionFooter(String sectionId) {
        SectionView sectionView = this.sections.get(sectionId);
        MultipleSelectionWithFooterSectionView multipleSelectionWithFooterSectionView = sectionView instanceof MultipleSelectionWithFooterSectionView ? (MultipleSelectionWithFooterSectionView) sectionView : null;
        if (multipleSelectionWithFooterSectionView != null) {
            multipleSelectionWithFooterSectionView.hideFooter();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void highlightTextField(ContactState.OnNameTextFieldFocused state) throws NoWhenBranchMatchedException {
        View textFieldActiveLineFor = getTextFieldActiveLineFor(state.getNameType());
        if (textFieldActiveLineFor != null) {
            ViewExtKt.setAsVisible(textFieldActiveLineFor);
        }
    }

    private final void initializeSection(View view) {
        view.setId(View.generateViewId());
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding = this.binding;
        if (dineCheckInQuestionnaireFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInQuestionnaireFragmentBinding = null;
        }
        dineCheckInQuestionnaireFragmentBinding.questionnaireScrollContentLayout.addView(view, -1, -2);
    }

    private final void initializeTo(String sectionId) {
        List<View> viewsFor = getViewsFor(sectionId);
        if (viewsFor != null) {
            Iterator<T> it = viewsFor.iterator();
            while (it.hasNext()) {
                ViewExtKt.setAsVisible((View) it.next());
            }
        }
        View bottomDividerFor = getBottomDividerFor(sectionId);
        if (bottomDividerFor != null) {
            animateDividerToLarge(bottomDividerFor);
        }
        View topDividerFor = getTopDividerFor(sectionId);
        if (topDividerFor != null) {
            animateDividerToLarge(topDividerFor);
        }
    }

    private final boolean isNotificationEnabled(Context context) {
        return NotificationManagerCompat.from(context.getApplicationContext()).areNotificationsEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NotificationViewModel notificationViewModel_delegate$lambda$0(QuestionnaireFragment questionnaireFragment) {
        return (NotificationViewModel) v1.d(questionnaireFragment, questionnaireFragment.getNotificationViewModelFactory()).a(NotificationViewModel.class);
    }

    private final void onContactEditButtonClicked() {
        getViewModel().onEditClicked(CheckInSession.CONTACT_SECTION_ID);
    }

    private final void onContactNextButtonClicked(String subtitle) {
        getViewModel().updateSubtitleFor(CheckInSession.CONTACT_SECTION_ID, subtitle);
        QuestionnaireViewModel.transitionActiveSection$default(getViewModel(), null, QuestionnaireSectionAction.Review, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onContactStateChanged(ContactState state) throws NoWhenBranchMatchedException {
        if (state instanceof ContactState.Initialized) {
            onContactStateInitialized(((ContactState.Initialized) state).getModelWrapper());
            return;
        }
        if (state instanceof ContactState.NextButtonClicked) {
            onContactNextButtonClicked(((ContactState.NextButtonClicked) state).getSubtitle());
            return;
        }
        if (state instanceof ContactState.EditButtonClicked) {
            onContactEditButtonClicked();
            return;
        }
        if (state instanceof ContactState.UpdateSubtitle) {
            getViewModel().updateSubtitleFor(CheckInSession.CONTACT_SECTION_ID, ((ContactState.UpdateSubtitle) state).getSubtitle());
        } else if (state instanceof ContactState.OnNameTextFieldFocused) {
            highlightTextField((ContactState.OnNameTextFieldFocused) state);
        } else if (state instanceof ContactState.OnNameTextFieldLostFocus) {
            unHighlightTextField((ContactState.OnNameTextFieldLostFocus) state);
        }
    }

    private final void onContactStateInitialized(ContactModelWrapper modelWrapper) {
        ContactSection contactSection = this.contactSection;
        if (contactSection != null) {
            contactSection.initialize(modelWrapper, getViewModel(), getContactViewModel());
        }
    }

    private final void onDismissPhoneNumberError() {
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding = this.binding;
        if (dineCheckInQuestionnaireFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInQuestionnaireFragmentBinding = null;
        }
        TextView textView = dineCheckInQuestionnaireFragmentBinding.phoneNumberErrorMessage;
        Intrinsics.checkNotNullExpressionValue(textView, "phoneNumberErrorMessage");
        ViewExtKt.setAsGone(textView);
        TextView textView2 = dineCheckInQuestionnaireFragmentBinding.phoneNumberErrorIcon;
        Intrinsics.checkNotNullExpressionValue(textView2, "phoneNumberErrorIcon");
        ViewExtKt.setAsGone(textView2);
        View view = dineCheckInQuestionnaireFragmentBinding.phoneNumberErrorLine;
        Intrinsics.checkNotNullExpressionValue(view, "phoneNumberErrorLine");
        ViewExtKt.setAsGone(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onNotificationButtonStateChanged(QuestionnaireButtonState state) {
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding = null;
        if (state instanceof QuestionnaireButtonState.Enabled) {
            DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding2 = this.binding;
            if (dineCheckInQuestionnaireFragmentBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                dineCheckInQuestionnaireFragmentBinding = dineCheckInQuestionnaireFragmentBinding2;
            }
            dineCheckInQuestionnaireFragmentBinding.contactInformationButton.setEnabled(true);
            return;
        }
        if (state instanceof QuestionnaireButtonState.Disabled) {
            DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding3 = this.binding;
            if (dineCheckInQuestionnaireFragmentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                dineCheckInQuestionnaireFragmentBinding = dineCheckInQuestionnaireFragmentBinding3;
            }
            dineCheckInQuestionnaireFragmentBinding.contactInformationButton.setEnabled(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onNotificationStateChanged(NotificationState state) {
        if (state instanceof NotificationState.Initialized) {
            onNotificationStateInitialized(((NotificationState.Initialized) state).getModelWrapper());
            return;
        }
        if (state instanceof NotificationState.Submit) {
            submitCheckIn(((NotificationState.Submit) state).getNotificationsModel());
            return;
        }
        if (state instanceof NotificationState.ShowPhoneNumberError) {
            onShowPhoneNumberError();
        } else if (state instanceof NotificationState.DismissPhoneNumberError) {
            onDismissPhoneNumberError();
        } else if (state instanceof NotificationState.ShowNoNotificationSelectionText) {
            onShowNoNotificationSelectionText(((NotificationState.ShowNoNotificationSelectionText) state).getModelWrapper());
        }
    }

    private final void onNotificationStateInitialized(NotificationModelWrapper modelWrapper) {
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding = this.binding;
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding2 = null;
        if (dineCheckInQuestionnaireFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInQuestionnaireFragmentBinding = null;
        }
        dineCheckInQuestionnaireFragmentBinding.notificationHeader.setText(modelWrapper.getNotificationsModuleTitle());
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding3 = this.binding;
        if (dineCheckInQuestionnaireFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInQuestionnaireFragmentBinding3 = null;
        }
        dineCheckInQuestionnaireFragmentBinding3.notificationSubHeader.setText(modelWrapper.getNotificationsModuleNotificationsEnabledReminder());
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding4 = this.binding;
        if (dineCheckInQuestionnaireFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInQuestionnaireFragmentBinding4 = null;
        }
        TextView textView = dineCheckInQuestionnaireFragmentBinding4.usPhoneNumberPromptIcon;
        Intrinsics.checkNotNullExpressionValue(textView, "usPhoneNumberPromptIcon");
        String notificationsModuleSmsIcon = modelWrapper.getNotificationsModuleSmsIcon();
        String string = getString(R.string.dine_questionnaire_notifications_module_sms_icon);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setIconWithNumber(textView, notificationsModuleSmsIcon, string);
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding5 = this.binding;
        if (dineCheckInQuestionnaireFragmentBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInQuestionnaireFragmentBinding5 = null;
        }
        TextView textView2 = dineCheckInQuestionnaireFragmentBinding5.notificationSubHeaderIcon;
        Intrinsics.checkNotNullExpressionValue(textView2, "notificationSubHeaderIcon");
        String notificationsModuleNotificationsEnabledIcon = modelWrapper.getNotificationsModuleNotificationsEnabledIcon();
        String string2 = getString(R.string.dine_questionnaire_notifications_module_notifications_enabled_icon);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        setIconWithNumber(textView2, notificationsModuleNotificationsEnabledIcon, string2);
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding6 = this.binding;
        if (dineCheckInQuestionnaireFragmentBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInQuestionnaireFragmentBinding6 = null;
        }
        Button button = dineCheckInQuestionnaireFragmentBinding6.contactInformationButton;
        button.setText(modelWrapper.getSubmitButtonText());
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.partymix.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QuestionnaireFragment.onNotificationStateInitialized$lambda$0$0(this.a, view);
            }
        });
        checkNotificationSettingsAndUpdateSection();
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding7 = this.binding;
        if (dineCheckInQuestionnaireFragmentBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInQuestionnaireFragmentBinding7 = null;
        }
        dineCheckInQuestionnaireFragmentBinding7.usPhoneNumberPrompt.setText(modelWrapper.getNotificationsModuleSmsReminder());
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding8 = this.binding;
        if (dineCheckInQuestionnaireFragmentBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInQuestionnaireFragmentBinding8 = null;
        }
        dineCheckInQuestionnaireFragmentBinding8.textMessageContactDisclaimer.setText(modelWrapper.getNotificationsModuleSmsDisclaimer());
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding9 = this.binding;
        if (dineCheckInQuestionnaireFragmentBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInQuestionnaireFragmentBinding9 = null;
        }
        CheckInPhoneNumberFloatLabelTextField checkInPhoneNumberFloatLabelTextField = dineCheckInQuestionnaireFragmentBinding9.phoneNumberTextField;
        checkInPhoneNumberFloatLabelTextField.setListener(getNotificationViewModel());
        checkInPhoneNumberFloatLabelTextField.setText(modelWrapper.getProfilePhoneNumber());
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding10 = this.binding;
        if (dineCheckInQuestionnaireFragmentBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInQuestionnaireFragmentBinding10 = null;
        }
        dineCheckInQuestionnaireFragmentBinding10.phoneNumberErrorMessage.setText(modelWrapper.getPhoneNumberErrorMessage());
        displayPrivacyPolicyDisclaimer(modelWrapper.getNotificationsModulePrivacyRights());
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding11 = this.binding;
        if (dineCheckInQuestionnaireFragmentBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dineCheckInQuestionnaireFragmentBinding2 = dineCheckInQuestionnaireFragmentBinding11;
        }
        SectionInlineMessage sectionInlineMessage = dineCheckInQuestionnaireFragmentBinding2.inlineMessage;
        Intrinsics.checkNotNullExpressionValue(sectionInlineMessage, "inlineMessage");
        SectionInlineMessageKt.setUpViews(sectionInlineMessage, modelWrapper.getInlineMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onNotificationStateInitialized$lambda$0$0(QuestionnaireFragment questionnaireFragment, View view) {
        questionnaireFragment.getNotificationViewModel().onSubmitClicked();
    }

    private final void onShowNoNotificationSelectionText(NotificationModelWrapper modelWrapper) {
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding = this.binding;
        if (dineCheckInQuestionnaireFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInQuestionnaireFragmentBinding = null;
        }
        dineCheckInQuestionnaireFragmentBinding.notificationSubHeader.setText(modelWrapper.getNotificationsModuleNotificationsEnabledReminder());
    }

    private final void onShowPhoneNumberError() {
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding = this.binding;
        if (dineCheckInQuestionnaireFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInQuestionnaireFragmentBinding = null;
        }
        dineCheckInQuestionnaireFragmentBinding.phoneNumberTextField.showNotValid(true);
        TextView textView = dineCheckInQuestionnaireFragmentBinding.phoneNumberErrorMessage;
        Intrinsics.checkNotNullExpressionValue(textView, "phoneNumberErrorMessage");
        ViewExtKt.setAsVisible(textView);
        TextView textView2 = dineCheckInQuestionnaireFragmentBinding.phoneNumberErrorIcon;
        Intrinsics.checkNotNullExpressionValue(textView2, "phoneNumberErrorIcon");
        ViewExtKt.setAsVisible(textView2);
        View view = dineCheckInQuestionnaireFragmentBinding.phoneNumberErrorLine;
        Intrinsics.checkNotNullExpressionValue(view, "phoneNumberErrorLine");
        ViewExtKt.setAsVisible(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onStateChanged(QuestionnaireState state) throws NoWhenBranchMatchedException {
        if (state instanceof QuestionnaireState.Initialized) {
            onStateInitialized(((QuestionnaireState.Initialized) state).getModelWrapper());
            return;
        }
        if (state instanceof QuestionnaireState.Transition) {
            QuestionnaireState.Transition transition = (QuestionnaireState.Transition) state;
            if (Intrinsics.areEqual(transition.getToId(), CheckInSession.NOTIFICATION_SECTION_ID)) {
                transitionToNotification(transition.getFromId());
                return;
            } else {
                transition(transition.getFromId(), transition.getToId(), transition.getRevertHeaderToInactive());
                return;
            }
        }
        if (state instanceof QuestionnaireState.UpdateSubtitle) {
            QuestionnaireState.UpdateSubtitle updateSubtitle = (QuestionnaireState.UpdateSubtitle) state;
            updateSubtitleFor(updateSubtitle.getSectionId(), updateSubtitle.getSubtitle());
            return;
        }
        if (state instanceof QuestionnaireState.UpdateSectionButton) {
            QuestionnaireState.UpdateSectionButton updateSectionButton = (QuestionnaireState.UpdateSectionButton) state;
            updateButtonFor(updateSectionButton.getSectionId(), updateSectionButton.getButtonState());
            return;
        }
        if (state instanceof QuestionnaireState.ShowMultiSelectionFooter) {
            showMultiSelectionFooter(((QuestionnaireState.ShowMultiSelectionFooter) state).getSectionId());
            return;
        }
        if (state instanceof QuestionnaireState.HideMultiSelectionFooter) {
            hideMultiSelectionFooter(((QuestionnaireState.HideMultiSelectionFooter) state).getSectionId());
            return;
        }
        if (state instanceof QuestionnaireState.UpdateStepperValues) {
            updateStepperValues(((QuestionnaireState.UpdateStepperValues) state).getSectionId());
            return;
        }
        if (state instanceof QuestionnaireState.ShowParentSectionWarning) {
            showGratuityWarning(((QuestionnaireState.ShowParentSectionWarning) state).getSectionId());
        } else if (state instanceof QuestionnaireState.HideParentSectionWarning) {
            hideGratuityWarning(((QuestionnaireState.HideParentSectionWarning) state).getSectionId());
        } else if (state instanceof QuestionnaireState.LaunchBrowser) {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((QuestionnaireState.LaunchBrowser) state).getUrl())));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11, types: [android.view.View, com.disney.wdpro.dinecheckin.partymix.sections.ContactSection] */
    private final void onStateInitialized(QuestionnaireModelWrapper modelWrapper) throws NoWhenBranchMatchedException {
        Drawable drawable;
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding = this.binding;
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding2 = null;
        if (dineCheckInQuestionnaireFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInQuestionnaireFragmentBinding = null;
        }
        dineCheckInQuestionnaireFragmentBinding.facilityName.setText(modelWrapper.getFacilityName());
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding3 = this.binding;
        if (dineCheckInQuestionnaireFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInQuestionnaireFragmentBinding3 = null;
        }
        dineCheckInQuestionnaireFragmentBinding3.facilityLocation.setText(modelWrapper.getFacilityLocation());
        Context context = getContext();
        if (context != null && (drawable = context.getDrawable(modelWrapper.getQuestionnaireBackgroundGradientType().getGradientResource())) != null) {
            DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding4 = this.binding;
            if (dineCheckInQuestionnaireFragmentBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dineCheckInQuestionnaireFragmentBinding4 = null;
            }
            dineCheckInQuestionnaireFragmentBinding4.gradient.setBackground(drawable);
        }
        Context context2 = getContext();
        if (context2 != null && modelWrapper.getQuestionnaireType() == QuestionnaireType.WALK_UP) {
            ?? contactSection = new ContactSection(context2);
            initializeSection(contactSection);
            this.contactSection = contactSection;
        }
        setupDynamicSections(modelWrapper);
        setupSectionConnections();
        int i = WhenMappings.$EnumSwitchMapping$0[modelWrapper.getQuestionnaireType().ordinal()];
        if (i == 1) {
            DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding5 = this.binding;
            if (dineCheckInQuestionnaireFragmentBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dineCheckInQuestionnaireFragmentBinding5 = null;
            }
            LinearLayout linearLayout = dineCheckInQuestionnaireFragmentBinding5.checkInHeader;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "checkInHeader");
            ViewExtKt.setAsVisible(linearLayout);
            DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding6 = this.binding;
            if (dineCheckInQuestionnaireFragmentBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dineCheckInQuestionnaireFragmentBinding6 = null;
            }
            dineCheckInQuestionnaireFragmentBinding6.checkInTime.setText(modelWrapper.getTime());
            DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding7 = this.binding;
            if (dineCheckInQuestionnaireFragmentBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                dineCheckInQuestionnaireFragmentBinding2 = dineCheckInQuestionnaireFragmentBinding7;
            }
            dineCheckInQuestionnaireFragmentBinding2.checkInTimeSubtitle.setText(modelWrapper.getSubtitle());
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (modelWrapper.getWaitTimesInformationEnabled()) {
                DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding8 = this.binding;
                if (dineCheckInQuestionnaireFragmentBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    dineCheckInQuestionnaireFragmentBinding8 = null;
                }
                LinearLayout linearLayout2 = dineCheckInQuestionnaireFragmentBinding8.walkUpHeader;
                Intrinsics.checkNotNullExpressionValue(linearLayout2, "walkUpHeader");
                ViewExtKt.setAsVisible(linearLayout2);
                DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding9 = this.binding;
                if (dineCheckInQuestionnaireFragmentBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    dineCheckInQuestionnaireFragmentBinding9 = null;
                }
                dineCheckInQuestionnaireFragmentBinding9.walkUpTime.setText(modelWrapper.getTime());
                DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding10 = this.binding;
                if (dineCheckInQuestionnaireFragmentBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    dineCheckInQuestionnaireFragmentBinding2 = dineCheckInQuestionnaireFragmentBinding10;
                }
                dineCheckInQuestionnaireFragmentBinding2.walkUpTimeSubtitle.setText(modelWrapper.getSubtitle());
            } else {
                DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding11 = this.binding;
                if (dineCheckInQuestionnaireFragmentBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    dineCheckInQuestionnaireFragmentBinding11 = null;
                }
                LinearLayout linearLayout3 = dineCheckInQuestionnaireFragmentBinding11.walkUpHeader;
                Intrinsics.checkNotNullExpressionValue(linearLayout3, "walkUpHeader");
                ViewExtKt.setAsGone(linearLayout3);
                DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding12 = this.binding;
                if (dineCheckInQuestionnaireFragmentBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    dineCheckInQuestionnaireFragmentBinding12 = null;
                }
                TextView textView = dineCheckInQuestionnaireFragmentBinding12.clockIcon;
                Intrinsics.checkNotNullExpressionValue(textView, "clockIcon");
                ViewExtKt.setAsGone(textView);
                DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding13 = this.binding;
                if (dineCheckInQuestionnaireFragmentBinding13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    dineCheckInQuestionnaireFragmentBinding13 = null;
                }
                dineCheckInQuestionnaireFragmentBinding13.clockContainer.setBackground(null);
                DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding14 = this.binding;
                if (dineCheckInQuestionnaireFragmentBinding14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    dineCheckInQuestionnaireFragmentBinding2 = dineCheckInQuestionnaireFragmentBinding14;
                }
                View view = dineCheckInQuestionnaireFragmentBinding2.gradient;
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
        if (modelWrapper.getActiveSectionId() == null) {
            performInitialTransition(modelWrapper);
        } else {
            initializeTo(modelWrapper.getActiveSectionId());
        }
    }

    private final void performInitialTransition(final QuestionnaireModelWrapper modelWrapper) {
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding = this.binding;
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding2 = null;
        if (dineCheckInQuestionnaireFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInQuestionnaireFragmentBinding = null;
        }
        LayoutTransition layoutTransition = dineCheckInQuestionnaireFragmentBinding.checkInRootLayout.getLayoutTransition();
        layoutTransition.setDuration(350L);
        layoutTransition.setInterpolator(2, new DecelerateInterpolator());
        layoutTransition.setInterpolator(0, new DecelerateInterpolator());
        Intrinsics.checkNotNull(layoutTransition);
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding3 = this.binding;
        if (dineCheckInQuestionnaireFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dineCheckInQuestionnaireFragmentBinding2 = dineCheckInQuestionnaireFragmentBinding3;
        }
        ConstraintLayout constraintLayout = dineCheckInQuestionnaireFragmentBinding2.checkInRootLayout;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "checkInRootLayout");
        LayoutTransitionExtKt.addResettingTransitionListener$default(layoutTransition, constraintLayout, null, null, 6, null);
        new Handler().postDelayed(new Runnable() { // from class: com.disney.wdpro.dinecheckin.partymix.d
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // java.lang.Runnable
            public final void run() throws NoWhenBranchMatchedException {
                QuestionnaireFragment.performInitialTransition$lambda$1(modelWrapper, this);
            }
        }, 850L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void performInitialTransition$lambda$1(QuestionnaireModelWrapper questionnaireModelWrapper, QuestionnaireFragment questionnaireFragment) throws NoWhenBranchMatchedException {
        SectionView sectionView;
        Collection<SectionModel> collectionValues = questionnaireModelWrapper.getDynamicSections().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        SectionModel sectionModel = (SectionModel) CollectionsKt.firstOrNull(collectionValues);
        if (sectionModel == null || (sectionView = questionnaireFragment.sections.get(sectionModel.getSection().getId())) == null) {
            return;
        }
        sectionView.showHeaderDividerView();
        Iterator<T> it = sectionView.getViews().iterator();
        while (it.hasNext()) {
            ViewExtKt.setAsVisible((View) it.next());
        }
        questionnaireFragment.animateDividerToLarge(sectionView.getBottomDivider());
        View topDividerFor = questionnaireFragment.getTopDividerFor(sectionModel.getSection().getId());
        if (topDividerFor != null) {
            questionnaireFragment.animateDividerToLarge(topDividerFor);
        }
        CheckInCollapsibleSectionHeader.transition$default(sectionView.getCollapsibleHeader(), sectionModel.getHeaderModel(), false, false, 2, null);
        questionnaireFragment.getViewModel().postInitialTransition();
    }

    private final void scrollToSectionIfNecessary(String targetSectionId) {
        View rootLayoutFor = getRootLayoutFor(targetSectionId);
        if (rootLayoutFor != null) {
            DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding = this.binding;
            if (dineCheckInQuestionnaireFragmentBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dineCheckInQuestionnaireFragmentBinding = null;
            }
            dineCheckInQuestionnaireFragmentBinding.questionnaireScrollView.scrollToDescendant(rootLayoutFor);
        }
    }

    private final void setIconWithNumber(TextView icon, String iconNumber, String str) {
        com.disney.wdpro.fnb.commons.views.ViewExtKt.s(icon, iconNumber, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v11, types: [android.view.View, com.disney.wdpro.dinecheckin.partymix.sections.MultipleSelectionWithFooterSectionView] */
    /* JADX WARN: Type inference failed for: r7v5, types: [android.view.View, com.disney.wdpro.dinecheckin.partymix.sections.StandaloneMessageSectionView] */
    /* JADX WARN: Type inference failed for: r7v6, types: [android.view.View, com.disney.wdpro.dinecheckin.partymix.sections.ParentSingleStepperSectionView] */
    /* JADX WARN: Type inference failed for: r7v7, types: [android.view.View, com.disney.wdpro.dinecheckin.partymix.sections.SingleStepperSectionView] */
    /* JADX WARN: Type inference failed for: r7v8, types: [android.view.View, com.disney.wdpro.dinecheckin.partymix.sections.DropDownMenuSectionView] */
    /* JADX WARN: Type inference failed for: r7v9, types: [android.view.View, com.disney.wdpro.dinecheckin.partymix.sections.MultipleSelectionSectionView] */
    private final void setupDynamicSections(QuestionnaireModelWrapper modelWrapper) {
        ContactSection contactSection;
        Context context;
        Collection<SelectableOptionWrapper> collectionValues;
        List list;
        Object obj;
        Collection<SelectableOptionWrapper> collectionValues2;
        List list2;
        LinkedHashMap<String, SectionView> linkedHashMap = this.sections;
        Collection<SectionModel> collectionValues3 = modelWrapper.getDynamicSections().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues3, "<get-values>(...)");
        int i = 0;
        for (Object obj2 : collectionValues3) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            SectionModel sectionModel = (SectionModel) obj2;
            Section section = sectionModel.getSection();
            if (section instanceof MultipleSelectionWithFooterSection) {
                Context context2 = getContext();
                if (context2 != null) {
                    ?? multipleSelectionWithFooterSectionView = new MultipleSelectionWithFooterSectionView(context2);
                    MultipleSelectionWithFooterSection multipleSelectionWithFooterSection = (MultipleSelectionWithFooterSection) sectionModel.getSection();
                    HashMap<String, SelectableOptionWrapper> map = modelWrapper.getSelectableDynamicSectionOptions().get(sectionModel.getSection().getId());
                    if (map != null && (collectionValues2 = map.values()) != null && (list2 = CollectionsKt.toList(collectionValues2)) != null) {
                        multipleSelectionWithFooterSectionView.initialize(multipleSelectionWithFooterSection, list2, getViewModel(), i, sectionModel.getNextCta());
                        initializeSection(multipleSelectionWithFooterSectionView);
                        multipleSelectionWithFooterSectionView.initializeCollapsibleHeader(sectionModel.getHeaderModel(), getViewModel());
                        obj = multipleSelectionWithFooterSectionView;
                        linkedHashMap.put(sectionModel.getSection().getId(), (SectionView) obj);
                    }
                }
            } else if (section instanceof MultipleSelectionSection) {
                Context context3 = getContext();
                if (context3 != null) {
                    ?? multipleSelectionSectionView = new MultipleSelectionSectionView(context3);
                    MultipleSelectionSection multipleSelectionSection = (MultipleSelectionSection) sectionModel.getSection();
                    HashMap<String, SelectableOptionWrapper> map2 = modelWrapper.getSelectableDynamicSectionOptions().get(sectionModel.getSection().getId());
                    if (map2 != null && (collectionValues = map2.values()) != null && (list = CollectionsKt.toList(collectionValues)) != null) {
                        multipleSelectionSectionView.initialize(multipleSelectionSection, list, getViewModel(), i, sectionModel.getNextCta());
                        initializeSection(multipleSelectionSectionView);
                        multipleSelectionSectionView.initializeCollapsibleHeader(sectionModel.getHeaderModel(), getViewModel());
                        obj = multipleSelectionSectionView;
                        linkedHashMap.put(sectionModel.getSection().getId(), (SectionView) obj);
                    }
                }
            } else if (section instanceof DropDownMenuSection) {
                Context context4 = getContext();
                if (context4 != null) {
                    ?? dropDownMenuSectionView = new DropDownMenuSectionView(context4);
                    DropDownMenuSection dropDownMenuSection = (DropDownMenuSection) sectionModel.getSection();
                    SingleSelectionWrapper singleSelectionWrapper = modelWrapper.getDropDownSelections().get(sectionModel.getSection().getId());
                    if (singleSelectionWrapper != null) {
                        dropDownMenuSectionView.initialize(dropDownMenuSection, singleSelectionWrapper, getViewModel(), i, sectionModel.getNextCta());
                        initializeSection(dropDownMenuSectionView);
                        dropDownMenuSectionView.initializeCollapsibleHeader(sectionModel.getHeaderModel(), getViewModel());
                        obj = dropDownMenuSectionView;
                        linkedHashMap.put(sectionModel.getSection().getId(), (SectionView) obj);
                    }
                }
            } else if (section instanceof SingleStepperSection) {
                Context context5 = getContext();
                if (context5 != null) {
                    ?? singleStepperSectionView = new SingleStepperSectionView(context5);
                    SingleStepperSection singleStepperSection = (SingleStepperSection) sectionModel.getSection();
                    StepperOptionsWrapper stepperOptionsWrapper = modelWrapper.getStepperOptions().get(sectionModel.getSection().getId());
                    if (stepperOptionsWrapper != null) {
                        singleStepperSectionView.initialize(singleStepperSection, stepperOptionsWrapper, getViewModel(), getViewModel(), i, sectionModel.getNextCta());
                        initializeSection(singleStepperSectionView);
                        singleStepperSectionView.initializeCollapsibleHeader(sectionModel.getHeaderModel(), getViewModel());
                        obj = singleStepperSectionView;
                        linkedHashMap.put(sectionModel.getSection().getId(), (SectionView) obj);
                    }
                }
            } else if (section instanceof ParentSingleStepperSection) {
                Context context6 = getContext();
                if (context6 != null) {
                    ?? parentSingleStepperSectionView = new ParentSingleStepperSectionView(context6);
                    ParentSingleStepperSection parentSingleStepperSection = (ParentSingleStepperSection) sectionModel.getSection();
                    String additionalGuestsText = modelWrapper.getAdditionalGuestsText();
                    StepperOptionsWrapper stepperOptionsWrapper2 = modelWrapper.getStepperOptions().get(sectionModel.getSection().getId());
                    if (stepperOptionsWrapper2 != null) {
                        parentSingleStepperSectionView.initialize(new ParentSingleStepperSectionData(parentSingleStepperSection, additionalGuestsText, stepperOptionsWrapper2, sectionModel.getNestedSection(), sectionModel.getNestedSection() != null ? modelWrapper.getStepperOptions().get(sectionModel.getNestedSection().getId()) : null, getViewModel(), getViewModel(), modelWrapper.getGratuityWarning(), modelWrapper.getGratuityWarningInitialVisibility(), !modelWrapper.getWaitTimesInformationEnabled(), i), sectionModel.getNextCta());
                        initializeSection(parentSingleStepperSectionView);
                        parentSingleStepperSectionView.initializeCollapsibleHeader(sectionModel.getHeaderModel(), getViewModel());
                        obj = parentSingleStepperSectionView;
                        linkedHashMap.put(sectionModel.getSection().getId(), (SectionView) obj);
                    }
                }
            } else if ((section instanceof StandaloneMessageSection) && (context = getContext()) != null) {
                ?? standaloneMessageSectionView = new StandaloneMessageSectionView(context);
                standaloneMessageSectionView.initialize(new StandaloneMessageSectionData((StandaloneMessageSection) sectionModel.getSection(), getViewModel(), i), sectionModel.getNextCta());
                initializeSection(standaloneMessageSectionView);
                standaloneMessageSectionView.initializeCollapsibleHeader(sectionModel.getHeaderModel(), getViewModel());
                obj = standaloneMessageSectionView;
                linkedHashMap.put(sectionModel.getSection().getId(), (SectionView) obj);
            }
            i = i2;
        }
        if (modelWrapper.getQuestionnaireType() != QuestionnaireType.WALK_UP || (contactSection = this.contactSection) == null) {
            return;
        }
        linkedHashMap.put(CheckInSession.CONTACT_SECTION_ID, contactSection);
        contactSection.initializeCollapsibleHeader(modelWrapper.getContactSummary(), getContactViewModel());
    }

    private final void setupObservers() {
        m0<QuestionnaireState> stateLiveData = getViewModel().getStateLiveData();
        ViewModelExtKt.unObserve(this, stateLiveData);
        stateLiveData.observe(this, new s0() { // from class: com.disney.wdpro.dinecheckin.partymix.QuestionnaireFragment$setupObservers$$inlined$reObserve$1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) throws NoWhenBranchMatchedException {
                this.$receiver$inlined.onStateChanged((QuestionnaireState) t);
            }
        });
        m0<ContactState> stateLiveData2 = getContactViewModel().getStateLiveData();
        ViewModelExtKt.unObserve(this, stateLiveData2);
        stateLiveData2.observe(this, new s0() { // from class: com.disney.wdpro.dinecheckin.partymix.QuestionnaireFragment$setupObservers$$inlined$reObserve$2
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) throws NoWhenBranchMatchedException {
                this.$receiver$inlined.onContactStateChanged((ContactState) t);
            }
        });
        m0<QuestionnaireButtonState> buttonStateLiveData$dinecheckin_release = getContactViewModel().getButtonStateLiveData$dinecheckin_release();
        ViewModelExtKt.unObserve(this, buttonStateLiveData$dinecheckin_release);
        buttonStateLiveData$dinecheckin_release.observe(this, new s0() { // from class: com.disney.wdpro.dinecheckin.partymix.QuestionnaireFragment$setupObservers$$inlined$reObserve$3
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                KotlinExtKt.and(this.this$0.contactSection, (QuestionnaireButtonState) t, new Function2<ContactSection, QuestionnaireButtonState, Unit>() { // from class: com.disney.wdpro.dinecheckin.partymix.QuestionnaireFragment$setupObservers$3$1
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws NoWhenBranchMatchedException {
                        invoke((ContactSection) obj, (QuestionnaireButtonState) obj2);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final void invoke(ContactSection contactSection, QuestionnaireButtonState questionnaireButtonState) throws NoWhenBranchMatchedException {
                        Intrinsics.checkNotNullParameter(contactSection, CheckInServiceConstantsKt.PROPERTY_SECTION);
                        Intrinsics.checkNotNullParameter(questionnaireButtonState, "state");
                        contactSection.updateNextButton(questionnaireButtonState);
                    }
                });
            }
        });
        m0<NotificationState> stateLiveData3 = getNotificationViewModel().getStateLiveData();
        ViewModelExtKt.unObserve(this, stateLiveData3);
        stateLiveData3.observe(this, new s0() { // from class: com.disney.wdpro.dinecheckin.partymix.QuestionnaireFragment$setupObservers$$inlined$reObserve$4
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onNotificationStateChanged((NotificationState) t);
            }
        });
        m0<QuestionnaireButtonState> buttonStateLiveData$dinecheckin_release2 = getNotificationViewModel().getButtonStateLiveData$dinecheckin_release();
        ViewModelExtKt.unObserve(this, buttonStateLiveData$dinecheckin_release2);
        buttonStateLiveData$dinecheckin_release2.observe(this, new s0() { // from class: com.disney.wdpro.dinecheckin.partymix.QuestionnaireFragment$setupObservers$$inlined$reObserve$5
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onNotificationButtonStateChanged((QuestionnaireButtonState) t);
            }
        });
    }

    private final void setupSectionConnections() {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding = this.binding;
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding2 = null;
        if (dineCheckInQuestionnaireFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInQuestionnaireFragmentBinding = null;
        }
        cVar.p(dineCheckInQuestionnaireFragmentBinding.questionnaireScrollContentLayout);
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding3 = this.binding;
        if (dineCheckInQuestionnaireFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInQuestionnaireFragmentBinding3 = null;
        }
        ConstraintLayout constraintLayout = dineCheckInQuestionnaireFragmentBinding3.questionnaireHeader;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "questionnaireHeader");
        Collection<SectionView> collectionValues = this.sections.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ConstraintLayout constraintLayout2 = (SectionView) it.next();
            Intrinsics.checkNotNull(constraintLayout2, "null cannot be cast to non-null type android.view.View");
            connectSection(cVar, (View) constraintLayout2, (View) constraintLayout);
            constraintLayout = constraintLayout2;
        }
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding4 = this.binding;
        if (dineCheckInQuestionnaireFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInQuestionnaireFragmentBinding4 = null;
        }
        ConstraintLayout constraintLayout3 = dineCheckInQuestionnaireFragmentBinding4.notificationLayout;
        Intrinsics.checkNotNullExpressionValue(constraintLayout3, "notificationLayout");
        connectSection(cVar, constraintLayout3, (View) constraintLayout);
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding5 = this.binding;
        if (dineCheckInQuestionnaireFragmentBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dineCheckInQuestionnaireFragmentBinding2 = dineCheckInQuestionnaireFragmentBinding5;
        }
        cVar.i(dineCheckInQuestionnaireFragmentBinding2.questionnaireScrollContentLayout);
    }

    private final void setupSectionLayoutTransitions() {
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding = this.binding;
        if (dineCheckInQuestionnaireFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInQuestionnaireFragmentBinding = null;
        }
        dineCheckInQuestionnaireFragmentBinding.notificationLayout.getLayoutTransition().enableTransitionType(4);
    }

    private final void showGratuityWarning(String sectionId) {
        SectionView sectionView = this.sections.get(sectionId);
        ParentSingleStepperSectionView parentSingleStepperSectionView = sectionView instanceof ParentSingleStepperSectionView ? (ParentSingleStepperSectionView) sectionView : null;
        if (parentSingleStepperSectionView != null) {
            parentSingleStepperSectionView.showWarning();
        }
    }

    private final void showMultiSelectionFooter(String sectionId) {
        SectionView sectionView = this.sections.get(sectionId);
        MultipleSelectionWithFooterSectionView multipleSelectionWithFooterSectionView = sectionView instanceof MultipleSelectionWithFooterSectionView ? (MultipleSelectionWithFooterSectionView) sectionView : null;
        if (multipleSelectionWithFooterSectionView != null) {
            multipleSelectionWithFooterSectionView.showFooter();
        }
    }

    private final void startViewModels(Bundle bundle) {
        getViewModel().start(bundle);
        getContactViewModel().start();
        getNotificationViewModel().start();
    }

    private final void submitCheckIn(NotificationModelWrapper notificationsModelWrapper) {
        Context context = getContext();
        if (context != null) {
            if (!isNotificationEnabled(context)) {
                DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding = this.binding;
                if (dineCheckInQuestionnaireFragmentBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    dineCheckInQuestionnaireFragmentBinding = null;
                }
                String text = dineCheckInQuestionnaireFragmentBinding.phoneNumberTextField.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                if (text.length() == 0) {
                    CheckInActivity activity = getActivity();
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.checkin.CheckInActivity");
                    activity.openBottomSheet(new PersistentBottomSheet.Model(notificationsModelWrapper.getSubmitHalfStackMessage(), notificationsModelWrapper.getSubmitHalfStackConfirmCTA(), notificationsModelWrapper.getSubmitHalfStackCancelCTA()));
                    return;
                }
            }
            CheckInActivity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.checkin.CheckInActivity");
            activity2.submitCheckIn();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void transition(String fromId, String toId, boolean revertHeaderToInactive) throws NoWhenBranchMatchedException {
        CheckInCollapsibleSectionHeader.SummaryModel headerModelFor;
        CheckInCollapsibleSectionHeader.SummaryModel headerModelFor2;
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding = this.binding;
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding2 = null;
        if (dineCheckInQuestionnaireFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInQuestionnaireFragmentBinding = null;
        }
        LayoutTransition layoutTransition = dineCheckInQuestionnaireFragmentBinding.checkInRootLayout.getLayoutTransition();
        layoutTransition.setInterpolator(3, new AccelerateDecelerateInterpolator());
        layoutTransition.setInterpolator(1, new AccelerateDecelerateInterpolator());
        layoutTransition.setInterpolator(2, new AccelerateDecelerateInterpolator());
        layoutTransition.setInterpolator(0, new AccelerateDecelerateInterpolator());
        layoutTransition.setDuration(400L);
        Intrinsics.checkNotNull(layoutTransition);
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding3 = this.binding;
        if (dineCheckInQuestionnaireFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dineCheckInQuestionnaireFragmentBinding2 = dineCheckInQuestionnaireFragmentBinding3;
        }
        ConstraintLayout constraintLayout = dineCheckInQuestionnaireFragmentBinding2.checkInRootLayout;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "checkInRootLayout");
        LayoutTransitionExtKt.addResettingTransitionListener$default(layoutTransition, constraintLayout, null, null, 6, null);
        CheckInCollapsibleSectionHeader headerFor = getHeaderFor(fromId);
        if (headerFor != null && (headerModelFor2 = getHeaderModelFor(fromId)) != null) {
            CheckInCollapsibleSectionHeader.transition$default(headerFor, headerModelFor2, revertHeaderToInactive, false, 4, null);
        }
        CheckInCollapsibleSectionHeader headerFor2 = getHeaderFor(toId);
        if (headerFor2 != null && (headerModelFor = getHeaderModelFor(toId)) != null) {
            CheckInCollapsibleSectionHeader.transition$default(headerFor2, headerModelFor, false, false, 6, null);
        }
        List<View> viewsFor = getViewsFor(fromId);
        if (viewsFor != null) {
            for (View view : viewsFor) {
                if (Intrinsics.areEqual(fromId, CheckInSession.NOTIFICATION_SECTION_ID)) {
                    ViewExtKt.setAsInvisible(view);
                } else {
                    ViewExtKt.setAsGone(view);
                }
            }
        }
        List<View> viewsFor2 = getViewsFor(toId);
        if (viewsFor2 != null) {
            Iterator<T> it = viewsFor2.iterator();
            while (it.hasNext()) {
                ViewExtKt.setAsVisible((View) it.next());
            }
        }
        View topDividerFor = getTopDividerFor(fromId);
        View bottomDividerFor = getBottomDividerFor(fromId);
        View topDividerFor2 = getTopDividerFor(toId);
        View bottomDividerFor2 = getBottomDividerFor(toId);
        if (!Intrinsics.areEqual(bottomDividerFor, topDividerFor2) && bottomDividerFor != null) {
            animateDividerToSmall(bottomDividerFor);
        }
        if (!Intrinsics.areEqual(topDividerFor, bottomDividerFor2) && topDividerFor != null) {
            animateDividerToSmall(topDividerFor);
        }
        if (topDividerFor2 != null) {
            animateDividerToLarge(topDividerFor2);
        }
        if (bottomDividerFor2 != null) {
            animateDividerToLarge(bottomDividerFor2);
        }
        scrollToSectionIfNecessary(toId);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    static /* synthetic */ void transition$default(QuestionnaireFragment questionnaireFragment, String str, String str2, boolean z, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 4) != 0) {
            z = false;
        }
        questionnaireFragment.transition(str, str2, z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void transitionToNotification(String fromId) throws NoWhenBranchMatchedException {
        CheckInCollapsibleSectionHeader.SummaryModel headerModelFor;
        CheckInCollapsibleSectionHeader headerFor = getHeaderFor(fromId);
        if (headerFor != null && (headerModelFor = getHeaderModelFor(fromId)) != null) {
            CheckInCollapsibleSectionHeader.transition$default(headerFor, headerModelFor, false, false, 4, null);
        }
        View bottomDividerFor = getBottomDividerFor(fromId);
        if (bottomDividerFor != null) {
            animateDividerToSmall(bottomDividerFor);
        }
        View topDividerFor = getTopDividerFor(fromId);
        if (topDividerFor != null) {
            animateDividerToSmall(topDividerFor);
        }
        List<View> viewsFor = getViewsFor(fromId);
        if (viewsFor != null) {
            Iterator<T> it = viewsFor.iterator();
            while (it.hasNext()) {
                ViewExtKt.setAsGone((View) it.next());
            }
        }
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding = this.binding;
        if (dineCheckInQuestionnaireFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInQuestionnaireFragmentBinding = null;
        }
        dineCheckInQuestionnaireFragmentBinding.questionnaireScrollContentLayout.postDelayed(new Runnable() { // from class: com.disney.wdpro.dinecheckin.partymix.a
            @Override // java.lang.Runnable
            public final void run() {
                QuestionnaireFragment.transitionToNotification$lambda$4(this.a);
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void transitionToNotification$lambda$4(final QuestionnaireFragment questionnaireFragment) {
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding = questionnaireFragment.binding;
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding2 = null;
        if (dineCheckInQuestionnaireFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInQuestionnaireFragmentBinding = null;
        }
        ScrollView scrollView = dineCheckInQuestionnaireFragmentBinding.questionnaireScrollView;
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding3 = questionnaireFragment.binding;
        if (dineCheckInQuestionnaireFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInQuestionnaireFragmentBinding3 = null;
        }
        scrollView.smoothScrollTo(0, dineCheckInQuestionnaireFragmentBinding3.questionnaireScrollContentLayout.getBottom());
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding4 = questionnaireFragment.binding;
        if (dineCheckInQuestionnaireFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dineCheckInQuestionnaireFragmentBinding2 = dineCheckInQuestionnaireFragmentBinding4;
        }
        dineCheckInQuestionnaireFragmentBinding2.questionnaireScrollContentLayout.postDelayed(new Runnable() { // from class: com.disney.wdpro.dinecheckin.partymix.e
            @Override // java.lang.Runnable
            public final void run() {
                QuestionnaireFragment.transitionToNotification$lambda$4$0(this.a);
            }
        }, 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void transitionToNotification$lambda$4$0(QuestionnaireFragment questionnaireFragment) {
        View topDividerFor = questionnaireFragment.getTopDividerFor(CheckInSession.NOTIFICATION_SECTION_ID);
        if (topDividerFor != null) {
            questionnaireFragment.animateDividerToLarge(topDividerFor);
        }
        List<View> viewsFor = questionnaireFragment.getViewsFor(CheckInSession.NOTIFICATION_SECTION_ID);
        if (viewsFor != null) {
            for (View view : viewsFor) {
                view.setAlpha(CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA);
                ViewExtKt.setAsVisible(view);
                view.animate().alpha(1.0f).setDuration(500L).start();
            }
        }
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBinding = questionnaireFragment.binding;
        if (dineCheckInQuestionnaireFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInQuestionnaireFragmentBinding = null;
        }
        TextView textView = dineCheckInQuestionnaireFragmentBinding.notificationHeader;
        Intrinsics.checkNotNullExpressionValue(textView, "notificationHeader");
        ViewExtKt.sendAccessibilityFocusDelayed(textView, 100L);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void unHighlightTextField(ContactState.OnNameTextFieldLostFocus state) throws NoWhenBranchMatchedException {
        View textFieldActiveLineFor = getTextFieldActiveLineFor(state.getNameType());
        if (textFieldActiveLineFor != null) {
            ViewExtKt.setAsInvisible(textFieldActiveLineFor);
        }
    }

    private final void updateButtonFor(String sectionId, QuestionnaireButtonState buttonState) {
        SectionView sectionView = this.sections.get(sectionId);
        if (sectionView != null) {
            sectionView.updateNextButton(buttonState);
        }
    }

    private final void updateNextButton(QuestionnaireButtonState state, Button button) {
        if (state instanceof QuestionnaireButtonState.Enabled) {
            button.setEnabled(true);
            button.setText(((QuestionnaireButtonState.Enabled) state).getText());
        } else if (state instanceof QuestionnaireButtonState.Disabled) {
            button.setEnabled(false);
            button.setText(((QuestionnaireButtonState.Disabled) state).getText());
        }
    }

    private final void updateStepperValues(String sectionId) {
        SectionView sectionView = this.sections.get(sectionId);
        if (sectionView instanceof SingleStepperSectionView) {
            ((SingleStepperSectionView) sectionView).updateValues();
            return;
        }
        if (sectionView instanceof ParentSingleStepperSectionView) {
            ((ParentSingleStepperSectionView) sectionView).updateValues();
            return;
        }
        if (Intrinsics.areEqual(sectionId, CheckInSession.SEATING_OPTIONS_SECTION_ID)) {
            SectionView sectionView2 = this.sections.get("partyMix");
            ParentSingleStepperSectionView parentSingleStepperSectionView = sectionView2 instanceof ParentSingleStepperSectionView ? (ParentSingleStepperSectionView) sectionView2 : null;
            if (parentSingleStepperSectionView != null) {
                parentSingleStepperSectionView.updateValues();
            }
        }
    }

    private final void updateSubtitleFor(String sectionId, String subtitle) {
        SectionView sectionView;
        if (Intrinsics.areEqual(sectionId, CheckInSession.CONTACT_SECTION_ID)) {
            ContactSection contactSection = this.contactSection;
            if (contactSection != null) {
                contactSection.updateSubtitle(subtitle);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(sectionId, CheckInSession.NOTIFICATION_SECTION_ID) || (sectionView = this.sections.get(sectionId)) == null) {
            return;
        }
        sectionView.updateSubtitle(subtitle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final QuestionnaireViewModel viewModel_delegate$lambda$0(QuestionnaireFragment questionnaireFragment) {
        return (QuestionnaireViewModel) v1.d(questionnaireFragment, questionnaireFragment.getQuestionnaireViewModelFactory()).a(QuestionnaireViewModel.class);
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.BaseCheckInFragment
    @NotNull
    public CheckInFlowState checkInFlowState() {
        return CheckInFlowState.Questionnaire.INSTANCE;
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.BaseCheckInFragment, com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public /* bridge */ /* synthetic */ void denied(@NotNull cn.f fVar) {
        super.denied(fVar);
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.BaseCheckInFragment, com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public /* bridge */ /* synthetic */ void deniedPermanently(@NotNull cn.f fVar) {
        super.deniedPermanently(fVar);
    }

    @NotNull
    public final k<NotificationViewModel> getNotificationViewModelFactory() {
        k<NotificationViewModel> kVar = this.notificationViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("notificationViewModelFactory");
        return null;
    }

    @NotNull
    public final k<QuestionnaireContactViewModel> getQuestionnaireContactViewModelFactory() {
        k<QuestionnaireContactViewModel> kVar = this.questionnaireContactViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("questionnaireContactViewModelFactory");
        return null;
    }

    @NotNull
    public final k<QuestionnaireViewModel> getQuestionnaireViewModelFactory() {
        k<QuestionnaireViewModel> kVar = this.questionnaireViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("questionnaireViewModelFactory");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        setupObservers();
        startViewModels(savedInstanceState);
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getViewModel().trackQuestionnaireState(savedInstanceState);
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DineCheckInQuestionnaireFragmentBinding dineCheckInQuestionnaireFragmentBindingInflate = DineCheckInQuestionnaireFragmentBinding.inflate(inflater);
        Intrinsics.checkNotNullExpressionValue(dineCheckInQuestionnaireFragmentBindingInflate, "inflate(...)");
        this.binding = dineCheckInQuestionnaireFragmentBindingInflate;
        if (dineCheckInQuestionnaireFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInQuestionnaireFragmentBindingInflate = null;
        }
        ConstraintLayout root = dineCheckInQuestionnaireFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public void onResume() {
        super.onResume();
        checkNotificationSettingsAndUpdateSection();
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        getViewModel().onSaveInstanceState(outState);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.dinecheckin.checkin.BaseCheckInFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setupSectionLayoutTransitions();
    }

    public final void setNotificationViewModelFactory(@NotNull k<NotificationViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.notificationViewModelFactory = kVar;
    }

    public final void setQuestionnaireContactViewModelFactory(@NotNull k<QuestionnaireContactViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.questionnaireContactViewModelFactory = kVar;
    }

    public final void setQuestionnaireViewModelFactory(@NotNull k<QuestionnaireViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.questionnaireViewModelFactory = kVar;
    }
}

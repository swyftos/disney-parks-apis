package com.disney.wdpro.dinecheckin.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.telephony.PhoneNumberUtils;
import com.disney.wdpro.commons.monitor.FinderExtKt;
import com.disney.wdpro.commons.monitor.ParcelExtKt;
import com.disney.wdpro.commons.monitor.StringExtKt;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.analytics.EventConstantsKt;
import com.disney.wdpro.dinecheckin.dine.KParcelable;
import com.disney.wdpro.dinecheckin.partymix.CheckInStepperKeysKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.Allergy;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInFlowEntryPoint;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.ContactInfo;
import com.disney.wdpro.dinecheckin.services.checkin.model.DynamicContent;
import com.disney.wdpro.dinecheckin.services.checkin.model.LocationSettingsResponse;
import com.disney.wdpro.dinecheckin.services.checkin.model.Option;
import com.disney.wdpro.dinecheckin.services.checkin.model.PartyMixSelection;
import com.disney.wdpro.dinecheckin.services.checkin.model.QuestionnaireSelections;
import com.disney.wdpro.dinecheckin.services.checkin.model.QuestionnaireSettings;
import com.disney.wdpro.dinecheckin.services.checkin.model.SearchDiningReservationDetails;
import com.disney.wdpro.dinecheckin.services.checkin.model.SearchDiningReservationResponse;
import com.disney.wdpro.dinecheckin.services.checkin.model.Selection;
import com.disney.wdpro.dinecheckin.services.checkin.model.SubmitCheckInRequest;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.DropDownMenuSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.MultipleSelectionSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.MultipleSelectionWithFooterSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.NestedSingleStepperSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.ParentSingleStepperSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.QuestionnaireComponents;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.Section;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.SingleStepperSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.StandaloneMessageSection;
import com.disney.wdpro.dinecheckin.services.walkup.model.LocationWaitTime;
import com.disney.wdpro.dinecheckin.services.walkup.model.Reservation;
import com.disney.wdpro.dinecheckin.services.walkup.model.WaitTimesResponse;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.itinerary.PartyMix;
import com.google.common.base.p;
import com.google.common.base.y;
import gp.x;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000\u0082\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b&\n\u0002\u0010\u0000\n\u0002\bC\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 \u0089\u00022\u00020\u0001:\u0002\u0089\u0002B\u0097\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0018\u0010\u0019B\u0011\b\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u0018\u0010\u001cJ'\u0010!\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J!\u0010$\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\f2\u0006\u0010#\u001a\u00020\u001eH\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020\fH\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\u00020+2\u0006\u0010&\u001a\u00020\f2\u0006\u0010*\u001a\u00020\u001eH\u0002¢\u0006\u0004\b,\u0010-J\u001f\u0010/\u001a\u00020+2\u0006\u0010&\u001a\u00020\f2\u0006\u0010.\u001a\u00020\u001eH\u0002¢\u0006\u0004\b/\u0010-J\u0017\u00101\u001a\u00020\u001e2\u0006\u00100\u001a\u00020\fH\u0002¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u001e2\u0006\u00103\u001a\u00020\u001eH\u0002¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u0002072\u0006\u00106\u001a\u00020\fH\u0002¢\u0006\u0004\b8\u00109J\u0015\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:H\u0002¢\u0006\u0004\b<\u0010=J\u0019\u0010?\u001a\u0004\u0018\u00010>2\u0006\u0010&\u001a\u00020\fH\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020'H\u0002¢\u0006\u0004\bA\u0010BJ\u001b\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0CH\u0002¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020+¢\u0006\u0004\bF\u0010GJ\u0015\u0010I\u001a\u00020+2\u0006\u0010H\u001a\u00020\u0000¢\u0006\u0004\bI\u0010JJ/\u0010S\u001a\u00020+2\u0006\u0010L\u001a\u00020K2\u0006\u0010N\u001a\u00020M2\b\u0010P\u001a\u0004\u0018\u00010O2\u0006\u0010R\u001a\u00020Q¢\u0006\u0004\bS\u0010TJ\u001f\u0010V\u001a\u00020+2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010U\u001a\u00020\u001eH\u0016¢\u0006\u0004\bV\u0010WJ\r\u0010Y\u001a\u00020X¢\u0006\u0004\bY\u0010ZJ)\u0010\\\u001a\u00020+2\u0006\u0010&\u001a\u00020\f2\u0006\u0010[\u001a\u00020\u001e2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\\\u0010]J\u0015\u0010^\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\f¢\u0006\u0004\b^\u00102J\u001d\u0010_\u001a\u00020'2\u0006\u0010&\u001a\u00020\f2\u0006\u0010[\u001a\u00020\u001e¢\u0006\u0004\b_\u0010`J!\u0010a\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\f2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\f¢\u0006\u0004\ba\u0010bJ\u000f\u0010c\u001a\u0004\u0018\u00010\f¢\u0006\u0004\bc\u0010dJ\u000f\u0010e\u001a\u0004\u0018\u00010\f¢\u0006\u0004\be\u0010dJ\u0015\u0010g\u001a\u00020f2\u0006\u00106\u001a\u00020\f¢\u0006\u0004\bg\u0010hJ\u0017\u0010j\u001a\u00020\u001e2\b\b\u0002\u0010i\u001a\u00020\u001e¢\u0006\u0004\bj\u00105J+\u0010m\u001a\u0004\u0018\u00010\u001e2\u0006\u0010&\u001a\u00020\f2\u0012\u0010l\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0k\"\u00020\f¢\u0006\u0004\bm\u0010nJ\r\u0010o\u001a\u00020\u001e¢\u0006\u0004\bo\u0010pJ\r\u0010q\u001a\u00020\u001e¢\u0006\u0004\bq\u0010pJ\r\u0010r\u001a\u00020\f¢\u0006\u0004\br\u0010dJ\r\u0010s\u001a\u00020\f¢\u0006\u0004\bs\u0010dJ\r\u0010t\u001a\u00020\f¢\u0006\u0004\bt\u0010dJ\r\u0010u\u001a\u00020'¢\u0006\u0004\bu\u0010BJ\r\u0010v\u001a\u00020\f¢\u0006\u0004\bv\u0010dJ\r\u0010w\u001a\u00020'¢\u0006\u0004\bw\u0010BJ\r\u0010x\u001a\u00020'¢\u0006\u0004\bx\u0010BJ\r\u0010y\u001a\u00020'¢\u0006\u0004\by\u0010BJ\u0012\u0010z\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bz\u0010{J\u0012\u0010|\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b|\u0010}J\u0012\u0010~\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b~\u0010\u007fJ\u0015\u0010\u0080\u0001\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0015\u0010\u0082\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0012\u0010\u0084\u0001\u001a\u00020\fHÆ\u0003¢\u0006\u0005\b\u0084\u0001\u0010dJ\u0012\u0010\u0085\u0001\u001a\u00020\fHÆ\u0003¢\u0006\u0005\b\u0085\u0001\u0010dJ\u0013\u0010\u0086\u0001\u001a\u00020\u000fHÆ\u0003¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0012\u0010\u0088\u0001\u001a\u00020\fHÆ\u0003¢\u0006\u0005\b\u0088\u0001\u0010dJ\u0013\u0010\u0089\u0001\u001a\u00020\u0012HÆ\u0003¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0015\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u0013\u0010\u008d\u0001\u001a\u00020\u0012HÆ\u0003¢\u0006\u0006\b\u008d\u0001\u0010\u008a\u0001J\u0014\u0010\u008e\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0005\b\u008e\u0001\u0010dJ¡\u0001\u0010H\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00122\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0005\bH\u0010\u008f\u0001J\u0012\u0010\u0090\u0001\u001a\u00020\fHÖ\u0001¢\u0006\u0005\b\u0090\u0001\u0010dJ\u0012\u0010\u0091\u0001\u001a\u00020\u001eHÖ\u0001¢\u0006\u0005\b\u0091\u0001\u0010pJ\u001f\u0010\u0094\u0001\u001a\u00020'2\n\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0092\u0001HÖ\u0003¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001R(\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0003\u0010\u0096\u0001\u001a\u0005\b\u0097\u0001\u0010{\"\u0006\b\u0098\u0001\u0010\u0099\u0001R(\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0005\u0010\u009a\u0001\u001a\u0005\b\u009b\u0001\u0010}\"\u0006\b\u009c\u0001\u0010\u009d\u0001R(\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0007\u0010\u009e\u0001\u001a\u0005\b\u009f\u0001\u0010\u007f\"\u0006\b \u0001\u0010¡\u0001R)\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\t\u0010¢\u0001\u001a\u0006\b£\u0001\u0010\u0081\u0001\"\u0006\b¤\u0001\u0010¥\u0001R)\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u000b\u0010¦\u0001\u001a\u0006\b§\u0001\u0010\u0083\u0001\"\u0006\b¨\u0001\u0010©\u0001R&\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\r\u0010ª\u0001\u001a\u0005\b«\u0001\u0010d\"\u0006\b¬\u0001\u0010\u00ad\u0001R&\u0010\u000e\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u000e\u0010ª\u0001\u001a\u0005\b®\u0001\u0010d\"\u0006\b¯\u0001\u0010\u00ad\u0001R'\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0010\u0010°\u0001\u001a\u0006\b±\u0001\u0010\u0087\u0001\"\u0006\b²\u0001\u0010³\u0001R&\u0010\u0011\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0011\u0010ª\u0001\u001a\u0005\b´\u0001\u0010d\"\u0006\bµ\u0001\u0010\u00ad\u0001R'\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0013\u0010¶\u0001\u001a\u0006\b·\u0001\u0010\u008a\u0001\"\u0006\b¸\u0001\u0010¹\u0001R)\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0015\u0010º\u0001\u001a\u0006\b»\u0001\u0010\u008c\u0001\"\u0006\b¼\u0001\u0010½\u0001R'\u0010\u0016\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0016\u0010¶\u0001\u001a\u0006\b¾\u0001\u0010\u008a\u0001\"\u0006\b¿\u0001\u0010¹\u0001R(\u0010\u0017\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0017\u0010ª\u0001\u001a\u0005\bÀ\u0001\u0010d\"\u0006\bÁ\u0001\u0010\u00ad\u0001R'\u0010L\u001a\u00020K8\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0005\bL\u0010Â\u0001\u001a\u0006\bÃ\u0001\u0010Ä\u0001\"\u0006\bÅ\u0001\u0010Æ\u0001R'\u0010N\u001a\u00020M8\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0005\bN\u0010Ç\u0001\u001a\u0006\bÈ\u0001\u0010É\u0001\"\u0006\bÊ\u0001\u0010Ë\u0001R)\u0010P\u001a\u0004\u0018\u00010O8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bP\u0010Ì\u0001\u001a\u0006\bÍ\u0001\u0010Î\u0001\"\u0006\bÏ\u0001\u0010Ð\u0001R'\u0010R\u001a\u00020Q8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bR\u0010Ñ\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001\"\u0006\bÔ\u0001\u0010Õ\u0001RG\u0010Ø\u0001\u001a \u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020>0Ö\u0001j\u000f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020>`×\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bØ\u0001\u0010Ù\u0001\u001a\u0006\bÚ\u0001\u0010Û\u0001\"\u0006\bÜ\u0001\u0010Ý\u0001R\u0087\u0001\u0010á\u0001\u001a`\u0012\u0004\u0012\u00020\f\u0012$\u0012\"\u0012\u0004\u0012\u00020\f\u0012\u0005\u0012\u00030ß\u00010Þ\u0001j\u0010\u0012\u0004\u0012\u00020\f\u0012\u0005\u0012\u00030ß\u0001`à\u00010Þ\u0001j/\u0012\u0004\u0012\u00020\f\u0012$\u0012\"\u0012\u0004\u0012\u00020\f\u0012\u0005\u0012\u00030ß\u00010Þ\u0001j\u0010\u0012\u0004\u0012\u00020\f\u0012\u0005\u0012\u00030ß\u0001`à\u0001`à\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bá\u0001\u0010â\u0001\u001a\u0006\bã\u0001\u0010ä\u0001\"\u0006\bå\u0001\u0010æ\u0001RI\u0010è\u0001\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0005\u0012\u00030ç\u00010Þ\u0001j\u0010\u0012\u0004\u0012\u00020\f\u0012\u0005\u0012\u00030ç\u0001`à\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bè\u0001\u0010â\u0001\u001a\u0006\bé\u0001\u0010ä\u0001\"\u0006\bê\u0001\u0010æ\u0001RI\u0010ì\u0001\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0005\u0012\u00030ë\u00010Þ\u0001j\u0010\u0012\u0004\u0012\u00020\f\u0012\u0005\u0012\u00030ë\u0001`à\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bì\u0001\u0010â\u0001\u001a\u0006\bí\u0001\u0010ä\u0001\"\u0006\bî\u0001\u0010æ\u0001R0\u0010ñ\u0001\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030ð\u00010:0ï\u00018\u0006¢\u0006\u0010\n\u0006\bñ\u0001\u0010ò\u0001\u001a\u0006\bó\u0001\u0010ô\u0001R(\u0010õ\u0001\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bõ\u0001\u0010ö\u0001\u001a\u0005\bõ\u0001\u0010B\"\u0006\b÷\u0001\u0010ø\u0001R(\u0010ù\u0001\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bù\u0001\u0010ö\u0001\u001a\u0005\bù\u0001\u0010B\"\u0006\bú\u0001\u0010ø\u0001R(\u0010û\u0001\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bû\u0001\u0010ª\u0001\u001a\u0005\bü\u0001\u0010d\"\u0006\bý\u0001\u0010\u00ad\u0001R(\u0010þ\u0001\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bþ\u0001\u0010ª\u0001\u001a\u0005\bÿ\u0001\u0010d\"\u0006\b\u0080\u0002\u0010\u00ad\u0001R(\u0010\u0081\u0002\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0081\u0002\u0010ª\u0001\u001a\u0005\b\u0082\u0002\u0010d\"\u0006\b\u0083\u0002\u0010\u00ad\u0001R\u0013\u0010\u0084\u0002\u001a\u00020'8F¢\u0006\u0007\u001a\u0005\b\u0084\u0002\u0010BR\u0015\u0010\u0088\u0002\u001a\u00030\u0085\u00028F¢\u0006\b\u001a\u0006\b\u0086\u0002\u0010\u0087\u0002¨\u0006\u008a\u0002"}, d2 = {"Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "Lcom/disney/wdpro/dinecheckin/dine/KParcelable;", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "diningItem", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimesResponse;", "waitTimesResponse", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/LocationWaitTime;", "waitTime", "", "walkUpDistanceInMeters", "Lcom/disney/wdpro/service/model/Profile;", "profile", "", "requestId", "mealPeriod", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInFlowEntryPoint;", "entryPoint", EventConstantsKt.CHECK_IN_CONVERSATION, "", "startTimeForCheckInFlow", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/Reservation;", "conflictingReservation", "lastUserInteractionMillis", "completionDeepLink", "<init>", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimesResponse;Lcom/disney/wdpro/dinecheckin/services/walkup/model/LocationWaitTime;Ljava/lang/Float;Lcom/disney/wdpro/service/model/Profile;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInFlowEntryPoint;Ljava/lang/String;JLcom/disney/wdpro/dinecheckin/services/walkup/model/Reservation;JLjava/lang/String;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "optionId", "", "requiredGuests", "numAdditionalGuests", "getMaxGuestByOption", "(Ljava/lang/String;II)I", "maxAdditionalGuests", "getNumberOfAdditionalGuests", "(Ljava/lang/String;I)I", "sectionId", "", "isMultipleStepperOptionsSelected", "(Ljava/lang/String;)Z", "maxQuantity", "", "resetAllStepperQuantitiesFor", "(Ljava/lang/String;I)V", "decrementBy", "decrementSingleStepperOptionFor", CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID, "getMaxSumForOption", "(Ljava/lang/String;)I", "dynamicVariation", "getPartySizeMaxForPartyMixGroup", "(I)I", "swid", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/ContactInfo;", "createContactInfo", "(Ljava/lang/String;)Lcom/disney/wdpro/dinecheckin/services/checkin/model/ContactInfo;", "", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/QuestionnaireSelections;", "createSelections", "()Ljava/util/List;", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/Section;", "getDynamicSection", "(Ljava/lang/String;)Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/Section;", "shouldSendTextMessage", "()Z", "Lkotlin/Pair;", "getContactPhoneNumber", "()Lkotlin/Pair;", "clear", "()V", "copy", "copySession", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;)V", "Lgp/x;", "finderItem", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;", "locationSettingsResponse", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/SearchDiningReservationResponse;", "searchDiningReservationResponse", "Lcom/disney/wdpro/dinecheckin/model/QuestionnaireType;", "questionnaireType", "init", "(Lgp/x;Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;Lcom/disney/wdpro/dinecheckin/services/checkin/model/SearchDiningReservationResponse;Lcom/disney/wdpro/dinecheckin/model/QuestionnaireType;)V", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/PartyMixSelection;", "createPartyMixSelectionModel", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/PartyMixSelection;", "maxSum", "updateMaxQuantitiesFor", "(Ljava/lang/String;ILjava/lang/String;)V", "getSingleStepperSectionQuantitySum", "updateDependentStepperMaxQuantitiesFor", "(Ljava/lang/String;I)Z", "getMaxSumFor", "(Ljava/lang/String;Ljava/lang/String;)I", "getContactInlineMessage", "()Ljava/lang/String;", "getNotificationInlineMessage", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/SubmitCheckInRequest;", "buildSubmitCheckInRequest", "(Ljava/lang/String;)Lcom/disney/wdpro/dinecheckin/services/checkin/model/SubmitCheckInRequest;", "partySizeMaxVariation", "getPartySizeMax", "", "optionIds", "getQuantityForOptions", "(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/Integer;", "getOriginalPartySize", "()I", "getCurrentPartySize", "getFacilityId", "getFacilityName", "getFacilityLocationName", "gratuityLimitDependsOnPartySize", "getConfirmationId", "isPhoneIncluded", "hideWaitTimesInformation", "enablePartyNotification", "component1", "()Lcom/disney/wdpro/service/model/dining/DiningItem;", "component2", "()Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimesResponse;", "component3", "()Lcom/disney/wdpro/dinecheckin/services/walkup/model/LocationWaitTime;", "component4", "()Ljava/lang/Float;", "component5", "()Lcom/disney/wdpro/service/model/Profile;", "component6", "component7", "component8", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInFlowEntryPoint;", "component9", "component10", "()J", "component11", "()Lcom/disney/wdpro/dinecheckin/services/walkup/model/Reservation;", "component12", "component13", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimesResponse;Lcom/disney/wdpro/dinecheckin/services/walkup/model/LocationWaitTime;Ljava/lang/Float;Lcom/disney/wdpro/service/model/Profile;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInFlowEntryPoint;Ljava/lang/String;JLcom/disney/wdpro/dinecheckin/services/walkup/model/Reservation;JLjava/lang/String;)Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "getDiningItem", "setDiningItem", "(Lcom/disney/wdpro/service/model/dining/DiningItem;)V", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimesResponse;", "getWaitTimesResponse", "setWaitTimesResponse", "(Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimesResponse;)V", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/LocationWaitTime;", "getWaitTime", "setWaitTime", "(Lcom/disney/wdpro/dinecheckin/services/walkup/model/LocationWaitTime;)V", "Ljava/lang/Float;", "getWalkUpDistanceInMeters", "setWalkUpDistanceInMeters", "(Ljava/lang/Float;)V", "Lcom/disney/wdpro/service/model/Profile;", "getProfile", "setProfile", "(Lcom/disney/wdpro/service/model/Profile;)V", "Ljava/lang/String;", "getRequestId", "setRequestId", "(Ljava/lang/String;)V", "getMealPeriod", "setMealPeriod", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInFlowEntryPoint;", "getEntryPoint", "setEntryPoint", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInFlowEntryPoint;)V", "getConversationId", "setConversationId", "J", "getStartTimeForCheckInFlow", "setStartTimeForCheckInFlow", "(J)V", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/Reservation;", "getConflictingReservation", "setConflictingReservation", "(Lcom/disney/wdpro/dinecheckin/services/walkup/model/Reservation;)V", "getLastUserInteractionMillis", "setLastUserInteractionMillis", "getCompletionDeepLink", "setCompletionDeepLink", "Lgp/x;", "getFinderItem", "()Lgp/x;", "setFinderItem", "(Lgp/x;)V", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;", "getLocationSettingsResponse", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;", "setLocationSettingsResponse", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;)V", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/SearchDiningReservationResponse;", "getSearchDiningReservationResponse", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/SearchDiningReservationResponse;", "setSearchDiningReservationResponse", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/SearchDiningReservationResponse;)V", "Lcom/disney/wdpro/dinecheckin/model/QuestionnaireType;", "getQuestionnaireType", "()Lcom/disney/wdpro/dinecheckin/model/QuestionnaireType;", "setQuestionnaireType", "(Lcom/disney/wdpro/dinecheckin/model/QuestionnaireType;)V", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "dynamicSections", "Ljava/util/LinkedHashMap;", "getDynamicSections", "()Ljava/util/LinkedHashMap;", "setDynamicSections", "(Ljava/util/LinkedHashMap;)V", "Ljava/util/HashMap;", "Lcom/disney/wdpro/dinecheckin/model/SelectableOptionWrapper;", "Lkotlin/collections/HashMap;", "multipleSelectionOptions", "Ljava/util/HashMap;", "getMultipleSelectionOptions", "()Ljava/util/HashMap;", "setMultipleSelectionOptions", "(Ljava/util/HashMap;)V", "Lcom/disney/wdpro/dinecheckin/model/SingleSelectionWrapper;", "dropDownSelections", "getDropDownSelections", "setDropDownSelections", "Lcom/disney/wdpro/dinecheckin/model/StepperOptionsWrapper;", "stepperSelections", "getStepperSelections", "setStepperSelections", "", "Lcom/disney/wdpro/dinecheckin/model/QuestionnaireDependency;", "sectionDependencies", "Ljava/util/Map;", "getSectionDependencies", "()Ljava/util/Map;", "isTextMessageSelected", "Z", "setTextMessageSelected", "(Z)V", "isNotificationEnabledFlow", "setNotificationEnabledFlow", CheckInServiceConstantsKt.PROPERTY_PHONE_NUMBER, "getPhoneNumber", "setPhoneNumber", CheckInServiceConstantsKt.PROPERTY_FIRST_NAME, "getFirstName", "setFirstName", CheckInServiceConstantsKt.PROPERTY_LAST_NAME, "getLastName", "setLastName", "isInitialized", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/QuestionnaireSettings;", "getQuestionnaireSettings", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/QuestionnaireSettings;", "questionnaireSettings", "CREATOR", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInSession.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInSession.kt\ncom/disney/wdpro/dinecheckin/model/CheckInSession\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 ParcelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ParcelExtKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 7 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,737:1\n1#2:738\n1#2:850\n774#3:739\n865#3,2:740\n1056#3:742\n1563#3:743\n1634#3,3:744\n774#3:749\n865#3,2:750\n1869#3:752\n1869#3:753\n1761#3,3:754\n1870#3:757\n1870#3:758\n808#3,11:759\n1869#3:770\n1056#3:771\n1870#3:772\n774#3:773\n865#3,2:774\n1869#3:776\n1869#3,2:777\n1870#3:779\n3093#3,5:798\n1869#3,2:803\n1869#3,2:805\n3093#3,5:807\n3093#3,5:812\n1869#3,2:817\n774#3:819\n865#3,2:820\n1869#3,2:822\n1617#3,9:840\n1869#3:849\n1870#3:851\n1626#3:852\n1011#3,2:854\n774#3:856\n865#3,2:857\n3093#3,5:859\n3093#3,5:864\n37#4,2:747\n47#5,9:780\n47#5,9:789\n216#6:824\n126#6:832\n153#6,3:833\n217#6:836\n216#6,2:837\n216#6:839\n217#6:853\n536#7:825\n521#7,6:826\n*S KotlinDebug\n*F\n+ 1 CheckInSession.kt\ncom/disney/wdpro/dinecheckin/model/CheckInSession\n*L\n611#1:850\n160#1:739\n160#1:740,2\n161#1:742\n161#1:743\n161#1:744,3\n170#1:749\n170#1:750,2\n171#1:752\n173#1:753\n177#1:754,3\n173#1:757\n171#1:758\n193#1:759,11\n194#1:770\n195#1:771\n194#1:772\n205#1:773\n205#1:774,2\n206#1:776\n208#1:777,2\n206#1:779\n320#1:798,5\n346#1:803,2\n382#1:805,2\n432#1:807,5\n436#1:812,5\n439#1:817,2\n458#1:819\n458#1:820,2\n463#1:822,2\n611#1:840,9\n611#1:849\n611#1:851\n611#1:852\n624#1:854,2\n663#1:856\n663#1:857,2\n664#1:859,5\n670#1:864,5\n163#1:747,2\n253#1:780,9\n254#1:789,9\n571#1:824\n583#1:832\n583#1:833,3\n571#1:836\n589#1:837,2\n601#1:839\n601#1:853\n577#1:825\n577#1:826,6\n*E\n"})
public final /* data */ class CheckInSession implements KParcelable {

    @NotNull
    public static final String ACCESSIBILITY_SECTION_ID = "accessibilityOptions";

    @NotNull
    public static final String ALLERGY_SECTION_ID = "allergyOptions";

    @NotNull
    public static final String CONTACT_SECTION_ID = "contact";

    @NotNull
    public static final String CONVERSATION_ID_PREFIX = "wmdx";

    @NotNull
    public static final String EMPTY_PHONE_NUMBER = "";
    public static final int GRATUITY_ALWAYS_APPLIES_VALUE = 0;

    @NotNull
    public static final String NOTIFICATION_SECTION_ID = "notification";
    public static final long NOT_VALUE_SET = -1;
    public static final int PARTY_MIX_MAX_VALUE_VARIATION_DEFAULT = -1;

    @NotNull
    public static final String PARTY_MIX_OPTION_ADULTS = "Adults";

    @NotNull
    public static final String PARTY_MIX_OPTION_CHILDREN = "Children";

    @NotNull
    public static final String PARTY_MIX_OPTION_INFANTS = "Infants";

    @NotNull
    public static final String PARTY_MIX_SECTION_ID = "partyMix";
    public static final int PARTY_MIX_VARIATION_DEFAULT = 0;

    @NotNull
    public static final String SEATING_OPTIONS_SECTION_ID = "seatingOptions";

    @NotNull
    public static final String STANDALONE_SECTION_ID = "standAloneMessage";

    @NotNull
    public static final String STANDALONE_SECTION_TYPE = "standaloneMessageSection";

    @Nullable
    private String completionDeepLink;

    @Nullable
    private Reservation conflictingReservation;

    @NotNull
    private String conversationId;

    @Nullable
    private DiningItem diningItem;

    @NotNull
    private HashMap<String, SingleSelectionWrapper> dropDownSelections;

    @NotNull
    private LinkedHashMap<String, Section> dynamicSections;

    @NotNull
    private CheckInFlowEntryPoint entryPoint;
    public x finderItem;

    @NotNull
    private String firstName;
    private boolean isNotificationEnabledFlow;
    private boolean isTextMessageSelected;

    @NotNull
    private String lastName;
    private long lastUserInteractionMillis;
    public LocationSettingsResponse locationSettingsResponse;

    @NotNull
    private String mealPeriod;

    @NotNull
    private HashMap<String, HashMap<String, SelectableOptionWrapper>> multipleSelectionOptions;

    @NotNull
    private String phoneNumber;

    @Nullable
    private Profile profile;

    @NotNull
    private QuestionnaireType questionnaireType;

    @NotNull
    private String requestId;

    @Nullable
    private SearchDiningReservationResponse searchDiningReservationResponse;

    @NotNull
    private final Map<String, List<QuestionnaireDependency>> sectionDependencies;
    private long startTimeForCheckInFlow;

    @NotNull
    private HashMap<String, StepperOptionsWrapper> stepperSelections;

    @Nullable
    private LocationWaitTime waitTime;

    @Nullable
    private WaitTimesResponse waitTimesResponse;

    @Nullable
    private Float walkUpDistanceInMeters;

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.model.CheckInSession$CREATOR, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/disney/wdpro/dinecheckin/model/CheckInSession$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "EMPTY_PHONE_NUMBER", "", "CONVERSATION_ID_PREFIX", "PARTY_MIX_SECTION_ID", "STANDALONE_SECTION_ID", "STANDALONE_SECTION_TYPE", "PARTY_MIX_OPTION_ADULTS", "PARTY_MIX_OPTION_CHILDREN", "PARTY_MIX_OPTION_INFANTS", "SEATING_OPTIONS_SECTION_ID", "ACCESSIBILITY_SECTION_ID", "CONTACT_SECTION_ID", "NOTIFICATION_SECTION_ID", "ALLERGY_SECTION_ID", "NOT_VALUE_SET", "", "GRATUITY_ALWAYS_APPLIES_VALUE", "PARTY_MIX_MAX_VALUE_VARIATION_DEFAULT", "PARTY_MIX_VARIATION_DEFAULT", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<CheckInSession> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public CheckInSession createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CheckInSession(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public CheckInSession[] newArray(int size) {
            return new CheckInSession[size];
        }
    }

    public CheckInSession() throws IllegalStateException {
        this(null, null, null, null, null, null, null, null, null, 0L, null, 0L, null, 8191, null);
    }

    private final ContactInfo createContactInfo(String swid) {
        Pair<String, String> contactPhoneNumber = getContactPhoneNumber();
        if (this.questionnaireType == QuestionnaireType.CHECK_IN) {
            return new ContactInfo((String) contactPhoneNumber.getFirst(), (String) contactPhoneNumber.getSecond(), swid, Boolean.valueOf(this.phoneNumber.length() > 0), Boolean.valueOf(shouldSendTextMessage()), null, null, 96, null);
        }
        return new ContactInfo((String) contactPhoneNumber.getFirst(), (String) contactPhoneNumber.getSecond(), swid, Boolean.valueOf(this.phoneNumber.length() > 0), Boolean.valueOf(shouldSendTextMessage()), this.firstName, this.lastName);
    }

    private final List<QuestionnaireSelections> createSelections() {
        Section dynamicSection;
        String sectionName;
        String sectionName2;
        String sectionName3;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, HashMap<String, SelectableOptionWrapper>> entry : this.multipleSelectionOptions.entrySet()) {
            String key = entry.getKey();
            HashMap<String, SelectableOptionWrapper> value = entry.getValue();
            Section dynamicSection2 = getDynamicSection(key);
            if (dynamicSection2 != null) {
                MultipleSelectionSection multipleSelectionSection = dynamicSection2 instanceof MultipleSelectionSection ? (MultipleSelectionSection) dynamicSection2 : null;
                if (multipleSelectionSection == null || (sectionName3 = multipleSelectionSection.getSectionName()) == null) {
                    MultipleSelectionWithFooterSection multipleSelectionWithFooterSection = dynamicSection2 instanceof MultipleSelectionWithFooterSection ? (MultipleSelectionWithFooterSection) dynamicSection2 : null;
                    if (multipleSelectionWithFooterSection != null) {
                        sectionName3 = multipleSelectionWithFooterSection.getSectionName();
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, SelectableOptionWrapper> entry2 : value.entrySet()) {
                    if (entry2.getValue().getIsSelected()) {
                        linkedHashMap.put(entry2.getKey(), entry2.getValue());
                    }
                }
                if (!linkedHashMap.isEmpty()) {
                    String id = dynamicSection2.getId();
                    ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
                    Iterator it = linkedHashMap.entrySet().iterator();
                    while (it.hasNext()) {
                        arrayList2.add(new Selection((String) ((Map.Entry) it.next()).getKey(), null, 2, null));
                    }
                    arrayList.add(new QuestionnaireSelections(id, sectionName3, arrayList2));
                }
            }
        }
        for (Map.Entry<String, SingleSelectionWrapper> entry3 : this.dropDownSelections.entrySet()) {
            String key2 = entry3.getKey();
            SingleSelectionWrapper value2 = entry3.getValue();
            Section dynamicSection3 = getDynamicSection(key2);
            if (dynamicSection3 != null) {
                DropDownMenuSection dropDownMenuSection = dynamicSection3 instanceof DropDownMenuSection ? (DropDownMenuSection) dynamicSection3 : null;
                if (dropDownMenuSection != null && (sectionName2 = dropDownMenuSection.getSectionName()) != null) {
                    arrayList.add(new QuestionnaireSelections(dynamicSection3.getId(), sectionName2, CollectionsKt.listOf(new Selection(value2.getSelectedId(), null, 2, null))));
                }
            }
        }
        for (Map.Entry<String, StepperOptionsWrapper> entry4 : this.stepperSelections.entrySet()) {
            String key3 = entry4.getKey();
            StepperOptionsWrapper value3 = entry4.getValue();
            if (!Intrinsics.areEqual(key3, "partyMix") && (dynamicSection = getDynamicSection(key3)) != null) {
                if (dynamicSection instanceof SingleStepperSection) {
                    sectionName = ((SingleStepperSection) dynamicSection).getSectionName();
                } else if (dynamicSection instanceof NestedSingleStepperSection) {
                    sectionName = dynamicSection.getId();
                } else if (dynamicSection instanceof ParentSingleStepperSection) {
                    sectionName = ((ParentSingleStepperSection) dynamicSection).getSectionName();
                }
                Collection<StepperOptionWrapper> collectionValues = value3.getOptions().values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                ArrayList arrayList3 = new ArrayList();
                for (StepperOptionWrapper stepperOptionWrapper : collectionValues) {
                    Selection selection = stepperOptionWrapper.getQuantity() > 0 ? new Selection(stepperOptionWrapper.getOption().getValue(), Integer.valueOf(stepperOptionWrapper.getQuantity())) : null;
                    if (selection != null) {
                        arrayList3.add(selection);
                    }
                }
                if (!arrayList3.isEmpty()) {
                    arrayList.add(new QuestionnaireSelections(dynamicSection.getId(), sectionName, arrayList3));
                }
            }
        }
        if (arrayList.size() > 1) {
            CollectionsKt.sortWith(arrayList, new Comparator() { // from class: com.disney.wdpro.dinecheckin.model.CheckInSession$createSelections$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    Section section = this.this$0.getDynamicSections().get(((QuestionnaireSelections) t).getSection());
                    Integer numValueOf = section != null ? Integer.valueOf(section.getOrder()) : null;
                    Section section2 = this.this$0.getDynamicSections().get(((QuestionnaireSelections) t2).getSection());
                    return ComparisonsKt.compareValues(numValueOf, section2 != null ? Integer.valueOf(section2.getOrder()) : null);
                }
            });
        }
        return arrayList;
    }

    private final void decrementSingleStepperOptionFor(String sectionId, int decrementBy) {
        LinkedHashMap<String, StepperOptionWrapper> options;
        Collection<StepperOptionWrapper> collectionValues;
        Object next;
        StepperOptionsWrapper stepperOptionsWrapper = this.stepperSelections.get(sectionId);
        if (stepperOptionsWrapper == null || (options = stepperOptionsWrapper.getOptions()) == null || (collectionValues = options.values()) == null) {
            return;
        }
        Iterator<T> it = collectionValues.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((StepperOptionWrapper) next).getQuantity() <= 0);
        StepperOptionWrapper stepperOptionWrapper = (StepperOptionWrapper) next;
        if (stepperOptionWrapper != null) {
            stepperOptionWrapper.setQuantity(stepperOptionWrapper.getQuantity() - decrementBy);
        }
    }

    private final Pair<String, String> getContactPhoneNumber() {
        boolean zShouldSendTextMessage = shouldSendTextMessage();
        return new Pair<>(zShouldSendTextMessage ? StringExtKt.ifNullOrEmptyUse(PhoneNumberUtils.stripSeparators(this.phoneNumber), "") : "", zShouldSendTextMessage ? StringExtKt.ifNullOrEmptyUse(this.phoneNumber, "") : "");
    }

    private final Section getDynamicSection(String sectionId) {
        return this.dynamicSections.get(sectionId);
    }

    private final int getMaxGuestByOption(String optionId, int requiredGuests, int numAdditionalGuests) {
        return requiredGuests + Integer.min(numAdditionalGuests, getNumberOfAdditionalGuests(optionId, numAdditionalGuests));
    }

    public static /* synthetic */ int getMaxSumFor$default(CheckInSession checkInSession, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return checkInSession.getMaxSumFor(str, str2);
    }

    private final int getMaxSumForOption(String id) {
        int iHashCode = id.hashCode();
        if (iHashCode != -685303123) {
            if (iHashCode != 1724170783) {
                if (iHashCode == 1956839961 && id.equals("Adults")) {
                    Integer partyMixAdultVariation = getLocationSettingsResponse().getPartyMixAdultVariation();
                    return getPartySizeMaxForPartyMixGroup(partyMixAdultVariation != null ? partyMixAdultVariation.intValue() : -1);
                }
            } else if (id.equals("Children")) {
                Integer partyMixChildVariation = getLocationSettingsResponse().getPartyMixChildVariation();
                return getPartySizeMaxForPartyMixGroup(partyMixChildVariation != null ? partyMixChildVariation.intValue() : -1);
            }
        } else if (id.equals("Infants")) {
            Integer partyMixInfantVariation = getLocationSettingsResponse().getPartyMixInfantVariation();
            return getPartySizeMaxForPartyMixGroup(partyMixInfantVariation != null ? partyMixInfantVariation.intValue() : -1);
        }
        return getPartySizeMax$default(this, 0, 1, null);
    }

    private final int getNumberOfAdditionalGuests(String optionId, int maxAdditionalGuests) {
        Integer partyMixInfantVariation;
        Integer partyMixChildVariation;
        Integer partyMixAdultVariation;
        int iIntValue = 0;
        if (optionId != null) {
            int iHashCode = optionId.hashCode();
            if (iHashCode != -685303123) {
                if (iHashCode != 1724170783) {
                    if (iHashCode == 1956839961 && optionId.equals("Adults") && (partyMixAdultVariation = getLocationSettingsResponse().getPartyMixAdultVariation()) != null) {
                        iIntValue = partyMixAdultVariation.intValue();
                    }
                } else if (optionId.equals("Children") && (partyMixChildVariation = getLocationSettingsResponse().getPartyMixChildVariation()) != null) {
                    iIntValue = partyMixChildVariation.intValue();
                }
            } else if (optionId.equals("Infants") && (partyMixInfantVariation = getLocationSettingsResponse().getPartyMixInfantVariation()) != null) {
                iIntValue = partyMixInfantVariation.intValue();
            }
        }
        return iIntValue <= -1 ? maxAdditionalGuests : iIntValue;
    }

    public static /* synthetic */ int getPartySizeMax$default(CheckInSession checkInSession, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = checkInSession.getQuestionnaireSettings().getPartySizeVariationQuestionnaireMax();
        }
        return checkInSession.getPartySizeMax(i);
    }

    private final int getPartySizeMaxForPartyMixGroup(int dynamicVariation) {
        return dynamicVariation <= -1 ? getPartySizeMax$default(this, 0, 1, null) : getPartySizeMax(dynamicVariation);
    }

    private final boolean isMultipleStepperOptionsSelected(String sectionId) {
        Integer numValueOf;
        LinkedHashMap<String, StepperOptionWrapper> options;
        Collection<StepperOptionWrapper> collectionValues;
        StepperOptionsWrapper stepperOptionsWrapper = this.stepperSelections.get(sectionId);
        if (stepperOptionsWrapper == null || (options = stepperOptionsWrapper.getOptions()) == null || (collectionValues = options.values()) == null) {
            numValueOf = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                if (((StepperOptionWrapper) obj).getQuantity() > 0) {
                    arrayList.add(obj);
                }
            }
            numValueOf = Integer.valueOf(arrayList.size());
        }
        return numValueOf != null && numValueOf.intValue() > 1;
    }

    private final void resetAllStepperQuantitiesFor(String sectionId, int maxQuantity) {
        LinkedHashMap<String, StepperOptionWrapper> options;
        Collection<StepperOptionWrapper> collectionValues;
        StepperOptionsWrapper stepperOptionsWrapper = this.stepperSelections.get(sectionId);
        if (stepperOptionsWrapper == null || (options = stepperOptionsWrapper.getOptions()) == null || (collectionValues = options.values()) == null) {
            return;
        }
        for (StepperOptionWrapper stepperOptionWrapper : collectionValues) {
            stepperOptionWrapper.setQuantity(0);
            stepperOptionWrapper.setMaxQuantity(maxQuantity);
        }
    }

    private final boolean shouldSendTextMessage() {
        return this.phoneNumber.length() > 0;
    }

    public static /* synthetic */ void updateMaxQuantitiesFor$default(CheckInSession checkInSession, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        checkInSession.updateMaxQuantitiesFor(str, i, str2);
    }

    @NotNull
    public final SubmitCheckInRequest buildSubmitCheckInRequest(@NotNull String swid) {
        String facilityId;
        Intrinsics.checkNotNullParameter(swid, "swid");
        if (this.questionnaireType == QuestionnaireType.WALK_UP) {
            facilityId = getFinderItem().getId();
        } else {
            DiningItem diningItem = this.diningItem;
            facilityId = diningItem != null ? diningItem.getFacilityId() : null;
            if (facilityId == null) {
                facilityId = "";
            }
        }
        String str = facilityId;
        Intrinsics.checkNotNull(str);
        DiningItem diningItem2 = this.diningItem;
        String confirmationNumber = diningItem2 != null ? diningItem2.getConfirmationNumber() : null;
        PartyMixSelection partyMixSelectionCreatePartyMixSelectionModel = createPartyMixSelectionModel();
        List<QuestionnaireSelections> listCreateSelections = createSelections();
        ContactInfo contactInfoCreateContactInfo = createContactInfo(swid);
        CheckInFlowEntryPoint checkInFlowEntryPoint = this.entryPoint;
        String str2 = this.requestId;
        Reservation reservation = this.conflictingReservation;
        return new SubmitCheckInRequest(str, confirmationNumber, partyMixSelectionCreatePartyMixSelectionModel, listCreateSelections, contactInfoCreateContactInfo, checkInFlowEntryPoint, str2, reservation != null ? reservation.getConfirmationNumber() : null);
    }

    public final void clear() {
        this.diningItem = null;
        this.waitTimesResponse = null;
        this.waitTime = null;
        this.walkUpDistanceInMeters = null;
        this.profile = null;
        this.requestId = "";
        this.mealPeriod = "";
        this.entryPoint = CheckInFlowEntryPoint.MOBILE_APP;
        this.conversationId = "";
        this.startTimeForCheckInFlow = -1L;
        this.conflictingReservation = null;
        this.lastUserInteractionMillis = -1L;
        this.completionDeepLink = null;
        this.dynamicSections = new LinkedHashMap<>();
        this.multipleSelectionOptions = new HashMap<>();
        this.dropDownSelections = new HashMap<>();
        this.stepperSelections = new HashMap<>();
        this.firstName = "";
        this.lastName = "";
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DiningItem getDiningItem() {
        return this.diningItem;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getStartTimeForCheckInFlow() {
        return this.startTimeForCheckInFlow;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Reservation getConflictingReservation() {
        return this.conflictingReservation;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final long getLastUserInteractionMillis() {
        return this.lastUserInteractionMillis;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getCompletionDeepLink() {
        return this.completionDeepLink;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WaitTimesResponse getWaitTimesResponse() {
        return this.waitTimesResponse;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocationWaitTime getWaitTime() {
        return this.waitTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getWalkUpDistanceInMeters() {
        return this.walkUpDistanceInMeters;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Profile getProfile() {
        return this.profile;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMealPeriod() {
        return this.mealPeriod;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CheckInFlowEntryPoint getEntryPoint() {
        return this.entryPoint;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    @NotNull
    public final CheckInSession copy(@Nullable DiningItem diningItem, @Nullable WaitTimesResponse waitTimesResponse, @Nullable LocationWaitTime waitTime, @Nullable Float walkUpDistanceInMeters, @Nullable Profile profile, @NotNull String requestId, @NotNull String mealPeriod, @NotNull CheckInFlowEntryPoint entryPoint, @NotNull String conversationId, long startTimeForCheckInFlow, @Nullable Reservation conflictingReservation, long lastUserInteractionMillis, @Nullable String completionDeepLink) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(mealPeriod, "mealPeriod");
        Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
        Intrinsics.checkNotNullParameter(conversationId, EventConstantsKt.CHECK_IN_CONVERSATION);
        return new CheckInSession(diningItem, waitTimesResponse, waitTime, walkUpDistanceInMeters, profile, requestId, mealPeriod, entryPoint, conversationId, startTimeForCheckInFlow, conflictingReservation, lastUserInteractionMillis, completionDeepLink);
    }

    public final void copySession(@NotNull CheckInSession copy) {
        Intrinsics.checkNotNullParameter(copy, "copy");
        init(copy.getFinderItem(), copy.getLocationSettingsResponse(), copy.searchDiningReservationResponse, copy.questionnaireType);
        this.diningItem = copy.diningItem;
        this.waitTimesResponse = copy.waitTimesResponse;
        this.waitTime = copy.waitTime;
        this.walkUpDistanceInMeters = copy.walkUpDistanceInMeters;
        this.profile = copy.profile;
        this.requestId = copy.requestId;
        this.mealPeriod = copy.mealPeriod;
        this.entryPoint = copy.entryPoint;
        this.conversationId = copy.conversationId;
        this.startTimeForCheckInFlow = copy.startTimeForCheckInFlow;
        this.conflictingReservation = copy.conflictingReservation;
        this.lastUserInteractionMillis = copy.lastUserInteractionMillis;
        this.completionDeepLink = copy.completionDeepLink;
        this.isTextMessageSelected = copy.isTextMessageSelected;
        this.isNotificationEnabledFlow = copy.isNotificationEnabledFlow;
        this.phoneNumber = copy.phoneNumber;
        this.firstName = copy.firstName;
        this.lastName = copy.lastName;
        this.multipleSelectionOptions = copy.multipleSelectionOptions;
        this.dropDownSelections = copy.dropDownSelections;
        this.stepperSelections = copy.stepperSelections;
    }

    @NotNull
    public final PartyMixSelection createPartyMixSelectionModel() {
        int quantity;
        StepperOptionWrapper stepperOptionWrapper;
        LinkedHashMap<String, StepperOptionWrapper> options;
        StepperOptionWrapper stepperOptionWrapper2;
        LinkedHashMap<String, StepperOptionWrapper> options2;
        StepperOptionWrapper stepperOptionWrapper3;
        StepperOptionWrapper stepperOptionWrapper4;
        StepperOptionsWrapper stepperOptionsWrapper = this.stepperSelections.get("partyMix");
        LinkedHashMap<String, StepperOptionWrapper> options3 = stepperOptionsWrapper != null ? stepperOptionsWrapper.getOptions() : null;
        int quantity2 = 0;
        if (options3 == null || (stepperOptionWrapper4 = options3.get("Adults")) == null) {
            quantity = (options3 == null || (stepperOptionWrapper = options3.get(CheckInStepperKeysKt.GUESTS)) == null) ? 0 : stepperOptionWrapper.getQuantity();
        } else {
            quantity = stepperOptionWrapper4.getQuantity();
        }
        StepperOptionsWrapper stepperOptionsWrapper2 = this.stepperSelections.get("partyMix");
        int quantity3 = (stepperOptionsWrapper2 == null || (options2 = stepperOptionsWrapper2.getOptions()) == null || (stepperOptionWrapper3 = options2.get("Children")) == null) ? 0 : stepperOptionWrapper3.getQuantity();
        StepperOptionsWrapper stepperOptionsWrapper3 = this.stepperSelections.get("partyMix");
        if (stepperOptionsWrapper3 != null && (options = stepperOptionsWrapper3.getOptions()) != null && (stepperOptionWrapper2 = options.get("Infants")) != null) {
            quantity2 = stepperOptionWrapper2.getQuantity();
        }
        return new PartyMixSelection(quantity, quantity3, quantity2);
    }

    public final boolean enablePartyNotification() {
        return getLocationSettingsResponse().getWalkupSettings().getEnablePartyNotification();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckInSession)) {
            return false;
        }
        CheckInSession checkInSession = (CheckInSession) other;
        return Intrinsics.areEqual(this.diningItem, checkInSession.diningItem) && Intrinsics.areEqual(this.waitTimesResponse, checkInSession.waitTimesResponse) && Intrinsics.areEqual(this.waitTime, checkInSession.waitTime) && Intrinsics.areEqual(this.walkUpDistanceInMeters, checkInSession.walkUpDistanceInMeters) && Intrinsics.areEqual(this.profile, checkInSession.profile) && Intrinsics.areEqual(this.requestId, checkInSession.requestId) && Intrinsics.areEqual(this.mealPeriod, checkInSession.mealPeriod) && this.entryPoint == checkInSession.entryPoint && Intrinsics.areEqual(this.conversationId, checkInSession.conversationId) && this.startTimeForCheckInFlow == checkInSession.startTimeForCheckInFlow && Intrinsics.areEqual(this.conflictingReservation, checkInSession.conflictingReservation) && this.lastUserInteractionMillis == checkInSession.lastUserInteractionMillis && Intrinsics.areEqual(this.completionDeepLink, checkInSession.completionDeepLink);
    }

    @Nullable
    public final String getCompletionDeepLink() {
        return this.completionDeepLink;
    }

    @NotNull
    public final String getConfirmationId() {
        DiningItem diningItem = this.diningItem;
        String confirmationNumber = diningItem != null ? diningItem.getConfirmationNumber() : null;
        return confirmationNumber == null ? "" : confirmationNumber;
    }

    @Nullable
    public final Reservation getConflictingReservation() {
        return this.conflictingReservation;
    }

    @Nullable
    public final String getContactInlineMessage() {
        DynamicContent dynamicContent = getLocationSettingsResponse().getDynamicContent();
        if (dynamicContent != null) {
            return dynamicContent.getContactInlineMessage();
        }
        return null;
    }

    @NotNull
    public final String getConversationId() {
        return this.conversationId;
    }

    public final int getCurrentPartySize() {
        LinkedHashMap<String, StepperOptionWrapper> options;
        Collection<StepperOptionWrapper> collectionValues;
        StepperOptionsWrapper stepperOptionsWrapper = this.stepperSelections.get("partyMix");
        int quantity = 0;
        if (stepperOptionsWrapper != null && (options = stepperOptionsWrapper.getOptions()) != null && (collectionValues = options.values()) != null) {
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                quantity += ((StepperOptionWrapper) it.next()).getQuantity();
            }
        }
        return quantity;
    }

    @Nullable
    public final DiningItem getDiningItem() {
        return this.diningItem;
    }

    @NotNull
    public final HashMap<String, SingleSelectionWrapper> getDropDownSelections() {
        return this.dropDownSelections;
    }

    @NotNull
    public final LinkedHashMap<String, Section> getDynamicSections() {
        return this.dynamicSections;
    }

    @NotNull
    public final CheckInFlowEntryPoint getEntryPoint() {
        return this.entryPoint;
    }

    @NotNull
    public final String getFacilityId() {
        String id = getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        return id;
    }

    @NotNull
    public final String getFacilityLocationName() {
        return FinderExtKt.getAncestorLandAndPark(getFinderItem());
    }

    @NotNull
    public final String getFacilityName() {
        String name = getFinderItem().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @NotNull
    public final x getFinderItem() {
        x xVar = this.finderItem;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("finderItem");
        return null;
    }

    @NotNull
    public final String getFirstName() {
        return this.firstName;
    }

    @NotNull
    public final String getLastName() {
        return this.lastName;
    }

    public final long getLastUserInteractionMillis() {
        return this.lastUserInteractionMillis;
    }

    @NotNull
    public final LocationSettingsResponse getLocationSettingsResponse() {
        LocationSettingsResponse locationSettingsResponse = this.locationSettingsResponse;
        if (locationSettingsResponse != null) {
            return locationSettingsResponse;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationSettingsResponse");
        return null;
    }

    public final int getMaxSumFor(@NotNull String sectionId, @Nullable String optionId) {
        Integer quantityForOptions;
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        int iHashCode = sectionId.hashCode();
        if (iHashCode == -1104998367) {
            if (sectionId.equals(SEATING_OPTIONS_SECTION_ID) && (quantityForOptions = getQuantityForOptions("partyMix", "Children", "Infants", CheckInStepperKeysKt.GUESTS)) != null) {
                return quantityForOptions.intValue();
            }
            return 0;
        }
        if (iHashCode != 1189306774) {
            if (iHashCode == 1417931120 && sectionId.equals(ACCESSIBILITY_SECTION_ID)) {
                return getCurrentPartySize();
            }
        } else if (sectionId.equals("partyMix")) {
            return (this.questionnaireType != QuestionnaireType.CHECK_IN || optionId == null) ? getPartySizeMax$default(this, 0, 1, null) : getMaxSumForOption(optionId);
        }
        return 0;
    }

    @NotNull
    public final String getMealPeriod() {
        return this.mealPeriod;
    }

    @NotNull
    public final HashMap<String, HashMap<String, SelectableOptionWrapper>> getMultipleSelectionOptions() {
        return this.multipleSelectionOptions;
    }

    @Nullable
    public final String getNotificationInlineMessage() {
        DynamicContent dynamicContent = getLocationSettingsResponse().getDynamicContent();
        if (dynamicContent != null) {
            return dynamicContent.getNotificationInlineMessage();
        }
        return null;
    }

    public final int getOriginalPartySize() {
        PartyMix partyMix;
        SearchDiningReservationDetails reservationDetails;
        SearchDiningReservationResponse searchDiningReservationResponse = this.searchDiningReservationResponse;
        if (searchDiningReservationResponse != null && (reservationDetails = searchDiningReservationResponse.getReservationDetails()) != null) {
            return reservationDetails.getPartySize();
        }
        DiningItem diningItem = this.diningItem;
        if (diningItem == null || (partyMix = diningItem.getPartyMix()) == null) {
            return -1;
        }
        return partyMix.getNumberOfGuests();
    }

    public final int getPartySizeMax(int partySizeMaxVariation) {
        int numberOfGuests;
        PartyMix partyMix;
        SearchDiningReservationDetails reservationDetails;
        if (this.questionnaireType != QuestionnaireType.CHECK_IN) {
            return getQuestionnaireSettings().getMaxPartySizeLimit();
        }
        SearchDiningReservationResponse searchDiningReservationResponse = this.searchDiningReservationResponse;
        if (searchDiningReservationResponse == null || (reservationDetails = searchDiningReservationResponse.getReservationDetails()) == null) {
            DiningItem diningItem = this.diningItem;
            numberOfGuests = (diningItem == null || (partyMix = diningItem.getPartyMix()) == null) ? 10 : partyMix.getNumberOfGuests();
        } else {
            numberOfGuests = reservationDetails.getPartySize();
        }
        return Math.min(getQuestionnaireSettings().getMaxPartySizeLimitCheckIns(), partySizeMaxVariation + numberOfGuests);
    }

    @NotNull
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    @Nullable
    public final Profile getProfile() {
        return this.profile;
    }

    @Nullable
    public final Integer getQuantityForOptions(@NotNull String sectionId, @NotNull String... optionIds) {
        LinkedHashMap<String, StepperOptionWrapper> options;
        Collection<StepperOptionWrapper> collectionValues;
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        Intrinsics.checkNotNullParameter(optionIds, "optionIds");
        StepperOptionsWrapper stepperOptionsWrapper = this.stepperSelections.get(sectionId);
        if (stepperOptionsWrapper == null || (options = stepperOptionsWrapper.getOptions()) == null || (collectionValues = options.values()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (ArraysKt.contains(optionIds, ((StepperOptionWrapper) obj).getOption().getValue())) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        int quantity = 0;
        while (it.hasNext()) {
            quantity += ((StepperOptionWrapper) it.next()).getQuantity();
        }
        return Integer.valueOf(quantity);
    }

    @NotNull
    public final QuestionnaireSettings getQuestionnaireSettings() {
        return this.questionnaireType == QuestionnaireType.CHECK_IN ? getLocationSettingsResponse().getCheckinSettings().getQuestionnaireSettings() : getLocationSettingsResponse().getWalkupSettings().getQuestionnaireSettings();
    }

    @NotNull
    public final QuestionnaireType getQuestionnaireType() {
        return this.questionnaireType;
    }

    @NotNull
    public final String getRequestId() {
        return this.requestId;
    }

    @Nullable
    public final SearchDiningReservationResponse getSearchDiningReservationResponse() {
        return this.searchDiningReservationResponse;
    }

    @NotNull
    public final Map<String, List<QuestionnaireDependency>> getSectionDependencies() {
        return this.sectionDependencies;
    }

    public final int getSingleStepperSectionQuantitySum(@NotNull String sectionId) {
        LinkedHashMap<String, StepperOptionWrapper> options;
        Collection<StepperOptionWrapper> collectionValues;
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        StepperOptionsWrapper stepperOptionsWrapper = this.stepperSelections.get(sectionId);
        int quantity = 0;
        if (stepperOptionsWrapper != null && (options = stepperOptionsWrapper.getOptions()) != null && (collectionValues = options.values()) != null) {
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                quantity += ((StepperOptionWrapper) it.next()).getQuantity();
            }
        }
        return quantity;
    }

    public final long getStartTimeForCheckInFlow() {
        return this.startTimeForCheckInFlow;
    }

    @NotNull
    public final HashMap<String, StepperOptionsWrapper> getStepperSelections() {
        return this.stepperSelections;
    }

    @Nullable
    public final LocationWaitTime getWaitTime() {
        return this.waitTime;
    }

    @Nullable
    public final WaitTimesResponse getWaitTimesResponse() {
        return this.waitTimesResponse;
    }

    @Nullable
    public final Float getWalkUpDistanceInMeters() {
        return this.walkUpDistanceInMeters;
    }

    public final boolean gratuityLimitDependsOnPartySize() {
        return getQuestionnaireSettings().getGratuityLimit() > 0;
    }

    public int hashCode() {
        DiningItem diningItem = this.diningItem;
        int iHashCode = (diningItem == null ? 0 : diningItem.hashCode()) * 31;
        WaitTimesResponse waitTimesResponse = this.waitTimesResponse;
        int iHashCode2 = (iHashCode + (waitTimesResponse == null ? 0 : waitTimesResponse.hashCode())) * 31;
        LocationWaitTime locationWaitTime = this.waitTime;
        int iHashCode3 = (iHashCode2 + (locationWaitTime == null ? 0 : locationWaitTime.hashCode())) * 31;
        Float f = this.walkUpDistanceInMeters;
        int iHashCode4 = (iHashCode3 + (f == null ? 0 : f.hashCode())) * 31;
        Profile profile = this.profile;
        int iHashCode5 = (((((((((((iHashCode4 + (profile == null ? 0 : profile.hashCode())) * 31) + this.requestId.hashCode()) * 31) + this.mealPeriod.hashCode()) * 31) + this.entryPoint.hashCode()) * 31) + this.conversationId.hashCode()) * 31) + Long.hashCode(this.startTimeForCheckInFlow)) * 31;
        Reservation reservation = this.conflictingReservation;
        int iHashCode6 = (((iHashCode5 + (reservation == null ? 0 : reservation.hashCode())) * 31) + Long.hashCode(this.lastUserInteractionMillis)) * 31;
        String str = this.completionDeepLink;
        return iHashCode6 + (str != null ? str.hashCode() : 0);
    }

    public final boolean hideWaitTimesInformation() {
        return getLocationSettingsResponse().getWalkupSettings().getSuppressWaitTimes();
    }

    /* JADX WARN: Code duplicated, block: B:95:0x01de  */
    public final void init(@NotNull x finderItem, @NotNull LocationSettingsResponse locationSettingsResponse, @Nullable SearchDiningReservationResponse searchDiningReservationResponse, @NotNull QuestionnaireType questionnaireType) {
        Integer order;
        boolean z;
        SearchDiningReservationDetails reservationDetails;
        List<Allergy> allergies;
        PersonName name;
        p lastName;
        PersonName name2;
        p firstName;
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        Intrinsics.checkNotNullParameter(locationSettingsResponse, "locationSettingsResponse");
        Intrinsics.checkNotNullParameter(questionnaireType, "questionnaireType");
        if (this.finderItem == null) {
            setFinderItem(finderItem);
        }
        if (this.locationSettingsResponse == null) {
            setLocationSettingsResponse(locationSettingsResponse);
        }
        this.searchDiningReservationResponse = searchDiningReservationResponse;
        this.questionnaireType = questionnaireType;
        Profile profile = this.profile;
        DefaultConstructorMarker defaultConstructorMarker = null;
        String str = (profile == null || (name2 = profile.getName()) == null || (firstName = name2.getFirstName()) == null) ? null : (String) firstName.c();
        if (str == null) {
            str = "";
        }
        this.firstName = str;
        Profile profile2 = this.profile;
        String str2 = (profile2 == null || (name = profile2.getName()) == null || (lastName = name.getLastName()) == null) ? null : (String) lastName.c();
        this.lastName = str2 != null ? str2 : "";
        QuestionnaireComponents components = getQuestionnaireSettings().getComponents();
        ArrayList arrayList = new ArrayList();
        List<SingleStepperSection> singleStepperSection = components.getSingleStepperSection();
        if (singleStepperSection != null) {
            arrayList.addAll(singleStepperSection);
        }
        List<MultipleSelectionSection> multipleSelection = components.getMultipleSelection();
        if (multipleSelection != null) {
            arrayList.addAll(multipleSelection);
        }
        List<MultipleSelectionWithFooterSection> multipleSelectionWithFooter = components.getMultipleSelectionWithFooter();
        if (multipleSelectionWithFooter != null) {
            arrayList.addAll(multipleSelectionWithFooter);
        }
        List<DropDownMenuSection> dropDownMenu = components.getDropDownMenu();
        if (dropDownMenu != null) {
            arrayList.addAll(dropDownMenu);
        }
        List<ParentSingleStepperSection> parentSingleStepperSection = components.getParentSingleStepperSection();
        if (parentSingleStepperSection != null) {
            arrayList.addAll(parentSingleStepperSection);
        }
        List<StandaloneMessageSection> standaloneMessageSection = components.getStandaloneMessageSection();
        if (standaloneMessageSection != null) {
            arrayList.addAll(standaloneMessageSection);
        }
        List<NestedSingleStepperSection> nestedSingleStepperSection = components.getNestedSingleStepperSection();
        if (nestedSingleStepperSection != null) {
            arrayList.addAll(nestedSingleStepperSection);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            Section section = (Section) obj;
            if (Intrinsics.areEqual(section.getType(), STANDALONE_SECTION_TYPE) || !section.getOptions().isEmpty()) {
                arrayList2.add(obj);
            }
        }
        List<Section> listSortedWith = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.disney.wdpro.dinecheckin.model.CheckInSession$init$lambda$0$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((Section) t).getOrder()), Integer.valueOf(((Section) t2).getOrder()));
            }
        });
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        for (Section section2 : listSortedWith) {
            arrayList3.add(new Pair(section2.getId(), section2));
        }
        boolean z2 = false;
        Pair[] pairArr = (Pair[]) arrayList3.toArray(new Pair[0]);
        LinkedHashMap<String, Section> linkedHashMapLinkedMapOf = MapsKt.linkedMapOf((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        this.dynamicSections = linkedHashMapLinkedMapOf;
        Collection<Section> collectionValues = linkedHashMapLinkedMapOf.values();
        HashMap<String, HashMap<String, SelectableOptionWrapper>> map = new HashMap<>();
        Intrinsics.checkNotNull(collectionValues);
        ArrayList<Section> arrayList4 = new ArrayList();
        for (Object obj2 : collectionValues) {
            Section section3 = (Section) obj2;
            if ((section3 instanceof MultipleSelectionSection) || (section3 instanceof MultipleSelectionWithFooterSection)) {
                arrayList4.add(obj2);
            }
        }
        for (Section section4 : arrayList4) {
            HashMap<String, SelectableOptionWrapper> map2 = new HashMap<>();
            for (Option option : section4.getOptions()) {
                String value = option.getValue();
                if (Intrinsics.areEqual(section4.getId(), ALLERGY_SECTION_ID) && searchDiningReservationResponse != null && (reservationDetails = searchDiningReservationResponse.getReservationDetails()) != null && (allergies = reservationDetails.getAllergies()) != null) {
                    List<Allergy> list = allergies;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (Intrinsics.areEqual(((Allergy) it.next()).getAllergyCode(), option.getValue())) {
                                    z = true;
                                    break;
                                }
                            } else {
                                z = false;
                                break;
                                break;
                            }
                        }
                    } else {
                        z = false;
                        break;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
                map2.put(value, new SelectableOptionWrapper(option, z));
            }
            map.put(section4.getId(), map2);
        }
        this.multipleSelectionOptions = map;
        Collection<Section> collectionValues2 = this.dynamicSections.values();
        HashMap<String, SingleSelectionWrapper> map3 = new HashMap<>();
        Intrinsics.checkNotNull(collectionValues2);
        ArrayList<DropDownMenuSection> arrayList5 = new ArrayList();
        for (Object obj3 : collectionValues2) {
            if (obj3 instanceof DropDownMenuSection) {
                arrayList5.add(obj3);
            }
        }
        for (DropDownMenuSection dropDownMenuSection : arrayList5) {
            List listSortedWith2 = CollectionsKt.sortedWith(dropDownMenuSection.getOptions(), new Comparator() { // from class: com.disney.wdpro.dinecheckin.model.CheckInSession$init$lambda$2$0$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((Option) t).getOrder(), ((Option) t2).getOrder());
                }
            });
            map3.put(dropDownMenuSection.getId(), new SingleSelectionWrapper(listSortedWith2, ((Option) CollectionsKt.first(listSortedWith2)).getValue()));
        }
        this.dropDownSelections = map3;
        Collection<Section> collectionValues3 = this.dynamicSections.values();
        HashMap<String, StepperOptionsWrapper> map4 = new HashMap<>();
        Intrinsics.checkNotNull(collectionValues3);
        ArrayList<Section> arrayList6 = new ArrayList();
        for (Object obj4 : collectionValues3) {
            Section section5 = (Section) obj4;
            if ((section5 instanceof SingleStepperSection) || (section5 instanceof NestedSingleStepperSection) || (section5 instanceof ParentSingleStepperSection)) {
                arrayList6.add(obj4);
            }
        }
        for (Section section6 : arrayList6) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Option option2 : section6.getOptions()) {
                linkedHashMap.put(option2.getValue(), new StepperOptionWrapper(option2, 0, Intrinsics.areEqual(section6.getId(), "partyMix") ? getMaxSumFor(section6.getId(), option2.getValue()) : 0, (Intrinsics.areEqual(section6.getId(), "partyMix") && (order = option2.getOrder()) != null && order.intValue() == 1) ? 1 : 0));
            }
            map4.put(section6.getId(), new StepperOptionsWrapper(linkedHashMap, z2, 2, defaultConstructorMarker));
        }
        this.stepperSelections = map4;
    }

    public final boolean isInitialized() {
        return this.finderItem != null;
    }

    /* JADX INFO: renamed from: isNotificationEnabledFlow, reason: from getter */
    public final boolean getIsNotificationEnabledFlow() {
        return this.isNotificationEnabledFlow;
    }

    public final boolean isPhoneIncluded() {
        return !y.b(this.phoneNumber);
    }

    /* JADX INFO: renamed from: isTextMessageSelected, reason: from getter */
    public final boolean getIsTextMessageSelected() {
        return this.isTextMessageSelected;
    }

    public final void setCompletionDeepLink(@Nullable String str) {
        this.completionDeepLink = str;
    }

    public final void setConflictingReservation(@Nullable Reservation reservation) {
        this.conflictingReservation = reservation;
    }

    public final void setConversationId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.conversationId = str;
    }

    public final void setDiningItem(@Nullable DiningItem diningItem) {
        this.diningItem = diningItem;
    }

    public final void setDropDownSelections(@NotNull HashMap<String, SingleSelectionWrapper> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.dropDownSelections = map;
    }

    public final void setDynamicSections(@NotNull LinkedHashMap<String, Section> linkedHashMap) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "<set-?>");
        this.dynamicSections = linkedHashMap;
    }

    public final void setEntryPoint(@NotNull CheckInFlowEntryPoint checkInFlowEntryPoint) {
        Intrinsics.checkNotNullParameter(checkInFlowEntryPoint, "<set-?>");
        this.entryPoint = checkInFlowEntryPoint;
    }

    public final void setFinderItem(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.finderItem = xVar;
    }

    public final void setFirstName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.firstName = str;
    }

    public final void setLastName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lastName = str;
    }

    public final void setLastUserInteractionMillis(long j) {
        this.lastUserInteractionMillis = j;
    }

    public final void setLocationSettingsResponse(@NotNull LocationSettingsResponse locationSettingsResponse) {
        Intrinsics.checkNotNullParameter(locationSettingsResponse, "<set-?>");
        this.locationSettingsResponse = locationSettingsResponse;
    }

    public final void setMealPeriod(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mealPeriod = str;
    }

    public final void setMultipleSelectionOptions(@NotNull HashMap<String, HashMap<String, SelectableOptionWrapper>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.multipleSelectionOptions = map;
    }

    public final void setNotificationEnabledFlow(boolean z) {
        this.isNotificationEnabledFlow = z;
    }

    public final void setPhoneNumber(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.phoneNumber = str;
    }

    public final void setProfile(@Nullable Profile profile) {
        this.profile = profile;
    }

    public final void setQuestionnaireType(@NotNull QuestionnaireType questionnaireType) {
        Intrinsics.checkNotNullParameter(questionnaireType, "<set-?>");
        this.questionnaireType = questionnaireType;
    }

    public final void setRequestId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.requestId = str;
    }

    public final void setSearchDiningReservationResponse(@Nullable SearchDiningReservationResponse searchDiningReservationResponse) {
        this.searchDiningReservationResponse = searchDiningReservationResponse;
    }

    public final void setStartTimeForCheckInFlow(long j) {
        this.startTimeForCheckInFlow = j;
    }

    public final void setStepperSelections(@NotNull HashMap<String, StepperOptionsWrapper> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.stepperSelections = map;
    }

    public final void setTextMessageSelected(boolean z) {
        this.isTextMessageSelected = z;
    }

    public final void setWaitTime(@Nullable LocationWaitTime locationWaitTime) {
        this.waitTime = locationWaitTime;
    }

    public final void setWaitTimesResponse(@Nullable WaitTimesResponse waitTimesResponse) {
        this.waitTimesResponse = waitTimesResponse;
    }

    public final void setWalkUpDistanceInMeters(@Nullable Float f) {
        this.walkUpDistanceInMeters = f;
    }

    @NotNull
    public String toString() {
        return "CheckInSession(diningItem=" + this.diningItem + ", waitTimesResponse=" + this.waitTimesResponse + ", waitTime=" + this.waitTime + ", walkUpDistanceInMeters=" + this.walkUpDistanceInMeters + ", profile=" + this.profile + ", requestId=" + this.requestId + ", mealPeriod=" + this.mealPeriod + ", entryPoint=" + this.entryPoint + ", conversationId=" + this.conversationId + ", startTimeForCheckInFlow=" + this.startTimeForCheckInFlow + ", conflictingReservation=" + this.conflictingReservation + ", lastUserInteractionMillis=" + this.lastUserInteractionMillis + ", completionDeepLink=" + this.completionDeepLink + ")";
    }

    public final boolean updateDependentStepperMaxQuantitiesFor(@NotNull String sectionId, int maxSum) {
        LinkedHashMap<String, StepperOptionWrapper> options;
        Collection<StepperOptionWrapper> collectionValues;
        LinkedHashMap<String, StepperOptionWrapper> options2;
        Collection<StepperOptionWrapper> collectionValues2;
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        StepperOptionsWrapper stepperOptionsWrapper = this.stepperSelections.get(sectionId);
        if (stepperOptionsWrapper != null && (options = stepperOptionsWrapper.getOptions()) != null && (collectionValues = options.values()) != null) {
            Iterator<T> it = collectionValues.iterator();
            int quantity = 0;
            while (it.hasNext()) {
                quantity += ((StepperOptionWrapper) it.next()).getQuantity();
            }
            int i = maxSum - quantity;
            StepperOptionsWrapper stepperOptionsWrapper2 = this.stepperSelections.get(sectionId);
            if (stepperOptionsWrapper2 != null && (options2 = stepperOptionsWrapper2.getOptions()) != null && (collectionValues2 = options2.values()) != null) {
                for (StepperOptionWrapper stepperOptionWrapper : collectionValues2) {
                    stepperOptionWrapper.setMaxQuantity(Math.max(stepperOptionWrapper.getQuantity() + i, 0));
                }
            }
            if (i < 0) {
                if (isMultipleStepperOptionsSelected(sectionId)) {
                    resetAllStepperQuantitiesFor(sectionId, maxSum);
                    return true;
                }
                decrementSingleStepperOptionFor(sectionId, -i);
                return false;
            }
            if (quantity != 0) {
                return true;
            }
        }
        return false;
    }

    public final void updateMaxQuantitiesFor(@NotNull String sectionId, int maxSum, @Nullable String optionId) {
        LinkedHashMap<String, StepperOptionWrapper> options;
        Collection<StepperOptionWrapper> collectionValues;
        LinkedHashMap<String, StepperOptionWrapper> options2;
        Collection<StepperOptionWrapper> collectionValues2;
        int numberOfAdditionalGuests;
        LinkedHashMap<String, StepperOptionWrapper> options3;
        Collection<StepperOptionWrapper> collectionValues3;
        LinkedHashMap<String, StepperOptionWrapper> options4;
        Collection<StepperOptionWrapper> collectionValues4;
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        StepperOptionsWrapper stepperOptionsWrapper = this.stepperSelections.get(sectionId);
        if (stepperOptionsWrapper == null || (options = stepperOptionsWrapper.getOptions()) == null || (collectionValues = options.values()) == null) {
            return;
        }
        Iterator<T> it = collectionValues.iterator();
        int quantity = 0;
        while (it.hasNext()) {
            quantity += ((StepperOptionWrapper) it.next()).getQuantity();
        }
        if (Intrinsics.areEqual(sectionId, "partyMix")) {
            maxSum = getPartySizeMax$default(this, 0, 1, null);
        }
        int i = maxSum - quantity;
        if (this.questionnaireType != QuestionnaireType.CHECK_IN || !Intrinsics.areEqual(sectionId, "partyMix")) {
            StepperOptionsWrapper stepperOptionsWrapper2 = this.stepperSelections.get(sectionId);
            if (stepperOptionsWrapper2 == null || (options2 = stepperOptionsWrapper2.getOptions()) == null || (collectionValues2 = options2.values()) == null) {
                return;
            }
            for (StepperOptionWrapper stepperOptionWrapper : collectionValues2) {
                stepperOptionWrapper.setMaxQuantity(Math.max(stepperOptionWrapper.getQuantity() + i, 0));
            }
            return;
        }
        int partySizeMax = getPartySizeMax(0);
        int partySizeMax$default = getPartySizeMax$default(this, 0, 1, null) - partySizeMax;
        StepperOptionsWrapper stepperOptionsWrapper3 = this.stepperSelections.get(sectionId);
        if (stepperOptionsWrapper3 == null || (options4 = stepperOptionsWrapper3.getOptions()) == null || (collectionValues4 = options4.values()) == null) {
            numberOfAdditionalGuests = 0;
        } else {
            Iterator<T> it2 = collectionValues4.iterator();
            numberOfAdditionalGuests = 0;
            while (it2.hasNext()) {
                numberOfAdditionalGuests += getNumberOfAdditionalGuests(((StepperOptionWrapper) it2.next()).getOption().getValue(), partySizeMax$default);
            }
        }
        int iMin = Integer.min(partySizeMax$default, numberOfAdditionalGuests);
        StepperOptionsWrapper stepperOptionsWrapper4 = this.stepperSelections.get(sectionId);
        if (stepperOptionsWrapper4 == null || (options3 = stepperOptionsWrapper4.getOptions()) == null || (collectionValues3 = options3.values()) == null) {
            return;
        }
        for (StepperOptionWrapper stepperOptionWrapper2 : collectionValues3) {
            int numberOfAdditionalGuests2 = getNumberOfAdditionalGuests(stepperOptionWrapper2.getOption().getValue(), iMin);
            int maxGuestByOption = getMaxGuestByOption(stepperOptionWrapper2.getOption().getValue(), partySizeMax, iMin);
            int quantity2 = quantity - stepperOptionWrapper2.getQuantity();
            int iMax = Math.max(maxGuestByOption - quantity2, 0);
            if (quantity2 >= partySizeMax) {
                stepperOptionWrapper2.setMaxQuantity(Integer.min(numberOfAdditionalGuests2, iMax));
            } else {
                stepperOptionWrapper2.setMaxQuantity(Integer.min(maxGuestByOption, iMax));
            }
        }
    }

    @Override // com.disney.wdpro.dinecheckin.dine.KParcelable, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeSerializable(this.diningItem);
        parcel.writeSerializable(this.waitTimesResponse);
        parcel.writeSerializable(this.waitTime);
        Float f = this.walkUpDistanceInMeters;
        parcel.writeFloat(f != null ? f.floatValue() : -1.0f);
        parcel.writeSerializable(this.profile);
        parcel.writeString(this.requestId);
        parcel.writeString(this.mealPeriod);
        parcel.writeSerializable(this.entryPoint);
        parcel.writeString(this.conversationId);
        parcel.writeLong(this.startTimeForCheckInFlow);
        parcel.writeSerializable(this.conflictingReservation);
        parcel.writeLong(this.lastUserInteractionMillis);
        parcel.writeString(this.completionDeepLink);
        parcel.writeSerializable(getFinderItem());
        parcel.writeSerializable(getLocationSettingsResponse());
        parcel.writeSerializable(this.searchDiningReservationResponse);
        parcel.writeSerializable(this.questionnaireType);
        parcel.writeByte(this.isTextMessageSelected ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isNotificationEnabledFlow ? (byte) 1 : (byte) 0);
        ParcelExtKt.writeSelectableOptionsMap(parcel, this.multipleSelectionOptions);
        ParcelExtKt.writeParcelableHashMap$default(parcel, this.dropDownSelections, 0, 2, null);
        ParcelExtKt.writeParcelableHashMap$default(parcel, this.stepperSelections, 0, 2, null);
    }

    public CheckInSession(@Nullable DiningItem diningItem, @Nullable WaitTimesResponse waitTimesResponse, @Nullable LocationWaitTime locationWaitTime, @Nullable Float f, @Nullable Profile profile, @NotNull String str, @NotNull String str2, @NotNull CheckInFlowEntryPoint checkInFlowEntryPoint, @NotNull String str3, long j, @Nullable Reservation reservation, long j2, @Nullable String str4) throws IllegalStateException {
        PersonName name;
        p lastName;
        PersonName name2;
        p firstName;
        Intrinsics.checkNotNullParameter(str, "requestId");
        Intrinsics.checkNotNullParameter(str2, "mealPeriod");
        Intrinsics.checkNotNullParameter(checkInFlowEntryPoint, "entryPoint");
        Intrinsics.checkNotNullParameter(str3, EventConstantsKt.CHECK_IN_CONVERSATION);
        this.diningItem = diningItem;
        this.waitTimesResponse = waitTimesResponse;
        this.waitTime = locationWaitTime;
        this.walkUpDistanceInMeters = f;
        this.profile = profile;
        this.requestId = str;
        this.mealPeriod = str2;
        this.entryPoint = checkInFlowEntryPoint;
        this.conversationId = str3;
        this.startTimeForCheckInFlow = j;
        this.conflictingReservation = reservation;
        this.lastUserInteractionMillis = j2;
        this.completionDeepLink = str4;
        this.questionnaireType = QuestionnaireType.CHECK_IN;
        this.dynamicSections = new LinkedHashMap<>();
        this.multipleSelectionOptions = new HashMap<>();
        this.dropDownSelections = new HashMap<>();
        this.stepperSelections = new HashMap<>();
        this.sectionDependencies = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("partyMix", CollectionsKt.listOf(new QuestionnaireDependency[]{new QuestionnaireDependency(ACCESSIBILITY_SECTION_ID, null, false, 6, null), new QuestionnaireDependency(SEATING_OPTIONS_SECTION_ID, CollectionsKt.listOf(new String[]{"Children", "Infants", CheckInStepperKeysKt.GUESTS}), true)}))});
        this.phoneNumber = "";
        Profile profile2 = this.profile;
        String str5 = null;
        String str6 = (profile2 == null || (name2 = profile2.getName()) == null || (firstName = name2.getFirstName()) == null) ? null : (String) firstName.c();
        this.firstName = str6 == null ? "" : str6;
        Profile profile3 = this.profile;
        if (profile3 != null && (name = profile3.getName()) != null && (lastName = name.getLastName()) != null) {
            str5 = (String) lastName.c();
        }
        this.lastName = str5 != null ? str5 : "";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CheckInSession(DiningItem diningItem, WaitTimesResponse waitTimesResponse, LocationWaitTime locationWaitTime, Float f, Profile profile, String str, String str2, CheckInFlowEntryPoint checkInFlowEntryPoint, String str3, long j, Reservation reservation, long j2, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) throws IllegalStateException {
        String str5;
        DiningItem diningItem2 = (i & 1) != 0 ? null : diningItem;
        WaitTimesResponse waitTimesResponse2 = (i & 2) != 0 ? null : waitTimesResponse;
        LocationWaitTime locationWaitTime2 = (i & 4) != 0 ? null : locationWaitTime;
        Float f2 = (i & 8) != 0 ? null : f;
        Profile profile2 = (i & 16) != 0 ? null : profile;
        String str6 = (i & 32) != 0 ? "" : str;
        String str7 = (i & 64) == 0 ? str2 : "";
        CheckInFlowEntryPoint checkInFlowEntryPoint2 = (i & 128) != 0 ? CheckInFlowEntryPoint.MOBILE_APP : checkInFlowEntryPoint;
        if ((i & 256) != 0) {
            str5 = "wmdx-" + UUID.randomUUID();
        } else {
            str5 = str3;
        }
        this(diningItem2, waitTimesResponse2, locationWaitTime2, f2, profile2, str6, str7, checkInFlowEntryPoint2, str5, (i & 512) != 0 ? -1L : j, (i & 1024) != 0 ? null : reservation, (i & 2048) == 0 ? j2 : -1L, (i & 4096) != 0 ? null : str4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CheckInSession(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        DiningItem serializable = parcel.readSerializable();
        WaitTimesResponse waitTimesResponse = (WaitTimesResponse) parcel.readSerializable();
        LocationWaitTime locationWaitTime = (LocationWaitTime) parcel.readSerializable();
        float f = parcel.readFloat();
        Float fValueOf = f == -1.0f ? null : Float.valueOf(f);
        Profile serializable2 = parcel.readSerializable();
        Profile profile = serializable2 instanceof Profile ? serializable2 : null;
        String string = parcel.readString();
        string = string == null ? "" : string;
        String string2 = parcel.readString();
        string2 = string2 == null ? "" : string2;
        Serializable serializable3 = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable3, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.services.checkin.model.CheckInFlowEntryPoint");
        CheckInFlowEntryPoint checkInFlowEntryPoint = (CheckInFlowEntryPoint) serializable3;
        String string3 = parcel.readString();
        string3 = string3 == null ? "" : string3;
        long j = parcel.readLong();
        Reservation reservation = (Reservation) parcel.readSerializable();
        String str = string2;
        String str2 = string3;
        long j2 = parcel.readLong();
        String string4 = parcel.readString();
        this(serializable, waitTimesResponse, locationWaitTime, fValueOf, profile, string, str, checkInFlowEntryPoint, str2, j, reservation, j2, string4 != null ? string4 : "");
        Serializable serializable4 = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable4, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.FinderItem");
        setFinderItem((x) serializable4);
        Serializable serializable5 = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable5, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.services.checkin.model.LocationSettingsResponse");
        setLocationSettingsResponse((LocationSettingsResponse) serializable5);
        Serializable serializable6 = parcel.readSerializable();
        this.searchDiningReservationResponse = serializable6 instanceof SearchDiningReservationResponse ? (SearchDiningReservationResponse) serializable6 : null;
        Serializable serializable7 = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable7, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.model.QuestionnaireType");
        this.questionnaireType = (QuestionnaireType) serializable7;
        this.isTextMessageSelected = parcel.readByte() == 1;
        this.isNotificationEnabledFlow = parcel.readByte() == 1;
        ParcelExtKt.readSelectableOptionsMap(parcel, this.multipleSelectionOptions);
        HashMap<String, SingleSelectionWrapper> map = this.dropDownSelections;
        int i = parcel.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            String string5 = parcel.readString();
            Parcelable parcelable = parcel.readParcelable(SingleSelectionWrapper.class.getClassLoader());
            if (string5 != null && parcelable != null) {
                map.put(string5, (SingleSelectionWrapper) parcelable);
            }
        }
        HashMap<String, StepperOptionsWrapper> map2 = this.stepperSelections;
        int i3 = parcel.readInt();
        for (int i4 = 0; i4 < i3; i4++) {
            String string6 = parcel.readString();
            Parcelable parcelable2 = parcel.readParcelable(StepperOptionsWrapper.class.getClassLoader());
            if (string6 != null && parcelable2 != null) {
                map2.put(string6, (StepperOptionsWrapper) parcelable2);
            }
        }
        init(getFinderItem(), getLocationSettingsResponse(), this.searchDiningReservationResponse, this.questionnaireType);
    }
}

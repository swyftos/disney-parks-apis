package com.disney.wdpro.ticketcommerce.ui.adapters;

import androidx.collection.m1;
import com.disney.wdpro.commercecheckout.ui.model.DivideLineItem;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.mvp.interactors.DescriptionInteractorImpl;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.ui.adapters.accessibility.CurrentSelectionsAccessibilityAdapter;
import com.disney.wdpro.ticketcommerce.ui.adapters.accessibility.ImportantInformationDelegateAccessibilityAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.CalendarTitleDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.ContinueButtonDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.CurrentSelectionSubtotalDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.CurrentSelectionTitleAndDescriptionDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.DisplayAlertTitleDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.HeaderImageDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.HeaderTitleAndDescriptionDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.ImportantDetailsTitleDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.ImportantInformationDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.ItemPickerDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.KCalendarDrawerDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.KCalendarErrorDrawerDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.NoMarginDividingLineDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.NonUrgentInfoDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.SubtotalDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.TaxDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.model.CalendarErrorDrawerItem;
import com.disney.wdpro.ticketcommerce.ui.model.CalendarItem;
import com.disney.wdpro.ticketcommerce.ui.model.CalendarTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.ContinueButtonItem;
import com.disney.wdpro.ticketcommerce.ui.model.CurrentSelectionSubtotalItem;
import com.disney.wdpro.ticketcommerce.ui.model.DisplayAlertTitleItem;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderImageItem;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.ImportantDetailsTitleItem;
import com.disney.wdpro.ticketcommerce.ui.model.ImportantInformationSectionItem;
import com.disney.wdpro.ticketcommerce.ui.model.KCalendarDrawerItem;
import com.disney.wdpro.ticketcommerce.ui.model.NoMarginDivideLineItem;
import com.disney.wdpro.ticketcommerce.ui.model.ParkAdapterOptions;
import com.disney.wdpro.ticketcommerce.ui.model.PartyMixItem;
import com.disney.wdpro.ticketcommerce.ui.model.PricePerCountItem;
import com.disney.wdpro.ticketcommerce.ui.model.ProductType;
import com.disney.wdpro.ticketcommerce.ui.model.SubtotalItem;
import com.disney.wdpro.ticketcommerce.ui.model.TaxItem;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.viewitems.ChangeParkItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.DayItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.NumberOfDaysItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.ParkItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.SelectTicketTypeItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TextItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TicketTypeItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TicketTypeWithParksItem;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0090\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b.\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\r:\u0002¼\u0002Ba\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001e\u001a\u00020\u0016\u0012\u0006\u0010\u001f\u001a\u00020\u0016\u0012\u0006\u0010 \u001a\u00020\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020#2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020#2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020#H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020#2\b\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020#2\b\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020#2\b\u00105\u001a\u0004\u0018\u000104¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u00020#2\b\u00109\u001a\u0004\u0018\u000108¢\u0006\u0004\b:\u0010;J\u000f\u0010=\u001a\u0004\u0018\u00010<¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020#2\b\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b?\u0010/J\u0017\u0010@\u001a\u00020#2\b\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b@\u0010/J\u0017\u0010B\u001a\u00020#2\b\u0010A\u001a\u0004\u0018\u00010,¢\u0006\u0004\bB\u0010/J\r\u0010C\u001a\u00020#¢\u0006\u0004\bC\u0010+J\u001d\u0010G\u001a\u00020#2\u000e\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010E0D¢\u0006\u0004\bG\u0010HJ\u001f\u0010I\u001a\u00020#2\u0010\u0010F\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010E\u0018\u00010D¢\u0006\u0004\bI\u0010HJ\r\u0010J\u001a\u00020#¢\u0006\u0004\bJ\u0010+J\r\u0010K\u001a\u00020#¢\u0006\u0004\bK\u0010+J\u0017\u0010N\u001a\u00020#2\b\u0010M\u001a\u0004\u0018\u00010L¢\u0006\u0004\bN\u0010OJ\u0017\u0010R\u001a\u00020#2\b\u0010Q\u001a\u0004\u0018\u00010P¢\u0006\u0004\bR\u0010SJ\r\u0010T\u001a\u00020#¢\u0006\u0004\bT\u0010+J\u001f\u0010X\u001a\u00020#2\b\u0010V\u001a\u0004\u0018\u00010U2\u0006\u0010W\u001a\u00020<¢\u0006\u0004\bX\u0010YJ\u0017\u0010\\\u001a\u00020#2\b\u0010[\u001a\u0004\u0018\u00010Z¢\u0006\u0004\b\\\u0010]J\r\u0010^\u001a\u00020#¢\u0006\u0004\b^\u0010+J\r\u0010_\u001a\u00020#¢\u0006\u0004\b_\u0010+J\u0017\u0010a\u001a\u00020#2\b\u0010`\u001a\u0004\u0018\u00010,¢\u0006\u0004\ba\u0010/J\u0015\u0010d\u001a\u00020#2\u0006\u0010c\u001a\u00020b¢\u0006\u0004\bd\u0010eJ\u0017\u0010f\u001a\u00020#2\b\u0010V\u001a\u0004\u0018\u00010U¢\u0006\u0004\bf\u0010gJ\u000f\u0010h\u001a\u0004\u0018\u00010Z¢\u0006\u0004\bh\u0010iJ\u0017\u0010j\u001a\u00020#2\b\u0010[\u001a\u0004\u0018\u00010Z¢\u0006\u0004\bj\u0010]J\u000f\u0010k\u001a\u0004\u0018\u00010U¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u0004\u0018\u00010Z¢\u0006\u0004\bm\u0010iJ\r\u0010n\u001a\u00020#¢\u0006\u0004\bn\u0010+J\r\u0010o\u001a\u00020#¢\u0006\u0004\bo\u0010+J\r\u0010p\u001a\u00020#¢\u0006\u0004\bp\u0010+J\r\u0010q\u001a\u00020#¢\u0006\u0004\bq\u0010+J\r\u0010r\u001a\u00020#¢\u0006\u0004\br\u0010+J\r\u0010s\u001a\u00020#¢\u0006\u0004\bs\u0010+J\u001d\u0010v\u001a\u00020#2\u000e\u0010u\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010t0D¢\u0006\u0004\bv\u0010HJ\u0015\u0010x\u001a\u00020#2\u0006\u0010-\u001a\u00020w¢\u0006\u0004\bx\u0010yJ\u0017\u0010|\u001a\u00020#2\b\u0010{\u001a\u0004\u0018\u00010z¢\u0006\u0004\b|\u0010}J\u001a\u0010\u0080\u0001\u001a\u00020#2\b\u0010\u007f\u001a\u0004\u0018\u00010~¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u000f\u0010\u0082\u0001\u001a\u00020#¢\u0006\u0005\b\u0082\u0001\u0010+J\u000f\u0010\u0083\u0001\u001a\u00020#¢\u0006\u0005\b\u0083\u0001\u0010+J\u001c\u0010\u0086\u0001\u001a\u00020#2\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u0001¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u001a\u0010\u0088\u0001\u001a\u00020#2\b\u0010\u0085\u0001\u001a\u00030\u0084\u0001¢\u0006\u0006\b\u0088\u0001\u0010\u0087\u0001J\u000f\u0010\u0089\u0001\u001a\u00020#¢\u0006\u0005\b\u0089\u0001\u0010+J\u000f\u0010\u008a\u0001\u001a\u00020#¢\u0006\u0005\b\u008a\u0001\u0010+J\u000f\u0010\u008b\u0001\u001a\u00020#¢\u0006\u0005\b\u008b\u0001\u0010+J\u001c\u0010\u008e\u0001\u001a\u00020#2\n\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008c\u0001¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J&\u0010\u0094\u0001\u001a\u00020#2\b\u0010\u0091\u0001\u001a\u00030\u0090\u00012\b\u0010\u0093\u0001\u001a\u00030\u0092\u0001H\u0016¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u001c\u0010\u0098\u0001\u001a\u00020#2\b\u0010\u0097\u0001\u001a\u00030\u0096\u0001H\u0016¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u001c\u0010\u009c\u0001\u001a\u00020#2\n\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009a\u0001¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u000f\u0010\u009e\u0001\u001a\u00020#¢\u0006\u0005\b\u009e\u0001\u0010+J&\u0010¡\u0001\u001a\u00020#2\b\u0010 \u0001\u001a\u00030\u009f\u00012\b\u0010\u0093\u0001\u001a\u00030\u0092\u0001H\u0016¢\u0006\u0006\b¡\u0001\u0010¢\u0001J%\u0010¤\u0001\u001a\u00020#2\u0007\u0010£\u0001\u001a\u00020&2\b\u0010\u0093\u0001\u001a\u00030\u0092\u0001H\u0016¢\u0006\u0006\b¤\u0001\u0010¥\u0001J\u001c\u0010¤\u0001\u001a\u00020#2\t\u0010£\u0001\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0005\b¤\u0001\u0010)J&\u0010§\u0001\u001a\u00020#2\b\u0010\u0093\u0001\u001a\u00030\u0092\u00012\b\u0010¦\u0001\u001a\u00030\u0092\u0001H\u0016¢\u0006\u0006\b§\u0001\u0010¨\u0001J!\u0010©\u0001\u001a\u00020#2\u0010\u0010u\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010t\u0018\u00010D¢\u0006\u0005\b©\u0001\u0010HJ\u001c\u0010ª\u0001\u001a\u00020#2\b\u0010\u0097\u0001\u001a\u00030\u0096\u0001H\u0016¢\u0006\u0006\bª\u0001\u0010\u0099\u0001J\u001c\u0010«\u0001\u001a\u00020#2\b\u0010\u0093\u0001\u001a\u00030\u0092\u0001H\u0016¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u001c\u0010\u00ad\u0001\u001a\u00020#2\b\u0010\u0093\u0001\u001a\u00030\u0092\u0001H\u0016¢\u0006\u0006\b\u00ad\u0001\u0010¬\u0001J\u0011\u0010®\u0001\u001a\u00020#H\u0016¢\u0006\u0005\b®\u0001\u0010+J#\u0010²\u0001\u001a\u00020#2\b\u0010°\u0001\u001a\u00030¯\u00012\u0007\u0010±\u0001\u001a\u00020<¢\u0006\u0006\b²\u0001\u0010³\u0001J\u001c\u0010¶\u0001\u001a\u00020#2\b\u0010µ\u0001\u001a\u00030´\u0001H\u0016¢\u0006\u0006\b¶\u0001\u0010·\u0001J\u001c\u0010¸\u0001\u001a\u00020#2\b\u0010µ\u0001\u001a\u00030´\u0001H\u0016¢\u0006\u0006\b¸\u0001\u0010·\u0001J\u001c\u0010»\u0001\u001a\u00020#2\n\u0010º\u0001\u001a\u0005\u0018\u00010¹\u0001¢\u0006\u0006\b»\u0001\u0010¼\u0001J\u001a\u0010¾\u0001\u001a\u00020#2\b\u0010½\u0001\u001a\u00030\u009f\u0001¢\u0006\u0006\b¾\u0001\u0010¿\u0001J\u0012\u0010À\u0001\u001a\u0004\u0018\u00010&¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J\u000f\u0010Â\u0001\u001a\u00020#¢\u0006\u0005\bÂ\u0001\u0010+J\u000f\u0010Ã\u0001\u001a\u00020#¢\u0006\u0005\bÃ\u0001\u0010+J\u000f\u0010Ä\u0001\u001a\u00020#¢\u0006\u0005\bÄ\u0001\u0010+J\u0012\u0010Å\u0001\u001a\u0004\u0018\u00010,¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J\u0012\u0010Ç\u0001\u001a\u0004\u0018\u00010,¢\u0006\u0006\bÇ\u0001\u0010Æ\u0001J\u0013\u0010È\u0001\u001a\u0005\u0018\u00010¹\u0001¢\u0006\u0006\bÈ\u0001\u0010É\u0001J\u0012\u0010Ê\u0001\u001a\u0004\u0018\u000100¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J\u000f\u0010Ì\u0001\u001a\u00020#¢\u0006\u0005\bÌ\u0001\u0010+J\u001b\u0010Î\u0001\u001a\u00020#2\u0007\u0010Í\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0006\bÎ\u0001\u0010Ï\u0001J\u001c\u0010Ò\u0001\u001a\u00020#2\n\u0010Ñ\u0001\u001a\u0005\u0018\u00010Ð\u0001¢\u0006\u0006\bÒ\u0001\u0010Ó\u0001J\u000f\u0010Ô\u0001\u001a\u00020#¢\u0006\u0005\bÔ\u0001\u0010+J\u000f\u0010Õ\u0001\u001a\u00020#¢\u0006\u0005\bÕ\u0001\u0010+J\u001c\u0010Ø\u0001\u001a\u00020#2\n\u0010×\u0001\u001a\u0005\u0018\u00010Ö\u0001¢\u0006\u0006\bØ\u0001\u0010Ù\u0001J\u000f\u0010Ú\u0001\u001a\u00020#¢\u0006\u0005\bÚ\u0001\u0010+J\u000f\u0010Û\u0001\u001a\u00020#¢\u0006\u0005\bÛ\u0001\u0010+J\u000f\u0010Ü\u0001\u001a\u00020#¢\u0006\u0005\bÜ\u0001\u0010+J\u000f\u0010Ý\u0001\u001a\u00020#¢\u0006\u0005\bÝ\u0001\u0010+J\u000f\u0010Þ\u0001\u001a\u00020#¢\u0006\u0005\bÞ\u0001\u0010+J\u000f\u0010ß\u0001\u001a\u00020#¢\u0006\u0005\bß\u0001\u0010+J\u000f\u0010à\u0001\u001a\u00020#¢\u0006\u0005\bà\u0001\u0010+J\u000f\u0010á\u0001\u001a\u00020#¢\u0006\u0005\bá\u0001\u0010+J\u000f\u0010â\u0001\u001a\u00020#¢\u0006\u0005\bâ\u0001\u0010+J\u000f\u0010ã\u0001\u001a\u00020#¢\u0006\u0005\bã\u0001\u0010+J\u000f\u0010ä\u0001\u001a\u00020#¢\u0006\u0005\bä\u0001\u0010+J\u000f\u0010å\u0001\u001a\u00020#¢\u0006\u0005\bå\u0001\u0010+J\u001a\u0010ç\u0001\u001a\u00020#2\b\u0010æ\u0001\u001a\u00030\u0092\u0001¢\u0006\u0006\bç\u0001\u0010¬\u0001J\u000f\u0010è\u0001\u001a\u00020#¢\u0006\u0005\bè\u0001\u0010+J\u000f\u0010é\u0001\u001a\u00020#¢\u0006\u0005\bé\u0001\u0010+J\u000f\u0010ê\u0001\u001a\u00020#¢\u0006\u0005\bê\u0001\u0010+J\u0011\u0010ë\u0001\u001a\u00030\u0092\u0001¢\u0006\u0006\bë\u0001\u0010ì\u0001J$\u0010ï\u0001\u001a\u00020#2\u0007\u0010í\u0001\u001a\u00020\u00162\u0007\u0010î\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0006\bï\u0001\u0010ð\u0001J\u001c\u0010ó\u0001\u001a\u00020#2\n\u0010ò\u0001\u001a\u0005\u0018\u00010ñ\u0001¢\u0006\u0006\bó\u0001\u0010ô\u0001J\u001b\u0010õ\u0001\u001a\u00020#2\u0007\u0010Í\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0006\bõ\u0001\u0010Ï\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010ö\u0001R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010÷\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010ø\u0001R\u0015\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010ù\u0001R\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010ú\u0001R\u0015\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010û\u0001R\u0015\u0010\u001e\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001e\u0010ü\u0001R\u0015\u0010\u001f\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010ü\u0001R\u0015\u0010 \u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b \u0010ü\u0001R\u001b\u0010ý\u0001\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bý\u0001\u0010þ\u0001R\u0018\u0010\u0080\u0002\u001a\u00030ÿ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0002\u0010\u0081\u0002R\u001c\u0010\u0083\u0002\u001a\u0005\u0018\u00010\u0082\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0002\u0010\u0084\u0002R\u0018\u0010\u0086\u0002\u001a\u00030\u0085\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0002\u0010\u0087\u0002R\u001c\u0010\u0089\u0002\u001a\u0005\u0018\u00010\u0088\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0002\u0010\u008a\u0002R\u001c\u0010\u008c\u0002\u001a\u0005\u0018\u00010\u008b\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0002\u0010\u008d\u0002R!\u0010\u0090\u0002\u001a\n\u0012\u0005\u0012\u00030\u008f\u00020\u008e\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0090\u0002\u0010\u0091\u0002R!\u0010\u0092\u0002\u001a\n\u0012\u0005\u0012\u00030\u008f\u00020\u008e\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0092\u0002\u0010\u0091\u0002R\u0015\u0010\u0094\u0002\u001a\u00030\u0092\u00018F¢\u0006\b\u001a\u0006\b\u0093\u0002\u0010ì\u0001R\u0015\u0010\u0096\u0002\u001a\u00030\u0092\u00018F¢\u0006\b\u001a\u0006\b\u0095\u0002\u0010ì\u0001R\u0015\u0010\u0098\u0002\u001a\u00030\u0092\u00018F¢\u0006\b\u001a\u0006\b\u0097\u0002\u0010ì\u0001R\u0015\u0010\u009a\u0002\u001a\u00030\u0092\u00018F¢\u0006\b\u001a\u0006\b\u0099\u0002\u0010ì\u0001R\u0015\u0010\u009c\u0002\u001a\u00030\u0092\u00018F¢\u0006\b\u001a\u0006\b\u009b\u0002\u0010ì\u0001R\u0015\u0010\u009e\u0002\u001a\u00030\u0092\u00018F¢\u0006\b\u001a\u0006\b\u009d\u0002\u0010ì\u0001R\u0015\u0010 \u0002\u001a\u00030\u0092\u00018F¢\u0006\b\u001a\u0006\b\u009f\u0002\u0010ì\u0001R\u0015\u0010¢\u0002\u001a\u00030\u0092\u00018F¢\u0006\b\u001a\u0006\b¡\u0002\u0010ì\u0001R\u0017\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u00018F¢\u0006\b\u001a\u0006\b£\u0002\u0010¤\u0002R\u0017\u0010½\u0001\u001a\u0005\u0018\u00010\u009f\u00018F¢\u0006\b\u001a\u0006\b¥\u0002\u0010¦\u0002R\u0019\u0010u\u001a\b\u0012\u0004\u0012\u00020t0D8F¢\u0006\b\u001a\u0006\b§\u0002\u0010¨\u0002R\u0019\u0010F\u001a\b\u0012\u0004\u0012\u00020E0D8F¢\u0006\b\u001a\u0006\b©\u0002\u0010¨\u0002R\u0017\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008c\u00018F¢\u0006\b\u001a\u0006\bª\u0002\u0010«\u0002R\u0015\u0010M\u001a\u0004\u0018\u00010L8F¢\u0006\b\u001a\u0006\b¬\u0002\u0010\u00ad\u0002R\u0015\u0010Q\u001a\u0004\u0018\u00010P8F¢\u0006\b\u001a\u0006\b®\u0002\u0010¯\u0002R\u0017\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009a\u00018F¢\u0006\b\u001a\u0006\b°\u0002\u0010±\u0002R\u0016\u0010³\u0002\u001a\u0004\u0018\u00010,8F¢\u0006\b\u001a\u0006\b²\u0002\u0010Æ\u0001R\u0014\u0010´\u0002\u001a\u00020<8F¢\u0006\b\u001a\u0006\b´\u0002\u0010µ\u0002R\u0017\u0010Ñ\u0001\u001a\u0005\u0018\u00010Ð\u00018F¢\u0006\b\u001a\u0006\b¶\u0002\u0010·\u0002R\u0017\u0010×\u0001\u001a\u0005\u0018\u00010Ö\u00018F¢\u0006\b\u001a\u0006\b¸\u0002\u0010¹\u0002R\u0016\u0010»\u0002\u001a\u0004\u0018\u00010,8F¢\u0006\b\u001a\u0006\bº\u0002\u0010Æ\u0001¨\u0006½\u0002"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketConfigurationAdapter;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/BaseCommerceRecyclerViewAdapter;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/NumberOfDaysDelegateAdapter$NumberOfDaysDelegateListener;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/NumberOfDaysTitleDelegateAdapter$NumberOfDaysDescriptionListener;", "Lcom/disney/wdpro/ticketcommerce/ui/delegates/ItemPickerDelegateAdapter$ItemPickerListener;", "Lcom/disney/wdpro/ticketcommerce/ui/delegates/ContinueButtonDelegateAdapter$ContinueButtonDelegateListener;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KCalendarDelegateAdapter$KCalendarDelegateListener;", "Lcom/disney/wdpro/ticketcommerce/ui/delegates/ImportantDetailsTitleDelegateAdapter$ImportantDetailsTitleDelegateListener;", "Lcom/disney/wdpro/ticketcommerce/ui/delegates/CalendarTitleDelegateAdapter$CalendarDescriptionListener;", "Lcom/disney/wdpro/ticketcommerce/ui/delegates/ImportantInformationDelegateAdapter$OnAvailCalendarLinkClickListener;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/ParkDelegateAdapter$ParkDelegateListener;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeDelegateAdapter$TicketTypeDelegateListener;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeWithParksViewDelegateAdapter$TicketTypeParkSelectionDelegateListener;", "Lcom/disney/wdpro/ticketcommerce/ui/delegates/KCalendarDrawerDelegateAdapter$CalendarTrayListener;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketConfigurationAdapter$KConfigureTicketsAdapterListener;", "listener", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "", "accessibilityPricePerDayText", "Ljava/util/Locale;", "locale", "Lcom/disney/wdpro/ticketcommerce/ui/util/provider/TicketCommerceResourceProvider;", "ticketCommerceResourceProvider", "Lcom/disney/wdpro/ticketcommerce/ui/managers/CouchbaseResourceManager;", "couchbaseResourceManager", "loadingMessage", "generalLoadingMessage", "selectNumberOfDaysHeaderTitle", "<init>", "(Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketConfigurationAdapter$KConfigureTicketsAdapterListener;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Ljava/lang/String;Ljava/util/Locale;Lcom/disney/wdpro/ticketcommerce/ui/util/provider/TicketCommerceResourceProvider;Lcom/disney/wdpro/ticketcommerce/ui/managers/CouchbaseResourceManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "initDelegateAdapters", "(Ljava/lang/String;Ljava/util/Locale;)V", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/ParkItem;", "selectedParkItem", "setSelectedParkItem", "(Lcom/disney/wdpro/ticketcommerce/ui/viewitems/ParkItem;)V", "unselectTicketTypeParks", "()V", "Lcom/disney/wdpro/ticketcommerce/ui/model/HeaderTitleAndDescriptionItem;", "titleAndDescriptionItem", "addTitleAndDescription", "(Lcom/disney/wdpro/ticketcommerce/ui/model/HeaderTitleAndDescriptionItem;)V", "Lcom/disney/wdpro/ticketcommerce/ui/model/ImportantInformationSectionItem;", "importantInformationSectionItem", "addImportantInformation", "(Lcom/disney/wdpro/ticketcommerce/ui/model/ImportantInformationSectionItem;)V", "Lcom/disney/wdpro/ticketcommerce/ui/model/ProductType;", "productType", "setProductType", "(Lcom/disney/wdpro/ticketcommerce/ui/model/ProductType;)V", "Lcom/disney/wdpro/ticketcommerce/mvp/models/AgeGroup;", TicketCommerceConstants.AGE_GROUP_OPTION_TYPE, "setAgeGroup", "(Lcom/disney/wdpro/ticketcommerce/mvp/models/AgeGroup;)V", "", "isPlusSignFocusedForItemPicker", "()Ljava/lang/Boolean;", "setPartyMixTitle", "setSelectedTicketTitleAndDescription", "selectedTicketTitleItem", "setSelectedTicketTitle", "updateSelectedTicketTitleAndDescription", "", "Lcom/disney/wdpro/ticketcommerce/ui/model/PricePerCountItem;", "pricePerCountItems", "setSelectedTicketPricePerCount", "(Ljava/util/List;)V", "updateSelectedTicketPricePerCount", "removeSelectedTicketPricePerCount", "removeAllViews", "Lcom/disney/wdpro/ticketcommerce/ui/model/KCalendarDrawerItem;", "calendarDrawerItem", "addCalendarDrawer", "(Lcom/disney/wdpro/ticketcommerce/ui/model/KCalendarDrawerItem;)V", "Lcom/disney/wdpro/ticketcommerce/ui/model/CalendarErrorDrawerItem;", "calendarErrorDrawerItem", "addCalendarErrorDrawer", "(Lcom/disney/wdpro/ticketcommerce/ui/model/CalendarErrorDrawerItem;)V", "updateCalendarDrawer", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeWithParksItem;", "ticketTypeWithParksItem", "hasParkSelected", "updateTicketTypeWithParks", "(Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeWithParksItem;Z)V", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/SelectTicketTypeItem;", "selectTicketTypeItem", "updateTicketTypes", "(Lcom/disney/wdpro/ticketcommerce/ui/viewitems/SelectTicketTypeItem;)V", "updateCalendarErrorDrawer", "updateCalendar", "headerTitleAndDescriptionItem", "addSelectTicketTypeTitleAndDescription", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TextItem;", "textItem", "addSelectTicketTypeInfo", "(Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TextItem;)V", "addSelectTicketTypeWithParks", "(Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeWithParksItem;)V", "getSelectTicketType", "()Lcom/disney/wdpro/ticketcommerce/ui/viewitems/SelectTicketTypeItem;", "addTicketTypes", "getTicketTypeWithParks", "()Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeWithParksItem;", "getTicketTypes", "removeSelectTicketTypeTitleAndDescription", "removeSelectTicketTypeInfo", "removeSelectTicketTypeWithParks", "removeSelectTicketType", "selectTicketTypeWithParks", "unselectTicketTypeWithParks", "Lcom/disney/wdpro/ticketcommerce/ui/model/PartyMixItem;", "partyMixItems", "setPartyMix", "Lcom/disney/wdpro/ticketcommerce/ui/model/CalendarTitleAndDescriptionItem;", "setCalendarTitle", "(Lcom/disney/wdpro/ticketcommerce/ui/model/CalendarTitleAndDescriptionItem;)V", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/NumberOfDaysItem;", "numberOfDaysItem", "addNumberOfDays", "(Lcom/disney/wdpro/ticketcommerce/ui/viewitems/NumberOfDaysItem;)V", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/ChangeParkItem;", "changeParkItem", "addParkSelection", "(Lcom/disney/wdpro/ticketcommerce/ui/viewitems/ChangeParkItem;)V", "removeViewsAfterParkSelection", "removeChangePark", "Lcom/disney/wdpro/ticketcommerce/ui/model/SubtotalItem;", "subtotalItem", "addSubtotal", "(Lcom/disney/wdpro/ticketcommerce/ui/model/SubtotalItem;)V", "updateSubtotal", "addDividingLine", "addParkDividingLine", "addNoMarginDividingLine", "Lcom/disney/wdpro/ticketcommerce/ui/model/CalendarItem;", "calendarItem", "addCalendar", "(Lcom/disney/wdpro/ticketcommerce/ui/model/CalendarItem;)V", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeItem;", "ticketTypeItem", "", "position", "onTicketTypeSelected", "(Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeItem;I)V", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/GeneralDynamicDescription;", "generalDynamicDescription", "onLearnMoreClicked", "(Lcom/disney/wdpro/commercecheckout/ui/mvp/model/GeneralDynamicDescription;)V", "Lcom/disney/wdpro/ticketcommerce/ui/model/ContinueButtonItem;", "continueButtonItem", "addContinueButton", "(Lcom/disney/wdpro/ticketcommerce/ui/model/ContinueButtonItem;)V", "updateContinueButton", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/DayItem;", "dayItem", "onDaySelected", "(Lcom/disney/wdpro/ticketcommerce/ui/viewitems/DayItem;I)V", "parkItem", "onParkSelected", "(Lcom/disney/wdpro/ticketcommerce/ui/viewitems/ParkItem;I)V", "value", "onItemPickerValueChanged", "(II)V", "updatePartyMix", "onClickNumberOfDaysDescription", "onSelectNumberOfDaysAnimationEnd", "(I)V", "onContinueButtonSelected", "onImportantDetailsTitleSelected", "Lcom/disney/wdpro/ticketcommerce/ui/model/DisplayAlertTitleItem;", "displayAlertTitleItem", "displayAlert", "displayAlertPartyMixMaxTicket", "(Lcom/disney/wdpro/ticketcommerce/ui/model/DisplayAlertTitleItem;Z)V", "Ljava/util/Calendar;", "calendar", "onCalendarDateSelected", "(Ljava/util/Calendar;)V", "onChangedMonth", "Lcom/disney/wdpro/ticketcommerce/ui/model/ImportantDetailsTitleItem;", "importantDetailsTitleItem", "addImportantDetailsTitle", "(Lcom/disney/wdpro/ticketcommerce/ui/model/ImportantDetailsTitleItem;)V", "selectedDayItem", "setSelectedDayItem", "(Lcom/disney/wdpro/ticketcommerce/ui/viewitems/DayItem;)V", "getSelectedParkItem", "()Lcom/disney/wdpro/ticketcommerce/ui/viewitems/ParkItem;", "removeContinueButtonItem", "removeCurrentSelectedTitle", "removeLastNoMarginDivideLine", "getNumberOfDaysTitleAndDescription", "()Lcom/disney/wdpro/ticketcommerce/ui/model/HeaderTitleAndDescriptionItem;", "getChangeParkTitleAndDescription", "getImportantDetailsTitle", "()Lcom/disney/wdpro/ticketcommerce/ui/model/ImportantDetailsTitleItem;", "getImportantInformationSectionItem", "()Lcom/disney/wdpro/ticketcommerce/ui/model/ImportantInformationSectionItem;", "requestAccessibilityFocusForCalendarTitle", DescriptionInteractorImpl.TYPE_LINK, "onTapLowestPrice", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/ticketcommerce/ui/model/TaxItem;", "taxItem", "addTax", "(Lcom/disney/wdpro/ticketcommerce/ui/model/TaxItem;)V", "updateTax", "removeTax", "Lcom/disney/wdpro/ticketcommerce/ui/model/CurrentSelectionSubtotalItem;", "currentSelectionSubtotalItem", "addCurrentSelectionSubtotal", "(Lcom/disney/wdpro/ticketcommerce/ui/model/CurrentSelectionSubtotalItem;)V", "updateCurrentSelectionSubtotal", "removeCurrentSelectionSubtotal", "removeLastDividingLine", "addDividingLineAfterTaxItem", "removeSelectedTicketNameAndValidDate", "removeCalendarDrawer", "removeCalendarErrorDrawer", "removeCalendar", "removeCalendarTitle", "removeViewsBelowNumberOfDays", "removeViewsBelowCalendar", "removeViewsBelowTicketTypes", "index", "removeElement", "showLoader", "showGeneralLoader", "hideLoader", "getHeaderImagePosition", "()I", "url", "ctaText", "onAvailCalendarLinkClicked", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/ticketcommerce/ui/model/HeaderImageItem;", "headerImageItem", "addHeader", "(Lcom/disney/wdpro/ticketcommerce/ui/model/HeaderImageItem;)V", "onCalendarLinkClicked", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketConfigurationAdapter$KConfigureTicketsAdapterListener;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/ticketcommerce/ui/util/provider/TicketCommerceResourceProvider;", "Lcom/disney/wdpro/ticketcommerce/ui/managers/CouchbaseResourceManager;", "Ljava/lang/String;", "lastPartyMixItem", "Lcom/disney/wdpro/ticketcommerce/ui/model/PartyMixItem;", "Lcom/disney/wdpro/ticketcommerce/ui/delegates/ContinueButtonDelegateAdapter;", "continueButtonDelegateAdapter", "Lcom/disney/wdpro/ticketcommerce/ui/delegates/ContinueButtonDelegateAdapter;", "Lcom/disney/wdpro/ticketcommerce/ui/delegates/CalendarTitleDelegateAdapter;", "calendarTitleDelegateAdapter", "Lcom/disney/wdpro/ticketcommerce/ui/delegates/CalendarTitleDelegateAdapter;", "Lcom/disney/wdpro/ticketcommerce/ui/model/ParkAdapterOptions;", "parkAdapterOptions", "Lcom/disney/wdpro/ticketcommerce/ui/model/ParkAdapterOptions;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeDelegateAdapter;", "kTicketTypeDelegateAdapter", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeDelegateAdapter;", "Lcom/disney/wdpro/ticketcommerce/ui/delegates/ItemPickerDelegateAdapter;", "itemPickerDelegateAdapter", "Lcom/disney/wdpro/ticketcommerce/ui/delegates/ItemPickerDelegateAdapter;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/VistaLoaderAdapter;", "Lcom/disney/wdpro/commons/adapter/g;", "vistaLoaderAdapter", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/VistaLoaderAdapter;", "vistaGeneralLoaderAdapter", "getCalendarTitlePosition", "calendarTitlePosition", "getCalendarPosition", "calendarPosition", "getChangeParkTitleAndDescriptionPosition", "changeParkTitleAndDescriptionPosition", "getPartyMixLastPosition", "partyMixLastPosition", "getPartyMixMaximumAlertPosition", "partyMixMaximumAlertPosition", "getPartyMixPosition", "partyMixPosition", "getTicketNameAndValidDatePosition", "ticketNameAndValidDatePosition", "getSelectTicketTypeTitlePosition", "selectTicketTypeTitlePosition", "getSubtotalItem", "()Lcom/disney/wdpro/ticketcommerce/ui/model/SubtotalItem;", "getSelectedDayItem", "()Lcom/disney/wdpro/ticketcommerce/ui/viewitems/DayItem;", "getPartyMixItems", "()Ljava/util/List;", "getPricePerCountItems", "getCalendarItem", "()Lcom/disney/wdpro/ticketcommerce/ui/model/CalendarItem;", "getCalendarDrawerItem", "()Lcom/disney/wdpro/ticketcommerce/ui/model/KCalendarDrawerItem;", "getCalendarErrorDrawerItem", "()Lcom/disney/wdpro/ticketcommerce/ui/model/CalendarErrorDrawerItem;", "getContinueButtonItem", "()Lcom/disney/wdpro/ticketcommerce/ui/model/ContinueButtonItem;", "getCurrentSelectedTitle", "currentSelectedTitle", "isSelectedTicketPricePerCountAdded", "()Z", "getTaxItem", "()Lcom/disney/wdpro/ticketcommerce/ui/model/TaxItem;", "getCurrentSelectionSubtotalItem", "()Lcom/disney/wdpro/ticketcommerce/ui/model/CurrentSelectionSubtotalItem;", "getSelectedTicketNameAndValidDate", "selectedTicketNameAndValidDate", "KConfigureTicketsAdapterListener", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKTicketConfigurationAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KTicketConfigurationAdapter.kt\ncom/disney/wdpro/ticketcommerce/ui/adapters/KTicketConfigurationAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1105:1\n1#2:1106\n1869#3,2:1107\n1869#3,2:1109\n*S KotlinDebug\n*F\n+ 1 KTicketConfigurationAdapter.kt\ncom/disney/wdpro/ticketcommerce/ui/adapters/KTicketConfigurationAdapter\n*L\n403#1:1107,2\n764#1:1109,2\n*E\n"})
public final class KTicketConfigurationAdapter extends BaseCommerceRecyclerViewAdapter implements NumberOfDaysDelegateAdapter.NumberOfDaysDelegateListener, NumberOfDaysTitleDelegateAdapter.NumberOfDaysDescriptionListener, ItemPickerDelegateAdapter.ItemPickerListener, ContinueButtonDelegateAdapter.ContinueButtonDelegateListener, KCalendarDelegateAdapter.KCalendarDelegateListener, ImportantDetailsTitleDelegateAdapter.ImportantDetailsTitleDelegateListener, CalendarTitleDelegateAdapter.CalendarDescriptionListener, ImportantInformationDelegateAdapter.OnAvailCalendarLinkClickListener, ParkDelegateAdapter.ParkDelegateListener, KTicketTypeDelegateAdapter.TicketTypeDelegateListener, KTicketTypeWithParksViewDelegateAdapter.TicketTypeParkSelectionDelegateListener, KCalendarDrawerDelegateAdapter.CalendarTrayListener {

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @Nullable
    private CalendarTitleDelegateAdapter calendarTitleDelegateAdapter;

    @NotNull
    private final ContinueButtonDelegateAdapter continueButtonDelegateAdapter;

    @NotNull
    private final CouchbaseResourceManager couchbaseResourceManager;

    @NotNull
    private final String generalLoadingMessage;

    @Nullable
    private ItemPickerDelegateAdapter itemPickerDelegateAdapter;

    @Nullable
    private KTicketTypeDelegateAdapter kTicketTypeDelegateAdapter;

    @Nullable
    private PartyMixItem lastPartyMixItem;

    @NotNull
    private final KConfigureTicketsAdapterListener listener;

    @NotNull
    private final String loadingMessage;

    @NotNull
    private final ParkAdapterOptions parkAdapterOptions;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @NotNull
    private final String selectNumberOfDaysHeaderTitle;

    @Nullable
    private final TicketCommerceResourceProvider ticketCommerceResourceProvider;

    @NotNull
    private final x time;
    private VistaLoaderAdapter<com.disney.wdpro.commons.adapter.g> vistaGeneralLoaderAdapter;
    private VistaLoaderAdapter<com.disney.wdpro.commons.adapter.g> vistaLoaderAdapter;

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0017H&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0019H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001cH&J\b\u0010\u001d\u001a\u00020\u0003H&J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020 H&J\b\u0010!\u001a\u00020\u0003H&J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020 H&J\u0018\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u0017H&J\u0018\u0010'\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u0017H&J\u0018\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u0017H&J\u0010\u0010+\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u0017H&¨\u0006,À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketConfigurationAdapter$KConfigureTicketsAdapterListener;", "", "onNumberOfDaysSelected", "", "dayItem", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/DayItem;", "onTicketTypeSelected", "ticketTypeItem", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeItem;", "onLearnMoreClicked", "generalDynamicDescription", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/GeneralDynamicDescription;", "onParkSelected", "parkItem", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/ParkItem;", "onNumberOfDaysDescriptionSelected", "onItemPickerValueChanged", "item", "Lcom/disney/wdpro/ticketcommerce/ui/model/PartyMixItem;", "value", "", "onLowestPriceSelected", DescriptionInteractorImpl.TYPE_LINK, "", "onCardAnimationFinished", "Lcom/disney/wdpro/ticketcommerce/ui/model/ProductType;", "onSelectNumberOfDaysAnimationEnd", "headerTitleAndDescriptionItem", "Lcom/disney/wdpro/ticketcommerce/ui/model/HeaderTitleAndDescriptionItem;", "onContinueButtonSelected", "onCalendarDateSelected", "date", "Ljava/util/Calendar;", "onImportantDetailsSelected", "onChangedMonth", "calendar", "onBlockoutDatesApplyClicked", "offerName", "description", "onBlockoutDatesLinkClicked", "onAvailCalendarLinkClicked", "url", "ctaText", "onTrayLinkClicked", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface KConfigureTicketsAdapterListener {
        void onAvailCalendarLinkClicked(@NotNull String url, @NotNull String ctaText);

        void onBlockoutDatesApplyClicked(@NotNull String offerName, @NotNull String description);

        void onBlockoutDatesLinkClicked(@NotNull String offerName, @NotNull String description);

        void onCalendarDateSelected(@NotNull Calendar date);

        void onCardAnimationFinished(@NotNull ProductType item);

        void onChangedMonth(@NotNull Calendar calendar);

        void onContinueButtonSelected();

        void onImportantDetailsSelected();

        void onItemPickerValueChanged(@NotNull PartyMixItem item, int value);

        void onLearnMoreClicked(@NotNull GeneralDynamicDescription generalDynamicDescription);

        void onLowestPriceSelected(@NotNull String link);

        void onNumberOfDaysDescriptionSelected(@Nullable GeneralDynamicDescription generalDynamicDescription);

        void onNumberOfDaysSelected(@NotNull DayItem dayItem);

        void onParkSelected(@Nullable ParkItem parkItem);

        void onSelectNumberOfDaysAnimationEnd(@NotNull HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem);

        void onTicketTypeSelected(@NotNull TicketTypeItem ticketTypeItem);

        void onTrayLinkClicked(@NotNull String url);
    }

    public KTicketConfigurationAdapter(@NotNull KConfigureTicketsAdapterListener kConfigureTicketsAdapterListener, @NotNull x xVar, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull String str, @NotNull Locale locale, @Nullable TicketCommerceResourceProvider ticketCommerceResourceProvider, @NotNull CouchbaseResourceManager couchbaseResourceManager, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(kConfigureTicketsAdapterListener, "listener");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(str, "accessibilityPricePerDayText");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(couchbaseResourceManager, "couchbaseResourceManager");
        Intrinsics.checkNotNullParameter(str2, "loadingMessage");
        Intrinsics.checkNotNullParameter(str3, "generalLoadingMessage");
        Intrinsics.checkNotNullParameter(str4, "selectNumberOfDaysHeaderTitle");
        this.listener = kConfigureTicketsAdapterListener;
        this.time = xVar;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.ticketCommerceResourceProvider = ticketCommerceResourceProvider;
        this.couchbaseResourceManager = couchbaseResourceManager;
        this.loadingMessage = str2;
        this.generalLoadingMessage = str3;
        this.selectNumberOfDaysHeaderTitle = str4;
        this.parkAdapterOptions = new ParkAdapterOptions(true, false, false, 4, null);
        com.google.common.base.s.u(kConfigureTicketsAdapterListener, "listener must not be null", new Object[0]);
        this.continueButtonDelegateAdapter = new ContinueButtonDelegateAdapter(this);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters = new m1(0, 1, (DefaultConstructorMarker) null);
        initDelegateAdapters(str, locale);
    }

    private final void initDelegateAdapters(String accessibilityPricePerDayText, Locale locale) {
        VistaLoaderAdapter<com.disney.wdpro.commons.adapter.g> vistaLoaderAdapter;
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = new m1(0, 1, (DefaultConstructorMarker) null);
        NumberOfDaysTitleDelegateAdapter numberOfDaysTitleDelegateAdapter = new NumberOfDaysTitleDelegateAdapter(this, this.selectNumberOfDaysHeaderTitle);
        ParkTitleDelegateAdapter parkTitleDelegateAdapter = new ParkTitleDelegateAdapter();
        this.calendarTitleDelegateAdapter = new CalendarTitleDelegateAdapter(this, this.couchbaseResourceManager);
        KCalendarDrawerDelegateAdapter kCalendarDrawerDelegateAdapter = new KCalendarDrawerDelegateAdapter(this);
        KCalendarErrorDrawerDelegateAdapter kCalendarErrorDrawerDelegateAdapter = new KCalendarErrorDrawerDelegateAdapter(this.couchbaseResourceManager);
        this.itemPickerDelegateAdapter = new ItemPickerDelegateAdapter(this, locale);
        KPricePerCountDelegateAdapter kPricePerCountDelegateAdapter = new KPricePerCountDelegateAdapter(this.couchbaseResourceManager);
        CurrentSelectionSubtotalDelegateAdapter currentSelectionSubtotalDelegateAdapter = new CurrentSelectionSubtotalDelegateAdapter();
        SubtotalDelegateAdapter subtotalDelegateAdapter = new SubtotalDelegateAdapter();
        TaxDelegateAdapter taxDelegateAdapter = new TaxDelegateAdapter();
        this.kTicketTypeDelegateAdapter = this.ticketCommerceResourceProvider != null ? new KTicketTypeDelegateAdapter(this) : null;
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.HEADER_IMAGE_ITEM, new HeaderImageDelegateAdapter());
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.IMPORTANT_INFORMATION_SECTION_ITEM, new ImportantInformationDelegateAdapter(this, false));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.NUMBER_OF_DAYS_TITLE_AND_DESCRIPTION, numberOfDaysTitleDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.NUMBER_OF_DAYS_ITEM, new NumberOfDaysDelegateAdapter(this, this.ticketCommerceResourceProvider, this.couchbaseResourceManager, R.dimen.margin_medium, R.dimen.margin_large));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(15, new com.disney.wdpro.commons.adapter.f(R.layout.dividing_line_no_margin));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.PARK_TITLE_AND_DESCRIPTION, parkTitleDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.PARK_ITEM, new ParkDelegateAdapter(this, this.ticketCommerceResourceProvider, this.parkAdapterOptions, this.time));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(2, new com.disney.wdpro.commons.adapter.f(R.layout.dividing_line_no_margin));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(11, new NoMarginDividingLineDelegateAdapter());
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.CALENDAR_TITLE_AND_DESCRIPTION, this.calendarTitleDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(5, new KCalendarDelegateAdapter(this, this.time, this.remoteConfiguration, this.appVersionUtils, accessibilityPricePerDayText, false));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.SELECT_TICKET_TYPE_INFO_ITEM, new NonUrgentInfoDelegateAdapter());
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.SELECT_TICKET_TYPE_TITLE_AND_DESCRIPTION, new HeaderTitleAndDescriptionDelegateAdapter(R.layout.item_header_text_and_description));
        m1 m1Var = ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters;
        TicketCommerceResourceProvider ticketCommerceResourceProvider = this.ticketCommerceResourceProvider;
        m1Var.k(RecyclerViewConstants.SELECT_TICKET_TYPE_WITH_PARKS_ITEM, ticketCommerceResourceProvider != null ? new KTicketTypeWithParksViewDelegateAdapter(this, ticketCommerceResourceProvider, this.time) : null);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.SELECT_TICKET_TYPE_ITEM, this.kTicketTypeDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.CALENDAR_ERROR_DRAWER_ITEM, kCalendarErrorDrawerDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(9, kCalendarDrawerDelegateAdapter);
        ImportantDetailsTitleDelegateAdapter importantDetailsTitleDelegateAdapter = new ImportantDetailsTitleDelegateAdapter(this);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.IMPORTANT_TICKET_DETAILS, importantDetailsTitleDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(3, new HeaderTitleAndDescriptionDelegateAdapter(R.layout.item_header_text_and_description));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(4, this.itemPickerDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.PARTY_MIX_MAXIMUM_ALERT_ITEM, new DisplayAlertTitleDelegateAdapter(R.layout.item_display_alert));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.SELECTED_TICKET_TITLE, new HeaderTitleAndDescriptionDelegateAdapter(R.layout.item_header_text_and_description));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.SELECTED_TICKET_TITLE, new HeaderTitleAndDescriptionDelegateAdapter(R.layout.item_header_text_and_description));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.SELECTED_TICKET_NAME_AND_VALID_DATE, new CurrentSelectionTitleAndDescriptionDelegateAdapter(R.layout.sales_item_selected_ticket_title_and_description));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT, kPricePerCountDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(8, currentSelectionSubtotalDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(13, taxDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(6, subtotalDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(7, this.continueButtonDelegateAdapter);
        this.vistaLoaderAdapter = new VistaLoaderAdapter<>(R.layout.item_vista_loader, this.loadingMessage, KTicketConfigurationAdapter.class.getSimpleName());
        this.vistaGeneralLoaderAdapter = new VistaLoaderAdapter<>(R.layout.item_vista_loader, this.generalLoadingMessage, KTicketConfigurationAdapter.class.getSimpleName());
        m1 m1Var2 = ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters;
        VistaLoaderAdapter<com.disney.wdpro.commons.adapter.g> vistaLoaderAdapter2 = this.vistaLoaderAdapter;
        if (vistaLoaderAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vistaLoaderAdapter");
            vistaLoaderAdapter2 = null;
        }
        m1Var2.k(10, vistaLoaderAdapter2);
        m1 m1Var3 = ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters;
        VistaLoaderAdapter<com.disney.wdpro.commons.adapter.g> vistaLoaderAdapter3 = this.vistaGeneralLoaderAdapter;
        if (vistaLoaderAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vistaGeneralLoaderAdapter");
            vistaLoaderAdapter = null;
        } else {
            vistaLoaderAdapter = vistaLoaderAdapter3;
        }
        m1Var3.k(RecyclerViewConstants.GENERAL_LOADER_ITEM, vistaLoaderAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.IMPORTANT_INFORMATION_SECTION_ITEM, new ImportantInformationDelegateAccessibilityAdapter());
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.NUMBER_OF_DAYS_TITLE_AND_DESCRIPTION, numberOfDaysTitleDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.PARK_TITLE_AND_DESCRIPTION, parkTitleDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(9, kCalendarDrawerDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.CALENDAR_ERROR_DRAWER_ITEM, kCalendarErrorDrawerDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.CALENDAR_TITLE_AND_DESCRIPTION, this.calendarTitleDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.IMPORTANT_TICKET_DETAILS, importantDetailsTitleDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(4, this.itemPickerDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.SELECTED_TICKET_NAME_AND_VALID_DATE, new CurrentSelectionsAccessibilityAdapter());
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT, kPricePerCountDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(8, currentSelectionSubtotalDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(13, taxDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(6, subtotalDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(7, this.continueButtonDelegateAdapter);
    }

    private final void setSelectedParkItem(ParkItem selectedParkItem) {
        int iIndexOf = indexOf(RecyclerViewConstants.PARK_ITEM);
        Object obj = ((com.disney.wdpro.commons.adapter.e) this).items.get(iIndexOf);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.ticketcommerce.ui.viewitems.ChangeParkItem");
        for (ParkItem parkItem : ((ChangeParkItem) obj).getParkItemList()) {
            if (parkItem.isSelected()) {
                parkItem.setSelected(false);
            }
            if (Intrinsics.areEqual(parkItem, selectedParkItem)) {
                parkItem.setSelected(true);
            }
        }
        notifyItemChanged(iIndexOf);
    }

    private final void unselectTicketTypeParks() {
        int iIndexOf = indexOf(RecyclerViewConstants.SELECT_TICKET_TYPE_WITH_PARKS_ITEM);
        Object obj = ((com.disney.wdpro.commons.adapter.e) this).items.get(iIndexOf);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.ticketcommerce.ui.viewitems.TicketTypeWithParksItem");
        Iterator<ParkItem> it = ((TicketTypeWithParksItem) obj).getParkItemList().iterator();
        while (it.hasNext()) {
            it.next().setSelected(false);
        }
        notifyItemChanged(iIndexOf);
    }

    public final void addCalendar(@Nullable CalendarItem calendarItem) {
        addViewTypeOnceAndNotify(calendarItem);
    }

    public final void addCalendarDrawer(@Nullable KCalendarDrawerItem calendarDrawerItem) {
        addViewTypeOnceAndNotify(calendarDrawerItem);
    }

    public final void addCalendarErrorDrawer(@Nullable CalendarErrorDrawerItem calendarErrorDrawerItem) {
        addViewTypeOnceAndNotify(calendarErrorDrawerItem);
    }

    public final void addContinueButton(@Nullable ContinueButtonItem continueButtonItem) {
        addViewTypeOnceAndNotify(continueButtonItem);
    }

    public final void addCurrentSelectionSubtotal(@Nullable CurrentSelectionSubtotalItem currentSelectionSubtotalItem) {
        addViewTypeOnceAndNotify(currentSelectionSubtotalItem);
    }

    public final void addDividingLine() {
        addViewTypeOnceAndNotify(new DivideLineItem());
    }

    public final void addDividingLineAfterTaxItem() {
        addViewTypeOnceAndNotify(new DivideLineItem());
    }

    public final void addHeader(@Nullable HeaderImageItem headerImageItem) {
        if (indexOf(RecyclerViewConstants.HEADER_IMAGE_ITEM) == -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(0, headerImageItem);
            notifyItemInserted(0);
        }
    }

    public final void addImportantDetailsTitle(@Nullable ImportantDetailsTitleItem importantDetailsTitleItem) {
        addViewTypeOnceAndNotify(importantDetailsTitleItem);
    }

    public final void addImportantInformation(@Nullable ImportantInformationSectionItem importantInformationSectionItem) {
        notifyDataSetChanged();
        addViewTypeOnceAndNotify(importantInformationSectionItem);
    }

    public final void addNoMarginDividingLine() {
        addViewTypeOnceAndNotify(new NoMarginDivideLineItem());
    }

    public final void addNumberOfDays(@Nullable NumberOfDaysItem numberOfDaysItem) {
        if (numberOfDaysItem != null) {
            addViewTypeOnceAndNotify(numberOfDaysItem);
        }
    }

    public final void addParkDividingLine() {
        DivideLineItem divideLineItem = new DivideLineItem();
        divideLineItem.setViewType(15);
        addViewTypeOnceAndNotify(divideLineItem);
    }

    public final void addParkSelection(@Nullable ChangeParkItem changeParkItem) {
        int iIndexOf = indexOf(RecyclerViewConstants.PARK_ITEM);
        if (changeParkItem == null || indexOf(iIndexOf) != -1) {
            return;
        }
        addViewTypeOnceAndNotify(changeParkItem);
    }

    public final void addSelectTicketTypeInfo(@NotNull TextItem textItem) {
        Intrinsics.checkNotNullParameter(textItem, "textItem");
        int iIndexOf = indexOf(RecyclerViewConstants.SELECT_TICKET_TYPE_TITLE_AND_DESCRIPTION);
        if (iIndexOf != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(iIndexOf + 1, textItem);
            notifyItemInserted(iIndexOf);
        }
    }

    public final void addSelectTicketTypeTitleAndDescription(@Nullable HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        addViewTypeOnceAndNotify(headerTitleAndDescriptionItem);
    }

    public final void addSelectTicketTypeWithParks(@Nullable TicketTypeWithParksItem ticketTypeWithParksItem) {
        int iIndexOf = indexOf(RecyclerViewConstants.SELECT_TICKET_TYPE_TITLE_AND_DESCRIPTION);
        if (iIndexOf != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(iIndexOf + 1, ticketTypeWithParksItem);
            notifyItemInserted(iIndexOf);
        }
    }

    public final void addSubtotal(@Nullable SubtotalItem subtotalItem) {
        int iIndexOf = indexOf(7);
        if (iIndexOf == -1) {
            iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.size();
        }
        ((com.disney.wdpro.commons.adapter.e) this).items.add(iIndexOf, subtotalItem);
        notifyItemInserted(iIndexOf);
    }

    public final void addTax(@Nullable TaxItem taxItem) {
        addViewTypeOnceAndNotify(taxItem);
    }

    public final void addTicketTypes(@Nullable SelectTicketTypeItem selectTicketTypeItem) {
        addViewTypeOnceAndNotify(selectTicketTypeItem);
    }

    public final void addTitleAndDescription(@Nullable HeaderTitleAndDescriptionItem titleAndDescriptionItem) {
        notifyDataSetChanged();
        addViewTypeOnceAndNotify(titleAndDescriptionItem);
    }

    public final void displayAlertPartyMixMaxTicket(@NotNull DisplayAlertTitleItem displayAlertTitleItem, boolean displayAlert) {
        Intrinsics.checkNotNullParameter(displayAlertTitleItem, "displayAlertTitleItem");
        int iIndexOf = indexOf(displayAlertTitleItem.getViewType());
        if (displayAlert && iIndexOf == -1) {
            addViewTypeOnceAndNotify(getPartyMixLastPosition() + 1, displayAlertTitleItem);
        } else {
            if (displayAlert || iIndexOf == -1) {
                return;
            }
            ((com.disney.wdpro.commons.adapter.e) this).items.remove(iIndexOf);
            notifyItemRemoved(iIndexOf);
        }
    }

    @Nullable
    public final KCalendarDrawerItem getCalendarDrawerItem() {
        return (KCalendarDrawerItem) getViewTypeByPosition(indexOf(9));
    }

    @Nullable
    public final CalendarErrorDrawerItem getCalendarErrorDrawerItem() {
        return (CalendarErrorDrawerItem) getViewTypeByPosition(indexOf(RecyclerViewConstants.CALENDAR_ERROR_DRAWER_ITEM));
    }

    @Nullable
    public final CalendarItem getCalendarItem() {
        return (CalendarItem) getViewTypeByPosition(indexOf(5));
    }

    public final int getCalendarPosition() {
        return indexOf(5);
    }

    public final int getCalendarTitlePosition() {
        return indexOf(RecyclerViewConstants.CALENDAR_TITLE_AND_DESCRIPTION);
    }

    @Nullable
    public final HeaderTitleAndDescriptionItem getChangeParkTitleAndDescription() {
        return (HeaderTitleAndDescriptionItem) getViewTypeByPosition(indexOf(RecyclerViewConstants.PARK_TITLE_AND_DESCRIPTION));
    }

    public final int getChangeParkTitleAndDescriptionPosition() {
        return indexOf(RecyclerViewConstants.PARK_TITLE_AND_DESCRIPTION);
    }

    @Nullable
    public final ContinueButtonItem getContinueButtonItem() {
        return (ContinueButtonItem) getViewTypeByPosition(indexOf(7));
    }

    @Nullable
    public final HeaderTitleAndDescriptionItem getCurrentSelectedTitle() {
        return (HeaderTitleAndDescriptionItem) getViewTypeByPosition(indexOf(RecyclerViewConstants.SELECTED_TICKET_TITLE));
    }

    @Nullable
    public final CurrentSelectionSubtotalItem getCurrentSelectionSubtotalItem() {
        return (CurrentSelectionSubtotalItem) getViewTypeByPosition(indexOf(8));
    }

    public final int getHeaderImagePosition() {
        return indexOf(RecyclerViewConstants.HEADER_IMAGE_ITEM);
    }

    @Nullable
    public final ImportantDetailsTitleItem getImportantDetailsTitle() {
        return (ImportantDetailsTitleItem) getViewTypeByPosition(indexOf(RecyclerViewConstants.IMPORTANT_TICKET_DETAILS));
    }

    @Nullable
    public final ImportantInformationSectionItem getImportantInformationSectionItem() {
        return (ImportantInformationSectionItem) getViewTypeByPosition(indexOf(RecyclerViewConstants.IMPORTANT_INFORMATION_SECTION_ITEM));
    }

    @Nullable
    public final HeaderTitleAndDescriptionItem getNumberOfDaysTitleAndDescription() {
        return (HeaderTitleAndDescriptionItem) getViewTypeByPosition(indexOf(RecyclerViewConstants.NUMBER_OF_DAYS_TITLE_AND_DESCRIPTION));
    }

    @NotNull
    public final List<PartyMixItem> getPartyMixItems() {
        ArrayList arrayList = new ArrayList();
        for (com.disney.wdpro.commons.adapter.g gVar : ((com.disney.wdpro.commons.adapter.e) this).items) {
            if (gVar.getViewType() == 4) {
                Intrinsics.checkNotNull(gVar, "null cannot be cast to non-null type com.disney.wdpro.ticketcommerce.ui.model.PartyMixItem");
                arrayList.add((PartyMixItem) gVar);
            }
        }
        return arrayList;
    }

    public final int getPartyMixLastPosition() {
        return ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(this.lastPartyMixItem);
    }

    public final int getPartyMixMaximumAlertPosition() {
        return indexOf(RecyclerViewConstants.PARTY_MIX_MAXIMUM_ALERT_ITEM);
    }

    public final int getPartyMixPosition() {
        return indexOf(4);
    }

    @NotNull
    public final List<PricePerCountItem> getPricePerCountItems() {
        ArrayList arrayList = new ArrayList();
        for (com.disney.wdpro.commons.adapter.g gVar : ((com.disney.wdpro.commons.adapter.e) this).items) {
            if (gVar.getViewType() == 206) {
                Intrinsics.checkNotNull(gVar, "null cannot be cast to non-null type com.disney.wdpro.ticketcommerce.ui.model.PricePerCountItem");
                arrayList.add((PricePerCountItem) gVar);
            }
        }
        return arrayList;
    }

    @Nullable
    public final SelectTicketTypeItem getSelectTicketType() {
        return (SelectTicketTypeItem) getViewTypeByPosition(indexOf(RecyclerViewConstants.SELECT_TICKET_TYPE_ITEM));
    }

    public final int getSelectTicketTypeTitlePosition() {
        return indexOf(RecyclerViewConstants.SELECT_TICKET_TYPE_TITLE_AND_DESCRIPTION);
    }

    @Nullable
    public final DayItem getSelectedDayItem() {
        int iIndexOf = indexOf(RecyclerViewConstants.NUMBER_OF_DAYS_ITEM);
        if (iIndexOf == -1) {
            return null;
        }
        Object obj = ((com.disney.wdpro.commons.adapter.e) this).items.get(iIndexOf);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.ticketcommerce.ui.viewitems.NumberOfDaysItem");
        for (DayItem dayItem : ((NumberOfDaysItem) obj).getDayItemList()) {
            if (dayItem.isSelected()) {
                return dayItem;
            }
        }
        return null;
    }

    @Nullable
    public final ParkItem getSelectedParkItem() {
        int iIndexOf = indexOf(RecyclerViewConstants.SELECT_TICKET_TYPE_WITH_PARKS_ITEM);
        if (iIndexOf == -1) {
            return null;
        }
        for (ParkItem parkItem : ((TicketTypeWithParksItem) getViewTypeByPosition(iIndexOf)).getParkItemList()) {
            if (parkItem.isSelected()) {
                return parkItem;
            }
        }
        return null;
    }

    @Nullable
    public final HeaderTitleAndDescriptionItem getSelectedTicketNameAndValidDate() {
        return (HeaderTitleAndDescriptionItem) getViewTypeByPosition(indexOf(RecyclerViewConstants.SELECTED_TICKET_NAME_AND_VALID_DATE));
    }

    @Nullable
    public final SubtotalItem getSubtotalItem() {
        return (SubtotalItem) getViewTypeByPosition(indexOf(6));
    }

    @Nullable
    public final TaxItem getTaxItem() {
        return (TaxItem) getViewTypeByPosition(indexOf(13));
    }

    public final int getTicketNameAndValidDatePosition() {
        return indexOf(RecyclerViewConstants.SELECTED_TICKET_NAME_AND_VALID_DATE);
    }

    @Nullable
    public final TicketTypeWithParksItem getTicketTypeWithParks() {
        return (TicketTypeWithParksItem) getViewTypeByPosition(indexOf(RecyclerViewConstants.SELECT_TICKET_TYPE_WITH_PARKS_ITEM));
    }

    @Nullable
    public final SelectTicketTypeItem getTicketTypes() {
        return (SelectTicketTypeItem) getViewTypeByPosition(indexOf(RecyclerViewConstants.SELECT_TICKET_TYPE_ITEM));
    }

    public final void hideLoader() {
        int iIndexOf = indexOf(10);
        VistaLoaderAdapter<com.disney.wdpro.commons.adapter.g> vistaLoaderAdapter = null;
        if (iIndexOf != -1) {
            VistaLoaderAdapter<com.disney.wdpro.commons.adapter.g> vistaLoaderAdapter2 = this.vistaLoaderAdapter;
            if (vistaLoaderAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vistaLoaderAdapter");
                vistaLoaderAdapter2 = null;
            }
            vistaLoaderAdapter2.stopVistaSpinner();
            ((com.disney.wdpro.commons.adapter.e) this).items.remove(iIndexOf);
            notifyItemRemoved(iIndexOf);
        }
        int iIndexOf2 = indexOf(RecyclerViewConstants.GENERAL_LOADER_ITEM);
        if (iIndexOf2 != -1) {
            VistaLoaderAdapter<com.disney.wdpro.commons.adapter.g> vistaLoaderAdapter3 = this.vistaGeneralLoaderAdapter;
            if (vistaLoaderAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vistaGeneralLoaderAdapter");
            } else {
                vistaLoaderAdapter = vistaLoaderAdapter3;
            }
            vistaLoaderAdapter.stopVistaSpinner();
            ((com.disney.wdpro.commons.adapter.e) this).items.remove(iIndexOf2);
            notifyItemRemoved(iIndexOf2);
        }
    }

    @Nullable
    public final Boolean isPlusSignFocusedForItemPicker() {
        ItemPickerDelegateAdapter itemPickerDelegateAdapter = this.itemPickerDelegateAdapter;
        if (itemPickerDelegateAdapter != null) {
            return Boolean.valueOf(itemPickerDelegateAdapter.isPlusSignFocusedForItemPicker());
        }
        return null;
    }

    public final boolean isSelectedTicketPricePerCountAdded() {
        return getViewTypeByPosition(indexOf(RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT)) != null;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.delegates.ImportantInformationDelegateAdapter.OnAvailCalendarLinkClickListener
    public void onAvailCalendarLinkClicked(@NotNull String url, @NotNull String ctaText) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(ctaText, "ctaText");
        this.listener.onAvailCalendarLinkClicked(url, ctaText);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.KCalendarDelegateAdapter.KCalendarDelegateListener
    public void onCalendarDateSelected(@NotNull Calendar calendar) {
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        this.listener.onCalendarDateSelected(calendar);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.delegates.KCalendarDrawerDelegateAdapter.CalendarTrayListener
    public void onCalendarLinkClicked(@NotNull String link) {
        Intrinsics.checkNotNullParameter(link, DescriptionInteractorImpl.TYPE_LINK);
        this.listener.onTrayLinkClicked(link);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.KCalendarDelegateAdapter.KCalendarDelegateListener
    public void onChangedMonth(@NotNull Calendar calendar) {
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        this.listener.onChangedMonth(calendar);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.NumberOfDaysTitleDelegateAdapter.NumberOfDaysDescriptionListener
    public void onClickNumberOfDaysDescription(@NotNull GeneralDynamicDescription generalDynamicDescription) {
        Intrinsics.checkNotNullParameter(generalDynamicDescription, "generalDynamicDescription");
        this.listener.onNumberOfDaysDescriptionSelected(generalDynamicDescription);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.delegates.ContinueButtonDelegateAdapter.ContinueButtonDelegateListener
    public void onContinueButtonSelected(int position) {
        this.listener.onContinueButtonSelected();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.NumberOfDaysDelegateAdapter.NumberOfDaysDelegateListener
    public void onDaySelected(@NotNull DayItem dayItem, int position) {
        Intrinsics.checkNotNullParameter(dayItem, "dayItem");
        setSelectedDayItem(dayItem);
        this.listener.onNumberOfDaysSelected(dayItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.delegates.ImportantDetailsTitleDelegateAdapter.ImportantDetailsTitleDelegateListener
    public void onImportantDetailsTitleSelected() {
        this.listener.onImportantDetailsSelected();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.delegates.ItemPickerDelegateAdapter.ItemPickerListener
    public void onItemPickerValueChanged(int position, int value) {
        KConfigureTicketsAdapterListener kConfigureTicketsAdapterListener = this.listener;
        Object obj = ((com.disney.wdpro.commons.adapter.e) this).items.get(position);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.ticketcommerce.ui.model.PartyMixItem");
        kConfigureTicketsAdapterListener.onItemPickerValueChanged((PartyMixItem) obj, value);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.KTicketTypeDelegateAdapter.TicketTypeDelegateListener
    public void onLearnMoreClicked(@NotNull GeneralDynamicDescription generalDynamicDescription) {
        Intrinsics.checkNotNullParameter(generalDynamicDescription, "generalDynamicDescription");
        this.listener.onLearnMoreClicked(generalDynamicDescription);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ParkDelegateAdapter.ParkDelegateListener
    public void onParkSelected(@NotNull ParkItem parkItem, int position) {
        Intrinsics.checkNotNullParameter(parkItem, "parkItem");
        setSelectedParkItem(parkItem);
        this.listener.onParkSelected(parkItem);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.NumberOfDaysTitleDelegateAdapter.NumberOfDaysDescriptionListener
    public void onSelectNumberOfDaysAnimationEnd(int position) {
        KConfigureTicketsAdapterListener kConfigureTicketsAdapterListener = this.listener;
        Object obj = ((com.disney.wdpro.commons.adapter.e) this).items.get(position);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem");
        kConfigureTicketsAdapterListener.onSelectNumberOfDaysAnimationEnd((HeaderTitleAndDescriptionItem) obj);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.delegates.CalendarTitleDelegateAdapter.CalendarDescriptionListener
    public void onTapLowestPrice(@NotNull String link) {
        Intrinsics.checkNotNullParameter(link, DescriptionInteractorImpl.TYPE_LINK);
        this.listener.onLowestPriceSelected(link);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.KTicketTypeDelegateAdapter.TicketTypeDelegateListener
    public void onTicketTypeSelected(@NotNull TicketTypeItem ticketTypeItem, int position) {
        Intrinsics.checkNotNullParameter(ticketTypeItem, "ticketTypeItem");
        unselectTicketTypeWithParks();
        this.listener.onTicketTypeSelected(ticketTypeItem);
    }

    public final void removeAllViews() {
        while (((com.disney.wdpro.commons.adapter.e) this).items.size() > 0) {
            ((com.disney.wdpro.commons.adapter.e) this).items.remove(0);
        }
        notifyDataSetChanged();
    }

    public final void removeCalendar() {
        int iIndexOf = indexOf(5);
        if (iIndexOf != -1) {
            while (((com.disney.wdpro.commons.adapter.e) this).items.size() > iIndexOf) {
                ((com.disney.wdpro.commons.adapter.e) this).items.remove(iIndexOf);
            }
            notifyDataSetChanged();
        }
    }

    public final void removeCalendarDrawer() {
        removeElement(indexOf(9));
    }

    public final void removeCalendarErrorDrawer() {
        removeElement(indexOf(RecyclerViewConstants.CALENDAR_ERROR_DRAWER_ITEM));
    }

    public final void removeCalendarTitle() {
        int iIndexOf = indexOf(RecyclerViewConstants.CALENDAR_TITLE_AND_DESCRIPTION);
        if (iIndexOf != -1) {
            while (((com.disney.wdpro.commons.adapter.e) this).items.size() > iIndexOf) {
                ((com.disney.wdpro.commons.adapter.e) this).items.remove(iIndexOf);
            }
            notifyDataSetChanged();
        }
    }

    public final void removeChangePark() {
        int iIndexOf = indexOf(15);
        if (iIndexOf != -1) {
            removeElement(iIndexOf);
        }
        int iIndexOf2 = indexOf(RecyclerViewConstants.PARK_TITLE_AND_DESCRIPTION);
        if (iIndexOf2 != -1) {
            removeElement(iIndexOf2);
        }
        int iIndexOf3 = indexOf(RecyclerViewConstants.PARK_ITEM);
        if (iIndexOf3 != -1) {
            removeElement(iIndexOf3);
        }
    }

    public final void removeContinueButtonItem() {
        removeElement(indexOf(7));
    }

    public final void removeCurrentSelectedTitle() {
        removeElement(indexOf(RecyclerViewConstants.SELECTED_TICKET_TITLE));
    }

    public final void removeCurrentSelectionSubtotal() {
        removeElement(indexOf(8));
    }

    public final void removeElement(int index) {
        if (index != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.remove(index);
            notifyItemRemoved(index);
        }
    }

    public final void removeLastDividingLine() {
        removeElement(indexOfLastItem(2));
    }

    public final void removeLastNoMarginDivideLine() {
        removeElement(indexOfLastItem(11));
    }

    public final void removeSelectTicketType() {
        int iIndexOf = indexOf(RecyclerViewConstants.SELECT_TICKET_TYPE_ITEM);
        if (iIndexOf != -1) {
            removeElement(iIndexOf);
        }
    }

    public final void removeSelectTicketTypeInfo() {
        int iIndexOf = indexOf(RecyclerViewConstants.SELECT_TICKET_TYPE_INFO_ITEM);
        if (iIndexOf != -1) {
            removeElement(iIndexOf);
        }
    }

    public final void removeSelectTicketTypeTitleAndDescription() {
        int iIndexOf = indexOf(RecyclerViewConstants.SELECT_TICKET_TYPE_TITLE_AND_DESCRIPTION);
        if (iIndexOf != -1) {
            removeElement(iIndexOf);
        }
    }

    public final void removeSelectTicketTypeWithParks() {
        int iIndexOf = indexOf(RecyclerViewConstants.SELECT_TICKET_TYPE_WITH_PARKS_ITEM);
        if (iIndexOf != -1) {
            removeElement(iIndexOf);
        }
    }

    public final void removeSelectedTicketNameAndValidDate() {
        removeElement(indexOf(RecyclerViewConstants.SELECTED_TICKET_NAME_AND_VALID_DATE));
    }

    public final void removeSelectedTicketPricePerCount() {
        Iterator it = ((com.disney.wdpro.commons.adapter.e) this).items.iterator();
        while (it.hasNext()) {
            if (((com.disney.wdpro.commons.adapter.g) it.next()).getViewType() == 206) {
                it.remove();
            }
        }
        notifyDataSetChanged();
    }

    public final void removeTax() {
        removeElement(indexOf(13));
    }

    public final void removeViewsAfterParkSelection() {
        removeViewsBelowCalendar();
        removeCalendarDrawer();
        removeCalendar();
        removeCalendarTitle();
        removeLastDividingLine();
    }

    public final void removeViewsBelowCalendar() {
        int iIndexOf = indexOf(9);
        if (iIndexOf != -1) {
            while (((com.disney.wdpro.commons.adapter.e) this).items.size() > iIndexOf) {
                ((com.disney.wdpro.commons.adapter.e) this).items.remove(iIndexOf);
            }
            notifyDataSetChanged();
        }
    }

    public final void removeViewsBelowNumberOfDays() {
        int iIndexOf = indexOf(RecyclerViewConstants.NUMBER_OF_DAYS_ITEM);
        if (iIndexOf != -1) {
            int i = iIndexOf + 1;
            while (((com.disney.wdpro.commons.adapter.e) this).items.size() > i) {
                ((com.disney.wdpro.commons.adapter.e) this).items.remove(i);
            }
            notifyDataSetChanged();
        }
    }

    public final void removeViewsBelowTicketTypes() {
        int iIndexOf = indexOf(RecyclerViewConstants.SELECT_TICKET_TYPE_ITEM);
        if (iIndexOf != -1) {
            int i = iIndexOf + 1;
            while (((com.disney.wdpro.commons.adapter.e) this).items.size() > i) {
                ((com.disney.wdpro.commons.adapter.e) this).items.remove(i);
            }
            notifyDataSetChanged();
        }
    }

    public final void requestAccessibilityFocusForCalendarTitle() {
        int calendarTitlePosition = getCalendarTitlePosition();
        if (calendarTitlePosition != -1) {
            ((HeaderTitleAndDescriptionItem) getViewTypeByPosition(calendarTitlePosition)).setAnnounceAccessibility(true);
            notifyItemChanged(calendarTitlePosition);
        }
    }

    public final void selectTicketTypeWithParks() {
        int iIndexOf = indexOf(RecyclerViewConstants.SELECT_TICKET_TYPE_WITH_PARKS_ITEM);
        ((TicketTypeWithParksItem) getViewTypeByPosition(iIndexOf)).setSelected(true);
        notifyItemChanged(iIndexOf);
    }

    public final void setAgeGroup(@Nullable AgeGroup ageGroup) {
        CalendarTitleDelegateAdapter calendarTitleDelegateAdapter = this.calendarTitleDelegateAdapter;
        if (calendarTitleDelegateAdapter != null) {
            calendarTitleDelegateAdapter.setAgeGroup(ageGroup);
        }
    }

    public final void setCalendarTitle(@NotNull CalendarTitleAndDescriptionItem titleAndDescriptionItem) {
        Intrinsics.checkNotNullParameter(titleAndDescriptionItem, "titleAndDescriptionItem");
        titleAndDescriptionItem.setViewType(RecyclerViewConstants.CALENDAR_TITLE_AND_DESCRIPTION);
        int iIndexOf = indexOf(titleAndDescriptionItem.getViewType());
        if (iIndexOf == -1) {
            addViewTypeOnceAndNotify(titleAndDescriptionItem);
            return;
        }
        Object obj = ((com.disney.wdpro.commons.adapter.e) this).items.get(iIndexOf);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.ticketcommerce.ui.model.CalendarTitleAndDescriptionItem");
        CalendarTitleAndDescriptionItem calendarTitleAndDescriptionItem = (CalendarTitleAndDescriptionItem) obj;
        calendarTitleAndDescriptionItem.setTitle(titleAndDescriptionItem.getTitle());
        calendarTitleAndDescriptionItem.setDescription(titleAndDescriptionItem.getDescription());
        calendarTitleAndDescriptionItem.setLinkText(titleAndDescriptionItem.getLinkText());
        calendarTitleAndDescriptionItem.setLink(titleAndDescriptionItem.getLink());
        calendarTitleAndDescriptionItem.setNumberOfDays(titleAndDescriptionItem.getNumberOfDays());
        calendarTitleAndDescriptionItem.setLowestRate(titleAndDescriptionItem.getLowestRate());
        notifyItemChanged(iIndexOf);
    }

    public final void setPartyMix(@NotNull List<? extends PartyMixItem> partyMixItems) {
        Intrinsics.checkNotNullParameter(partyMixItems, "partyMixItems");
        int size = ((com.disney.wdpro.commons.adapter.e) this).items.size();
        this.lastPartyMixItem = partyMixItems.get(partyMixItems.size() - 1);
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(partyMixItems);
        notifyItemRangeInserted(size, partyMixItems.size());
    }

    public final void setPartyMixTitle(@Nullable HeaderTitleAndDescriptionItem titleAndDescriptionItem) {
        addViewTypeOnceAndNotify(titleAndDescriptionItem);
    }

    public final void setProductType(@Nullable ProductType productType) {
        addViewTypeOnceAndNotify(productType);
    }

    public final void setSelectedDayItem(@NotNull DayItem selectedDayItem) {
        Intrinsics.checkNotNullParameter(selectedDayItem, "selectedDayItem");
        Object obj = ((com.disney.wdpro.commons.adapter.e) this).items.get(indexOf(RecyclerViewConstants.NUMBER_OF_DAYS_ITEM));
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.ticketcommerce.ui.viewitems.NumberOfDaysItem");
        for (DayItem dayItem : ((NumberOfDaysItem) obj).getDayItemList()) {
            if (dayItem.isSelected()) {
                dayItem.setSelected(false);
            }
            if (Intrinsics.areEqual(dayItem, selectedDayItem)) {
                dayItem.setSelected(true);
            }
        }
    }

    public final void setSelectedTicketPricePerCount(@NotNull List<? extends PricePerCountItem> pricePerCountItems) {
        Intrinsics.checkNotNullParameter(pricePerCountItems, "pricePerCountItems");
        int size = ((com.disney.wdpro.commons.adapter.e) this).items.size();
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(pricePerCountItems);
        notifyItemRangeInserted(size, pricePerCountItems.size());
    }

    public final void setSelectedTicketTitle(@Nullable HeaderTitleAndDescriptionItem selectedTicketTitleItem) {
        addViewTypeOnceAndNotify(selectedTicketTitleItem);
    }

    public final void setSelectedTicketTitleAndDescription(@Nullable HeaderTitleAndDescriptionItem titleAndDescriptionItem) {
        addViewTypeOnceAndNotify(titleAndDescriptionItem);
    }

    public final void showGeneralLoader() {
        addViewTypeOnceAndNotify(new com.disney.wdpro.commons.adapter.d(RecyclerViewConstants.GENERAL_LOADER_ITEM));
    }

    public final void showLoader() {
        addViewTypeOnceAndNotify(new com.disney.wdpro.commons.adapter.d(10));
    }

    public final void unselectTicketTypeWithParks() {
        int iIndexOf = indexOf(RecyclerViewConstants.SELECT_TICKET_TYPE_WITH_PARKS_ITEM);
        if (iIndexOf != -1) {
            ((TicketTypeWithParksItem) getViewTypeByPosition(iIndexOf)).setSelected(false);
            notifyItemChanged(iIndexOf);
            unselectTicketTypeParks();
        }
    }

    public final void updateCalendar() {
        notifyItemChanged(indexOf(5));
    }

    public final void updateCalendarDrawer() {
        notifyItemChanged(indexOf(9));
    }

    public final void updateCalendarErrorDrawer() {
        notifyItemChanged(indexOf(RecyclerViewConstants.CALENDAR_ERROR_DRAWER_ITEM));
    }

    public final void updateContinueButton() {
        notifyItemChanged(((com.disney.wdpro.commons.adapter.e) this).items.size() - 1);
    }

    public final void updateCurrentSelectionSubtotal() {
        int iIndexOf = indexOf(8);
        if (iIndexOf != -1) {
            notifyItemChanged(iIndexOf);
        }
    }

    public final void updatePartyMix(@Nullable List<? extends PartyMixItem> partyMixItems) {
        int iIndexOf = indexOf(4);
        if (partyMixItems != null) {
            notifyItemRangeChanged(iIndexOf, partyMixItems.size());
        }
    }

    public final void updateSelectedTicketPricePerCount(@Nullable List<? extends PricePerCountItem> pricePerCountItems) {
        int iIndexOf = indexOf(RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT);
        if (pricePerCountItems != null) {
            notifyItemRangeChanged(iIndexOf, pricePerCountItems.size());
        }
    }

    public final void updateSelectedTicketTitleAndDescription() {
        int iIndexOf = indexOf(RecyclerViewConstants.SELECTED_TICKET_NAME_AND_VALID_DATE);
        if (iIndexOf != -1) {
            notifyItemChanged(iIndexOf);
        }
    }

    public final void updateSubtotal(@NotNull SubtotalItem subtotalItem) {
        Intrinsics.checkNotNullParameter(subtotalItem, "subtotalItem");
        int iIndexOf = indexOf(6);
        if (subtotalItem.isVisible()) {
            notifyItemChanged(iIndexOf);
        } else {
            removeElement(iIndexOf);
        }
    }

    public final void updateTax() {
        int iIndexOf = indexOf(13);
        if (iIndexOf != -1) {
            notifyItemChanged(iIndexOf);
        }
    }

    public final void updateTicketTypeWithParks(@Nullable TicketTypeWithParksItem ticketTypeWithParksItem, boolean hasParkSelected) {
        int iIndexOf = indexOf(RecyclerViewConstants.SELECT_TICKET_TYPE_WITH_PARKS_ITEM);
        TicketTypeWithParksItem ticketTypeWithParksItem2 = (TicketTypeWithParksItem) getViewTypeByPosition(iIndexOf);
        if (ticketTypeWithParksItem != null) {
            ticketTypeWithParksItem2.setTitle(ticketTypeWithParksItem.getTitle());
            ticketTypeWithParksItem2.setDescription(ticketTypeWithParksItem.getDescription());
            ticketTypeWithParksItem2.setParkItemList(ticketTypeWithParksItem.getParkItemList());
            notifyItemChanged(iIndexOf);
        }
        if (hasParkSelected) {
            return;
        }
        unselectTicketTypeWithParks();
    }

    public final void updateTicketTypes(@Nullable SelectTicketTypeItem selectTicketTypeItem) {
        Object next;
        int iIndexOf = indexOf(RecyclerViewConstants.SELECT_TICKET_TYPE_ITEM);
        SelectTicketTypeItem selectTicketTypeItem2 = (SelectTicketTypeItem) getViewTypeByPosition(iIndexOf);
        if (selectTicketTypeItem != null) {
            for (TicketTypeItem ticketTypeItem : selectTicketTypeItem2.getTicketTypeItemList()) {
                if (ticketTypeItem.getIsSelected()) {
                    Iterator<T> it = selectTicketTypeItem.getTicketTypeItemList().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((TicketTypeItem) next).getProductAddOn(), ticketTypeItem.getProductAddOn()));
                    TicketTypeItem ticketTypeItem2 = (TicketTypeItem) next;
                    if (ticketTypeItem2 != null) {
                        ticketTypeItem2.setSelected(ticketTypeItem.getIsEligible());
                    }
                }
            }
            selectTicketTypeItem2.setTicketTypeItemList(selectTicketTypeItem.getTicketTypeItemList());
            notifyItemChanged(iIndexOf, selectTicketTypeItem2);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.KTicketTypeWithParksViewDelegateAdapter.TicketTypeParkSelectionDelegateListener
    public void onParkSelected(@Nullable ParkItem parkItem) {
        selectTicketTypeWithParks();
        KTicketTypeDelegateAdapter kTicketTypeDelegateAdapter = this.kTicketTypeDelegateAdapter;
        if (kTicketTypeDelegateAdapter != null) {
            kTicketTypeDelegateAdapter.unselectAllTicketTypes();
        }
        this.listener.onParkSelected(parkItem);
    }
}

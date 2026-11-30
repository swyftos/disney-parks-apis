package com.disney.wdpro.ticketcommerce.ui.fragments;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.webkit.URLUtil;
import android.widget.Toast;
import androidx.fragment.app.r;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;
import androidx.recyclerview.widget.w;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.queueit.QueueItEngineOptions;
import com.disney.wdpro.queueit.m;
import com.disney.wdpro.queueit.n;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.di.TicketCommerceComponent;
import com.disney.wdpro.ticketcommerce.di.TicketCommerceComponentProvider;
import com.disney.wdpro.ticketcommerce.mvp.interactors.DescriptionInteractorImpl;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.mvp.models.CMSContent;
import com.disney.wdpro.ticketcommerce.mvp.models.SellableProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.TicketSalesContentData;
import com.disney.wdpro.ticketcommerce.mvp.presenters.KConfigureTicketsPresenter;
import com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView;
import com.disney.wdpro.ticketcommerce.ui.adapters.KTicketConfigurationAdapter;
import com.disney.wdpro.ticketcommerce.ui.decorators.KTicketConfigurationMarginDecorator;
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
import com.disney.wdpro.ticketcommerce.ui.model.PartyMixItem;
import com.disney.wdpro.ticketcommerce.ui.model.PricePerCountItem;
import com.disney.wdpro.ticketcommerce.ui.model.ProductType;
import com.disney.wdpro.ticketcommerce.ui.model.SubtotalItem;
import com.disney.wdpro.ticketcommerce.ui.model.TaxItem;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.viewitems.ChangeParkItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.DayItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.NumberOfDaysItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.ParkItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.SelectTicketTypeItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TextItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TicketTypeItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TicketTypeWithParksItem;
import com.disney.wdpro.ticketcommerce.util.EntitlementErrorHelper;
import com.disney.wdpro.ticketcommerce.util.ScreenResolutionConstants;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceAccessibilityUtils;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000 \u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ç\u00022\u00020\u00012\u00020\u00022\u00020\u0003:\u0004è\u0002ç\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u0013J\u000f\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\u0005J\u0019\u0010\u001e\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010\"J\u000f\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020 H\u0016¢\u0006\u0004\b%\u0010\"J\u001f\u0010*\u001a\u00020\b2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J%\u00101\u001a\u00020\b2\u0006\u0010-\u001a\u00020,2\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0.H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\bH\u0016¢\u0006\u0004\b3\u0010\u0005J\u000f\u00104\u001a\u00020\bH\u0016¢\u0006\u0004\b4\u0010\u0005J\u0019\u00106\u001a\u00020\b2\b\u00105\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\b2\u0006\u0010-\u001a\u000208H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\bH\u0016¢\u0006\u0004\b;\u0010\u0005J\u000f\u0010<\u001a\u00020\bH\u0016¢\u0006\u0004\b<\u0010\u0005J\u0019\u0010>\u001a\u00020\b2\b\u0010=\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010B\u001a\u00020\b2\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bB\u0010CJ\u0011\u0010D\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\bD\u0010EJ\u0011\u0010F\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\bF\u0010EJ\u0011\u0010H\u001a\u0004\u0018\u00010GH\u0016¢\u0006\u0004\bH\u0010IJ\u0011\u0010J\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\bJ\u0010KJ'\u0010P\u001a\u00020 2\u0006\u0010M\u001a\u00020L2\u0006\u0010N\u001a\u00020L2\u0006\u0010O\u001a\u00020LH\u0016¢\u0006\u0004\bP\u0010QJ/\u0010U\u001a\u00020\b2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020 0.2\u0006\u0010S\u001a\u00020L2\b\u0010T\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\bU\u0010VJ\u000f\u0010X\u001a\u00020WH\u0016¢\u0006\u0004\bX\u0010YJ\u0017\u0010\\\u001a\u00020\b2\u0006\u0010[\u001a\u00020ZH\u0016¢\u0006\u0004\b\\\u0010]J\u0019\u0010`\u001a\u00020\b2\b\u0010_\u001a\u0004\u0018\u00010^H\u0016¢\u0006\u0004\b`\u0010aJ\u000f\u0010b\u001a\u00020\bH\u0016¢\u0006\u0004\bb\u0010\u0005J\u000f\u0010c\u001a\u00020\bH\u0016¢\u0006\u0004\bc\u0010\u0005J\u000f\u0010d\u001a\u00020\bH\u0016¢\u0006\u0004\bd\u0010\u0005J\u000f\u0010e\u001a\u00020\bH\u0016¢\u0006\u0004\be\u0010\u0005J\u000f\u0010f\u001a\u00020\bH\u0016¢\u0006\u0004\bf\u0010\u0005J\u0017\u0010i\u001a\u00020\b2\u0006\u0010h\u001a\u00020gH\u0016¢\u0006\u0004\bi\u0010jJ\u000f\u0010k\u001a\u00020\bH\u0016¢\u0006\u0004\bk\u0010\u0005J\u0017\u0010l\u001a\u00020\b2\u0006\u0010=\u001a\u00020,H\u0016¢\u0006\u0004\bl\u0010?J\u0017\u0010o\u001a\u00020\b2\u0006\u0010n\u001a\u00020mH\u0016¢\u0006\u0004\bo\u0010pJ\u0017\u0010s\u001a\u00020\b2\u0006\u0010r\u001a\u00020qH\u0016¢\u0006\u0004\bs\u0010tJ\u0017\u0010w\u001a\u00020\b2\u0006\u0010v\u001a\u00020uH\u0016¢\u0006\u0004\bw\u0010xJ\u000f\u0010y\u001a\u00020\bH\u0016¢\u0006\u0004\by\u0010\u0005J\u000f\u0010z\u001a\u00020\bH\u0016¢\u0006\u0004\bz\u0010\u0005J\u000f\u0010{\u001a\u00020\bH\u0016¢\u0006\u0004\b{\u0010\u0005J\u000f\u0010|\u001a\u00020\bH\u0016¢\u0006\u0004\b|\u0010\u0005J\u0018\u0010\u007f\u001a\u00020\b2\u0006\u0010~\u001a\u00020}H\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001a\u0010\u0081\u0001\u001a\u00020\b2\u0006\u0010~\u001a\u00020}H\u0016¢\u0006\u0006\b\u0081\u0001\u0010\u0080\u0001J\"\u0010\u0082\u0001\u001a\u00020\b2\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.H\u0016¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0011\u0010\u0084\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0084\u0001\u0010\u0005J\u0011\u0010\u0085\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0085\u0001\u0010\u0005J\u0011\u0010\u0086\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0086\u0001\u0010\u0005J\u0011\u0010\u0087\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0087\u0001\u0010\u0005J\u0011\u0010\u0088\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0088\u0001\u0010\u0005J\u0011\u0010\u0089\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0089\u0001\u0010\u0005J\"\u0010\u008c\u0001\u001a\u00020\b2\u000e\u0010\u008b\u0001\u001a\t\u0012\u0005\u0012\u00030\u008a\u00010.H\u0016¢\u0006\u0006\b\u008c\u0001\u0010\u0083\u0001J$\u0010\u008d\u0001\u001a\u00020\b2\u0010\u0010\u008b\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u008a\u0001\u0018\u00010.H\u0016¢\u0006\u0006\b\u008d\u0001\u0010\u0083\u0001J\u0019\u0010\u008e\u0001\u001a\u00020\b2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0005\b\u008e\u0001\u0010?J\u0011\u0010\u008f\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b\u008f\u0001\u0010\u0005J\u001a\u0010\u0091\u0001\u001a\u00020\b2\u0007\u0010\u0090\u0001\u001a\u00020,H\u0016¢\u0006\u0005\b\u0091\u0001\u0010?J\u001c\u0010\u0094\u0001\u001a\u00020\b2\b\u0010\u0093\u0001\u001a\u00030\u0092\u0001H\u0016¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u001b\u0010\u0097\u0001\u001a\u00020\b2\u0007\u0010\u0096\u0001\u001a\u00020GH\u0016¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u0014\u0010\u0099\u0001\u001a\u0004\u0018\u00010uH\u0016¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u0014\u0010\u009b\u0001\u001a\u0004\u0018\u00010}H\u0016¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u0015\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009d\u0001H\u0016¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u0015\u0010¡\u0001\u001a\u0005\u0018\u00010 \u0001H\u0016¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u001a\u0010£\u0001\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.H\u0016¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u001b\u0010¥\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u008a\u0001\u0018\u00010.H\u0016¢\u0006\u0006\b¥\u0001\u0010¤\u0001J\u0014\u0010¦\u0001\u001a\u0004\u0018\u00010gH\u0016¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u0014\u0010¨\u0001\u001a\u0004\u0018\u00010qH\u0016¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0014\u0010ª\u0001\u001a\u0004\u0018\u00010uH\u0016¢\u0006\u0006\bª\u0001\u0010\u009a\u0001J#\u0010¬\u0001\u001a\u00020\b2\u0006\u0010r\u001a\u00020q2\u0007\u0010«\u0001\u001a\u00020WH\u0016¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u001c\u0010¯\u0001\u001a\u00020\b2\t\u0010®\u0001\u001a\u0004\u0018\u00010uH\u0016¢\u0006\u0005\b¯\u0001\u0010xJ\u0015\u0010°\u0001\u001a\u0005\u0018\u00010\u0092\u0001H\u0016¢\u0006\u0006\b°\u0001\u0010±\u0001J\u0013\u0010²\u0001\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0005\b²\u0001\u0010EJ\u0015\u0010´\u0001\u001a\u0005\u0018\u00010³\u0001H\u0016¢\u0006\u0006\b´\u0001\u0010µ\u0001J\u0015\u0010·\u0001\u001a\u0005\u0018\u00010¶\u0001H\u0016¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u0013\u0010¹\u0001\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0005\b¹\u0001\u0010\"J%\u0010½\u0001\u001a\u00020\b2\b\u0010»\u0001\u001a\u00030º\u00012\u0007\u0010¼\u0001\u001a\u00020WH\u0016¢\u0006\u0006\b½\u0001\u0010¾\u0001J\u001c\u0010Á\u0001\u001a\u00020\b2\b\u0010À\u0001\u001a\u00030¿\u0001H\u0016¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J\u001c\u0010Å\u0001\u001a\u00020\b2\b\u0010Ä\u0001\u001a\u00030Ã\u0001H\u0016¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J$\u0010É\u0001\u001a\u00020\b2\u0007\u0010Ç\u0001\u001a\u00020 2\u0007\u0010È\u0001\u001a\u00020 H\u0016¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001J\u0011\u0010Ë\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\bË\u0001\u0010\u0005J\u001c\u0010Í\u0001\u001a\u00020\b2\b\u0010Ì\u0001\u001a\u00030³\u0001H\u0016¢\u0006\u0006\bÍ\u0001\u0010Î\u0001J\u001c\u0010Ð\u0001\u001a\u00020\b2\b\u0010Ï\u0001\u001a\u00030¶\u0001H\u0016¢\u0006\u0006\bÐ\u0001\u0010Ñ\u0001J\u0011\u0010Ò\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\bÒ\u0001\u0010\u0005J\u0011\u0010Ó\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\bÓ\u0001\u0010\u0005J\u001c\u0010Õ\u0001\u001a\u00020\b2\b\u0010Ô\u0001\u001a\u00030\u009d\u0001H\u0016¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001J\u001c\u0010Ù\u0001\u001a\u00020\b2\b\u0010Ø\u0001\u001a\u00030×\u0001H\u0016¢\u0006\u0006\bÙ\u0001\u0010Ú\u0001J\u001c\u0010Ý\u0001\u001a\u00020\b2\b\u0010Ü\u0001\u001a\u00030Û\u0001H\u0016¢\u0006\u0006\bÝ\u0001\u0010Þ\u0001J\u001e\u0010ß\u0001\u001a\u00020\b2\n\u0010Ü\u0001\u001a\u0005\u0018\u00010Û\u0001H\u0016¢\u0006\u0006\bß\u0001\u0010Þ\u0001J\u001e\u0010á\u0001\u001a\u00020\b2\n\u0010à\u0001\u001a\u0005\u0018\u00010 \u0001H\u0016¢\u0006\u0006\bá\u0001\u0010â\u0001J\u0019\u0010ã\u0001\u001a\u00020\b2\u0006\u0010T\u001a\u00020 H\u0016¢\u0006\u0005\bã\u0001\u00107J$\u0010æ\u0001\u001a\u00020\b2\u0007\u0010ä\u0001\u001a\u00020/2\u0007\u0010å\u0001\u001a\u00020LH\u0016¢\u0006\u0006\bæ\u0001\u0010ç\u0001J\u001b\u0010è\u0001\u001a\u00020\b2\u0007\u0010ä\u0001\u001a\u00020&H\u0016¢\u0006\u0006\bè\u0001\u0010é\u0001J\u0019\u0010ê\u0001\u001a\u00020\b2\u0006\u0010=\u001a\u00020,H\u0016¢\u0006\u0005\bê\u0001\u0010?J\u0011\u0010ë\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\bë\u0001\u0010\u0005J\u001c\u0010î\u0001\u001a\u00020\b2\b\u0010í\u0001\u001a\u00030ì\u0001H\u0016¢\u0006\u0006\bî\u0001\u0010ï\u0001J\u0011\u0010ð\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\bð\u0001\u0010\u0005J\u001c\u0010ò\u0001\u001a\u00020\b2\b\u0010ñ\u0001\u001a\u00030ì\u0001H\u0016¢\u0006\u0006\bò\u0001\u0010ï\u0001J$\u0010õ\u0001\u001a\u00020\b2\u0007\u0010ó\u0001\u001a\u00020 2\u0007\u0010ô\u0001\u001a\u00020 H\u0016¢\u0006\u0006\bõ\u0001\u0010Ê\u0001J$\u0010ö\u0001\u001a\u00020\b2\u0007\u0010ó\u0001\u001a\u00020 2\u0007\u0010ô\u0001\u001a\u00020 H\u0016¢\u0006\u0006\bö\u0001\u0010Ê\u0001J#\u0010ø\u0001\u001a\u00020\b2\u0006\u00105\u001a\u00020 2\u0007\u0010÷\u0001\u001a\u00020 H\u0016¢\u0006\u0006\bø\u0001\u0010Ê\u0001J\u0019\u0010ù\u0001\u001a\u00020\b2\u0006\u00105\u001a\u00020 H\u0016¢\u0006\u0005\bù\u0001\u00107J\u0011\u0010ú\u0001\u001a\u00020 H\u0016¢\u0006\u0005\bú\u0001\u0010\"J\u0011\u0010û\u0001\u001a\u00020 H\u0016¢\u0006\u0005\bû\u0001\u0010\"J\u001c\u0010ü\u0001\u001a\u0004\u0018\u00010 2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0006\bü\u0001\u0010ý\u0001J\u001c\u0010\u0080\u0002\u001a\u00020\b2\b\u0010ÿ\u0001\u001a\u00030þ\u0001H\u0016¢\u0006\u0006\b\u0080\u0002\u0010\u0081\u0002J\u0015\u0010\u0082\u0002\u001a\u0005\u0018\u00010þ\u0001H\u0016¢\u0006\u0006\b\u0082\u0002\u0010\u0083\u0002J\u0011\u0010\u0084\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0084\u0002\u0010\u0005J\u001c\u0010\u0087\u0002\u001a\u00020\b2\b\u0010\u0086\u0002\u001a\u00030\u0085\u0002H\u0016¢\u0006\u0006\b\u0087\u0002\u0010\u0088\u0002J\u0011\u0010\u0089\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0089\u0002\u0010\u0005J\u0011\u0010\u008a\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b\u008a\u0002\u0010\u0005J\u0011\u0010\u008b\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b\u008b\u0002\u0010\u0005J\u0011\u0010\u008c\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b\u008c\u0002\u0010\u0005J\u0011\u0010\u008d\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b\u008d\u0002\u0010\u0005J\u0011\u0010\u008e\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b\u008e\u0002\u0010\u0005J\u0011\u0010\u008f\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b\u008f\u0002\u0010\u0005J\u0015\u0010\u0090\u0002\u001a\u0005\u0018\u00010\u0085\u0002H\u0016¢\u0006\u0006\b\u0090\u0002\u0010\u0091\u0002J\u0011\u0010\u0092\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0092\u0002\u0010\u0005J\u0011\u0010\u0093\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0093\u0002\u0010\u0005J\u0011\u0010\u0094\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0094\u0002\u0010\u0005J\u0011\u0010\u0095\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0095\u0002\u0010\u0005J\u0011\u0010\u0096\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0096\u0002\u0010\u0005J\u0011\u0010\u0097\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0097\u0002\u0010\u0005J\u0011\u0010\u0098\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0098\u0002\u0010\u0005J\u0011\u0010\u0099\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0099\u0002\u0010\u0005J\u0011\u0010\u009a\u0002\u001a\u00020WH\u0016¢\u0006\u0005\b\u009a\u0002\u0010YJ\u0013\u0010\u009b\u0002\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0005\b\u009b\u0002\u0010EJ\u001d\u0010\u009d\u0002\u001a\u0004\u0018\u00010 2\u0007\u0010\u009c\u0002\u001a\u00020 H\u0016¢\u0006\u0006\b\u009d\u0002\u0010\u009e\u0002J+\u0010¢\u0002\u001a\u00020\b2\u0007\u0010\u009f\u0002\u001a\u00020 2\u000e\u0010¡\u0002\u001a\t\u0012\u0005\u0012\u00030 \u00020.H\u0016¢\u0006\u0006\b¢\u0002\u0010£\u0002J\u0011\u0010¤\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b¤\u0002\u0010\u0005J\u0011\u0010¥\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b¥\u0002\u0010\u0005J\u001c\u0010¨\u0002\u001a\u00020\b2\b\u0010§\u0002\u001a\u00030¦\u0002H\u0016¢\u0006\u0006\b¨\u0002\u0010©\u0002J\u0011\u0010ª\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\bª\u0002\u0010\u0005J\u0011\u0010«\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b«\u0002\u0010\u0005J\u0011\u0010¬\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b¬\u0002\u0010\u0005J\u0011\u0010\u00ad\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b\u00ad\u0002\u0010\u0005J\u0011\u0010®\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b®\u0002\u0010\u0005J\u0011\u0010¯\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b¯\u0002\u0010\u0005J\u0013\u0010°\u0002\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0005\b°\u0002\u0010\"J\u0012\u0010±\u0002\u001a\u00020LH\u0016¢\u0006\u0006\b±\u0002\u0010²\u0002J\u0011\u0010³\u0002\u001a\u00020\bH\u0016¢\u0006\u0005\b³\u0002\u0010\u0005J\u000f\u0010´\u0002\u001a\u00020\b¢\u0006\u0005\b´\u0002\u0010\u0005J\u0011\u0010¶\u0002\u001a\u00030µ\u0002¢\u0006\u0006\b¶\u0002\u0010·\u0002J\u000f\u0010¸\u0002\u001a\u00020\b¢\u0006\u0005\b¸\u0002\u0010\u0005J\u0011\u0010¹\u0002\u001a\u00020WH\u0016¢\u0006\u0005\b¹\u0002\u0010YR\u0017\u0010X\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bX\u0010º\u0002R*\u0010¼\u0002\u001a\u00030»\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¼\u0002\u0010½\u0002\u001a\u0006\b¾\u0002\u0010¿\u0002\"\u0006\bÀ\u0002\u0010Á\u0002R*\u0010Ã\u0002\u001a\u00030Â\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÃ\u0002\u0010Ä\u0002\u001a\u0006\bÅ\u0002\u0010Æ\u0002\"\u0006\bÇ\u0002\u0010È\u0002R\u001c\u0010Ê\u0002\u001a\u0005\u0018\u00010É\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0002\u0010Ë\u0002R\u001c\u0010Í\u0002\u001a\u0005\u0018\u00010Ì\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0002\u0010Î\u0002R\u001c\u0010Ð\u0002\u001a\u0005\u0018\u00010Ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0002\u0010Ñ\u0002R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001d\u0010Ò\u0002R\u001c\u0010Ô\u0002\u001a\u0005\u0018\u00010Ó\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÔ\u0002\u0010Õ\u0002R\u001c\u0010Ö\u0002\u001a\u0005\u0018\u00010µ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0002\u0010×\u0002R\u001c\u0010Ù\u0002\u001a\u0005\u0018\u00010Ø\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0002\u0010Ú\u0002R\u001c\u0010Ü\u0002\u001a\u0005\u0018\u00010Û\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0002\u0010Ý\u0002R\u001b\u0010Þ\u0002\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0002\u0010ß\u0002R\u001b\u0010à\u0002\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bà\u0002\u0010ß\u0002R\u0019\u0010á\u0002\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0002\u0010º\u0002R\u0019\u0010â\u0002\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bâ\u0002\u0010º\u0002R\u0019\u0010ã\u0002\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0002\u0010º\u0002R\u001c\u0010å\u0002\u001a\u0005\u0018\u00010ä\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0002\u0010æ\u0002¨\u0006é\u0002"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/fragments/KTicketConfigurationFragment;", "Lcom/disney/wdpro/ticketcommerce/ui/fragments/TicketCommerceBaseFragment;", "Lcom/disney/wdpro/ticketcommerce/mvp/views/KTicketConfigurationView;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketConfigurationAdapter$KConfigureTicketsAdapterListener;", "<init>", "()V", "Landroid/view/View;", "rootView", "", "initRecyclerView", "(Landroid/view/View;)V", "initSmoothScrollListener", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "onResume", "Lcom/disney/wdpro/ticketcommerce/mvp/models/TicketSalesContentData;", "ticketSalesContentData", "setTicketSalesContentData", "(Lcom/disney/wdpro/ticketcommerce/mvp/models/TicketSalesContentData;)V", "", "getScreenTitle", "()Ljava/lang/String;", "getAnalyticsPageDetailName", "onPause", "getAnalyticsPageName", "Lcom/disney/wdpro/ticketcommerce/ui/model/ProductType;", "productType", "Lcom/disney/wdpro/ticketcommerce/mvp/models/AgeGroup;", TicketCommerceConstants.AGE_GROUP_OPTION_TYPE, "setSelectedProductType", "(Lcom/disney/wdpro/ticketcommerce/ui/model/ProductType;Lcom/disney/wdpro/ticketcommerce/mvp/models/AgeGroup;)V", "Lcom/disney/wdpro/ticketcommerce/ui/model/HeaderTitleAndDescriptionItem;", "titleAndDescriptionItem", "", "Lcom/disney/wdpro/ticketcommerce/ui/model/PartyMixItem;", "partyMixItems", "setPartyMix", "(Lcom/disney/wdpro/ticketcommerce/ui/model/HeaderTitleAndDescriptionItem;Ljava/util/List;)V", "navigateToSalesDownScreen", "navigateToUpdateAppScreen", "url", "navigateToBrowser", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/ticketcommerce/ui/model/CalendarTitleAndDescriptionItem;", "setCalendarTitle", "(Lcom/disney/wdpro/ticketcommerce/ui/model/CalendarTitleAndDescriptionItem;)V", "removeCalendarTitle", "clearViews", "headerTitleAndDescriptionItem", "setTitleAndDescription", "(Lcom/disney/wdpro/ticketcommerce/ui/model/HeaderTitleAndDescriptionItem;)V", "Lcom/disney/wdpro/ticketcommerce/ui/model/ImportantInformationSectionItem;", "importantInformation", "setImportantInformation", "(Lcom/disney/wdpro/ticketcommerce/ui/model/ImportantInformationSectionItem;)V", "getNumberOfDaysTitleAndDescription", "()Lcom/disney/wdpro/ticketcommerce/ui/model/HeaderTitleAndDescriptionItem;", "getChangeParkTitleAndDescription", "Lcom/disney/wdpro/ticketcommerce/ui/model/ImportantDetailsTitleItem;", "getImportantDetailsTitle", "()Lcom/disney/wdpro/ticketcommerce/ui/model/ImportantDetailsTitleItem;", "getImportantInformationSectionItem", "()Lcom/disney/wdpro/ticketcommerce/ui/model/ImportantInformationSectionItem;", "", "dayListSize", "floorDay", "ceilingDay", "getAccessibilitySelectNumberOfDays", "(III)Ljava/lang/String;", "lowestPrices", "numberOfDays", DescriptionInteractorImpl.TYPE_LINK, "showLowestPriceMonthsScreen", "(Ljava/util/List;ILjava/lang/String;)V", "", "keepGuestSelection", "()Z", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/NumberOfDaysItem;", "numberOfDaysItem", "setNumberOfDays", "(Lcom/disney/wdpro/ticketcommerce/ui/viewitems/NumberOfDaysItem;)V", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/ChangeParkItem;", "changeParkItem", "addParkSelection", "(Lcom/disney/wdpro/ticketcommerce/ui/viewitems/ChangeParkItem;)V", "removeViewsAfterParkSelection", "addChangeParkDividingLine", "removeChangePark", "addDividingLine", "addNoMarginDividingLine", "Lcom/disney/wdpro/ticketcommerce/ui/model/CalendarItem;", "calendarItem", "addCalendar", "(Lcom/disney/wdpro/ticketcommerce/ui/model/CalendarItem;)V", "updateCalendar", "addSelectTicketTypeTitleAndDescription", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TextItem;", "textItem", "addSelectTicketTypeInfo", "(Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TextItem;)V", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeWithParksItem;", "ticketTypeWithParks", "addSelectTicketTypeWithParks", "(Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeWithParksItem;)V", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/SelectTicketTypeItem;", "selectionTicketTypeItem", "addTicketTypes", "(Lcom/disney/wdpro/ticketcommerce/ui/viewitems/SelectTicketTypeItem;)V", "removeSelectTicketTypeTitleAndDescription", "removeSelectTicketTypeInfo", "removeSelectTicketTypeWithParks", "removeSelectTicketType", "Lcom/disney/wdpro/ticketcommerce/ui/model/SubtotalItem;", "subtotalItem", "addSubtotal", "(Lcom/disney/wdpro/ticketcommerce/ui/model/SubtotalItem;)V", "updateSubtotal", "updatePartyMix", "(Ljava/util/List;)V", "scrollToCalendarHeader", "scrollToCalendar", "scrollToParkSelectionHeader", "scrollToPartyMix", "scrollToTicketNameAndValidDate", "scrollToSelectTicketType", "Lcom/disney/wdpro/ticketcommerce/ui/model/PricePerCountItem;", "pricePerCountItems", "setSelectedTicketPricePerCount", "updateSelectedTicketPricePerCount", "setSelectedTicketNameAndValidDate", "updateSelectedTicketNameAndValidDate", "selectedTicketTitleItem", "setSelectedTicketTitle", "Lcom/disney/wdpro/ticketcommerce/ui/model/ContinueButtonItem;", "continueButtonItem", "addContinueButton", "(Lcom/disney/wdpro/ticketcommerce/ui/model/ContinueButtonItem;)V", "importantDetailsTitleItem", "addImportantDetailsTitle", "(Lcom/disney/wdpro/ticketcommerce/ui/model/ImportantDetailsTitleItem;)V", "getSelectTicketType", "()Lcom/disney/wdpro/ticketcommerce/ui/viewitems/SelectTicketTypeItem;", "getSubtotalItem", "()Lcom/disney/wdpro/ticketcommerce/ui/model/SubtotalItem;", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/DayItem;", "getSelectedDayItem", "()Lcom/disney/wdpro/ticketcommerce/ui/viewitems/DayItem;", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/ParkItem;", "getSelectedParkItem", "()Lcom/disney/wdpro/ticketcommerce/ui/viewitems/ParkItem;", "getPartyMixItems", "()Ljava/util/List;", "getPricePerCountItems", "getCalendarItem", "()Lcom/disney/wdpro/ticketcommerce/ui/model/CalendarItem;", "getTicketTypeWithParks", "()Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeWithParksItem;", "getTicketTypes", "hasParkSelected", "updateTicketTypeWithParks", "(Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeWithParksItem;Z)V", "selectTicketTypeItem", "updateTicketTypes", "getContinueButtonItem", "()Lcom/disney/wdpro/ticketcommerce/ui/model/ContinueButtonItem;", "getCurrentSelectedTitle", "Lcom/disney/wdpro/ticketcommerce/ui/model/KCalendarDrawerItem;", "getCalendarDrawerItem", "()Lcom/disney/wdpro/ticketcommerce/ui/model/KCalendarDrawerItem;", "Lcom/disney/wdpro/ticketcommerce/ui/model/CalendarErrorDrawerItem;", "getCalendarErrorDrawerItem", "()Lcom/disney/wdpro/ticketcommerce/ui/model/CalendarErrorDrawerItem;", "getSubtotalDisclaimers", "Lcom/disney/wdpro/ticketcommerce/ui/model/DisplayAlertTitleItem;", "displayAlertTitleItem", "displayAlert", "displayAlertPartyMixMaxTicket", "(Lcom/disney/wdpro/ticketcommerce/ui/model/DisplayAlertTitleItem;Z)V", "", "body", "navigateToConfirmPurchaseScreen", "(Ljava/lang/Object;)V", "", "throwable", "showErrorBanner", "(Ljava/lang/Throwable;)V", "title", CouchbaseResourceConstants.MESSAGE, "showErrorBannerWithCustomMessage", "(Ljava/lang/String;Ljava/lang/String;)V", "hideErrorBanner", "calendarDrawerItem", "addCalendarDrawer", "(Lcom/disney/wdpro/ticketcommerce/ui/model/KCalendarDrawerItem;)V", "calendarErrorDrawerItem", "addCalendarErrorDrawer", "(Lcom/disney/wdpro/ticketcommerce/ui/model/CalendarErrorDrawerItem;)V", "updateCalendarDrawer", "updateCalendarErrorDrawer", "dayItem", "onNumberOfDaysSelected", "(Lcom/disney/wdpro/ticketcommerce/ui/viewitems/DayItem;)V", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeItem;", "ticketTypeItem", "onTicketTypeSelected", "(Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeItem;)V", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/GeneralDynamicDescription;", "generalDynamicDescription", "onLearnMoreClicked", "(Lcom/disney/wdpro/commercecheckout/ui/mvp/model/GeneralDynamicDescription;)V", "onNumberOfDaysDescriptionSelected", "parkItem", "onParkSelected", "(Lcom/disney/wdpro/ticketcommerce/ui/viewitems/ParkItem;)V", "onLowestPriceSelected", "item", "value", "onItemPickerValueChanged", "(Lcom/disney/wdpro/ticketcommerce/ui/model/PartyMixItem;I)V", "onCardAnimationFinished", "(Lcom/disney/wdpro/ticketcommerce/ui/model/ProductType;)V", "onSelectNumberOfDaysAnimationEnd", "onContinueButtonSelected", "Ljava/util/Calendar;", "date", "onCalendarDateSelected", "(Ljava/util/Calendar;)V", "onImportantDetailsSelected", "calendar", "onChangedMonth", "offerName", "description", "onBlockoutDatesApplyClicked", "onBlockoutDatesLinkClicked", "ctaText", "onAvailCalendarLinkClicked", "onTrayLinkClicked", "getLinkCategory", "getAnalyticsLinkCategory", "getAgeGroupName", "(Lcom/disney/wdpro/ticketcommerce/mvp/models/AgeGroup;)Ljava/lang/String;", "Lcom/disney/wdpro/ticketcommerce/ui/model/CurrentSelectionSubtotalItem;", "currentSelectionSubtotalItem", "addCurrentSelectionSubtotal", "(Lcom/disney/wdpro/ticketcommerce/ui/model/CurrentSelectionSubtotalItem;)V", "getCurrentSelectionSubtotalItem", "()Lcom/disney/wdpro/ticketcommerce/ui/model/CurrentSelectionSubtotalItem;", "updateCurrentSelectionSubtotal", "Lcom/disney/wdpro/ticketcommerce/ui/model/TaxItem;", "taxItem", "addTax", "(Lcom/disney/wdpro/ticketcommerce/ui/model/TaxItem;)V", "updateTax", "removeTax", "removeLastNoMarginDividingLine", "removeCurrentSelectedTitle", "removeSelectedTicketNameAndValidDate", "removeSelectedTicketPricePerCount", "removeContinueButtonItem", "getTaxItem", "()Lcom/disney/wdpro/ticketcommerce/ui/model/TaxItem;", "removeCurrentSelectionSubtotal", "removeLastDividingLine", "removeCalendarDrawer", "removeCalendarErrorDrawer", "removeViewsBelowNumberOfDays", "removeViewsBelowCalendar", "removeViewsBelowTicketTypes", "removeAllViews", "isSelectedTicketPricePerCountAdded", "getSelectedTicketNameAndValidDate", "ageGroupText", "getAccessibilityAgeGroupText", "(Ljava/lang/String;)Ljava/lang/String;", com.disney.wdpro.ticketsandpasses.CouchbaseResourceConstants.HEADER, "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/ImportantDetails;", "importantDetailsList", "navigateToImportantDetails", "(Ljava/lang/String;Ljava/util/List;)V", "showLoader", "hideLoader", "Lcom/disney/wdpro/ticketcommerce/ui/model/HeaderImageItem;", "headerImageItem", "displayImageHeader", "(Lcom/disney/wdpro/ticketcommerce/ui/model/HeaderImageItem;)V", "showGeneralLoader", "showDefaultLoader", "hideGeneralLoader", "scrollToTop", "showHeader", "setScreenTitle", "getResolution", "getHeaderPlaceholderResource", "()I", "initializeQueueIt", "onQueueComplete", "Landroidx/recyclerview/widget/p;", "getLinearSmoothScrollerInstance", "()Landroidx/recyclerview/widget/p;", "resetFlow", "isAccessibilityOn", "Z", "Lcom/disney/wdpro/ticketcommerce/mvp/presenters/KConfigureTicketsPresenter;", "configureTicketsPresenter", "Lcom/disney/wdpro/ticketcommerce/mvp/presenters/KConfigureTicketsPresenter;", "getConfigureTicketsPresenter", "()Lcom/disney/wdpro/ticketcommerce/mvp/presenters/KConfigureTicketsPresenter;", "setConfigureTicketsPresenter", "(Lcom/disney/wdpro/ticketcommerce/mvp/presenters/KConfigureTicketsPresenter;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketConfigurationAdapter;", "adapter", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketConfigurationAdapter;", "Lcom/disney/wdpro/ticketcommerce/mvp/models/SellableProduct;", "sellableProduct", "Lcom/disney/wdpro/ticketcommerce/mvp/models/SellableProduct;", "Lcom/disney/wdpro/ticketcommerce/mvp/models/TicketSalesContentData;", "Lcom/disney/wdpro/ticketcommerce/ui/fragments/KTicketConfigurationFragment$NavigationListener;", "ticketConfigNavigationListener", "Lcom/disney/wdpro/ticketcommerce/ui/fragments/KTicketConfigurationFragment$NavigationListener;", "linearSmoothScroller", "Landroidx/recyclerview/widget/p;", "Lcom/disney/wdpro/ticketcommerce/ui/util/provider/TicketCommerceResourceProvider;", "ticketCommerceResourceProvider", "Lcom/disney/wdpro/ticketcommerce/ui/util/provider/TicketCommerceResourceProvider;", "Lcom/disney/wdpro/ticketcommerce/mvp/models/CMSContent;", "cmsContent", "Lcom/disney/wdpro/ticketcommerce/mvp/models/CMSContent;", TicketsAndPassesConstants.KEY_AFFILIATION, "Ljava/lang/String;", "productTypeId", "shouldResetFlow", "isQueueItOpened", "isOnQueueCompleteInvoked", "Lcom/disney/wdpro/queueit/h;", "queueItEngine", "Lcom/disney/wdpro/queueit/h;", "Companion", "NavigationListener", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KTicketConfigurationFragment extends TicketCommerceBaseFragment implements KTicketConfigurationView, KTicketConfigurationAdapter.KConfigureTicketsAdapterListener {

    @NotNull
    private static final String AFFILIATION = "AFFILIATION";

    @NotNull
    private static final String DLR = "dlr";

    @NotNull
    private static final String HTTP = "http";

    @NotNull
    private static final String MDX = "mdx";
    private static final float MILLISECONDS_PER_INCH = 100.0f;

    @NotNull
    private static final String NEW_LINE = "<br>";

    @NotNull
    private static final String PRODUCT_TYPE_ID = "PRODUCT_TYPE_ID";

    @NotNull
    private static final String TAB = "\t\t";

    @Nullable
    private KTicketConfigurationAdapter adapter;

    @Nullable
    private String affiliation;

    @Nullable
    private CMSContent cmsContent;

    @Inject
    public KConfigureTicketsPresenter configureTicketsPresenter;
    private boolean isOnQueueCompleteInvoked;
    private boolean isQueueItOpened;
    private boolean keepGuestSelection;

    @Nullable
    private p linearSmoothScroller;

    @Nullable
    private String productTypeId;

    @Nullable
    private com.disney.wdpro.queueit.h queueItEngine;

    @Nullable
    private RecyclerView recyclerView;

    @Nullable
    private SellableProduct sellableProduct;
    private boolean shouldResetFlow;

    @Nullable
    private TicketCommerceResourceProvider ticketCommerceResourceProvider;

    @Nullable
    private NavigationListener ticketConfigNavigationListener;

    @Nullable
    private TicketSalesContentData ticketSalesContentData;

    @Inject
    public x time;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = KTicketConfigurationFragment.class.getSimpleName();

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \b*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/fragments/KTicketConfigurationFragment$Companion;", "", "<init>", "()V", "NEW_LINE", "", "TAB", "TAG", "kotlin.jvm.PlatformType", KTicketConfigurationFragment.AFFILIATION, KTicketConfigurationFragment.PRODUCT_TYPE_ID, "MILLISECONDS_PER_INCH", "", "HTTP", "MDX", "DLR", "newInstance", "Lcom/disney/wdpro/ticketcommerce/ui/fragments/KTicketConfigurationFragment;", TicketsAndPassesConstants.KEY_AFFILIATION, "productTypeID", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final KTicketConfigurationFragment newInstance(@Nullable String affiliation, @Nullable String productTypeID) {
            KTicketConfigurationFragment kTicketConfigurationFragment = new KTicketConfigurationFragment();
            Bundle bundle = new Bundle();
            bundle.putString(KTicketConfigurationFragment.AFFILIATION, affiliation);
            bundle.putString(KTicketConfigurationFragment.PRODUCT_TYPE_ID, productTypeID);
            kTicketConfigurationFragment.setArguments(bundle);
            return kTicketConfigurationFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\u001e\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH&J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H&J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H&J\b\u0010\u0019\u001a\u00020\u0003H&J\b\u0010\u001a\u001a\u00020\u0003H&¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/fragments/KTicketConfigurationFragment$NavigationListener;", "", "navigateToBlockoutDatesScreen", "", "description", "", "navigateToInformationFragment", "generalDynamicDescription", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/GeneralDynamicDescription;", "navToImportantDetailsFragment", com.disney.wdpro.ticketsandpasses.CouchbaseResourceConstants.HEADER, "importantDetailsList", "", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/ImportantDetails;", "navigateToReviewAndPurchaseFragment", "body", "navigateToAvailCalendar", "url", "navigateToBrowser", DescriptionInteractorImpl.TYPE_LINK, "navigateToDeeplink", CouchbaseResourceConstants.INFO_DEEP_LINK, "persistCMSContentInActivity", "cmsContent", "Lcom/disney/wdpro/ticketcommerce/mvp/models/CMSContent;", "navigateToSalesDownFragment", "navigateToUpdateAppScreen", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface NavigationListener {
        void navToImportantDetailsFragment(@NotNull String header, @NotNull List<? extends ImportantDetails> importantDetailsList);

        void navigateToAvailCalendar(@Nullable String url);

        void navigateToBlockoutDatesScreen(@Nullable String description);

        void navigateToBrowser(@Nullable String link);

        void navigateToDeeplink(@Nullable String deeplink);

        void navigateToInformationFragment(@Nullable GeneralDynamicDescription generalDynamicDescription);

        void navigateToReviewAndPurchaseFragment(@Nullable Object body);

        void navigateToSalesDownFragment();

        void navigateToUpdateAppScreen();

        void persistCMSContentInActivity(@Nullable CMSContent cmsContent);
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DisneyThemePark.values().length];
            try {
                iArr[DisneyThemePark.DLR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DisneyThemePark.WDW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void initRecyclerView(View rootView) {
        KTicketConfigurationFragment kTicketConfigurationFragment;
        RecyclerView recyclerView;
        if (this.adapter == null) {
            this.keepGuestSelection = false;
            String string = getString(R.string.ticket_configure_calendar_accessibility_price_per_day);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            x time = getTime();
            RemoteConfiguration remoteConfiguration = this.remoteConfiguration;
            Intrinsics.checkNotNullExpressionValue(remoteConfiguration, "remoteConfiguration");
            com.disney.wdpro.commons.utils.a aVar = this.appVersionUtils;
            Intrinsics.checkNotNullExpressionValue(aVar, "appVersionUtils");
            Locale locale = this.ticketCommerceConfiguration.getThemePark().getLocale();
            Intrinsics.checkNotNullExpressionValue(locale, "getLocale(...)");
            TicketCommerceResourceProvider ticketCommerceResourceProvider = this.ticketCommerceResourceProvider;
            CouchbaseResourceManager couchbaseResourceManager = this.couchbaseResourceManager;
            Intrinsics.checkNotNullExpressionValue(couchbaseResourceManager, "couchbaseResourceManager");
            kTicketConfigurationFragment = this;
            kTicketConfigurationFragment.adapter = new KTicketConfigurationAdapter(kTicketConfigurationFragment, time, remoteConfiguration, aVar, string, locale, ticketCommerceResourceProvider, couchbaseResourceManager, this.couchbaseResourceManager.getTicketDetailsString(CouchbaseResourceConstants.LOADER), this.globalResourceManager.getHybridString(CouchbaseResourceConstants.LOADING), this.couchbaseResourceManager.getSelectNumberOfDaysString(CouchbaseResourceConstants.SELECT_NUMBER_OF_DAYS_HEADER_TITLE));
        } else {
            kTicketConfigurationFragment = this;
        }
        kTicketConfigurationFragment.recyclerView = rootView.findViewById(R.id.configure_ticket_recycler_view);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(kTicketConfigurationFragment.getContext());
        RecyclerView recyclerView2 = kTicketConfigurationFragment.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(linearLayoutManager);
        }
        RecyclerView recyclerView3 = kTicketConfigurationFragment.recyclerView;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(kTicketConfigurationFragment.adapter);
        }
        RecyclerView recyclerView4 = kTicketConfigurationFragment.recyclerView;
        if (recyclerView4 != null) {
            recyclerView4.setItemAnimator((RecyclerView.n) null);
        }
        RecyclerView recyclerView5 = kTicketConfigurationFragment.recyclerView;
        if (recyclerView5 != null) {
            Context context = kTicketConfigurationFragment.getContext();
            int i = R.dimen.margin_normal;
            int i2 = R.dimen.margin_large;
            int i3 = R.dimen.zero_dimen;
            recyclerView5.addItemDecoration(new KTicketConfigurationMarginDecorator(context, i, i2, i3, i3, i3, R.dimen.calendar_margin_top, R.dimen.section_margin));
        }
        kTicketConfigurationFragment.initSmoothScrollListener();
        if (!com.disney.wdpro.support.util.b.u(kTicketConfigurationFragment.getContext()).x() || (recyclerView = kTicketConfigurationFragment.recyclerView) == null) {
            return;
        }
        Intrinsics.checkNotNull(recyclerView);
        recyclerView.setAccessibilityDelegateCompat(new w(recyclerView) { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.KTicketConfigurationFragment.initRecyclerView.1
            public boolean onRequestSendAccessibilityEvent(ViewGroup host, View child, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(child, TicketsAndPassesConstants.CHILD);
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.getEventType() == 32768) {
                    KTicketConfigurationAdapter kTicketConfigurationAdapter = KTicketConfigurationFragment.this.adapter;
                    if (kTicketConfigurationAdapter != null ? Intrinsics.areEqual(kTicketConfigurationAdapter.isPlusSignFocusedForItemPicker(), Boolean.TRUE) : false) {
                        KTicketConfigurationAdapter kTicketConfigurationAdapter2 = KTicketConfigurationFragment.this.adapter;
                        if ((kTicketConfigurationAdapter2 != null ? kTicketConfigurationAdapter2.getSelectedTicketNameAndValidDate() : null) != null) {
                            KTicketConfigurationFragment.this.scrollToTicketNameAndValidDate();
                        }
                    }
                }
                return super/*androidx.core.view.a*/.onRequestSendAccessibilityEvent(host, child, event);
            }
        });
    }

    private final void initSmoothScrollListener() {
        this.linearSmoothScroller = new p(getContext()) { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.KTicketConfigurationFragment.initSmoothScrollListener.1
            protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                return KTicketConfigurationFragment.MILLISECONDS_PER_INCH / displayMetrics.densityDpi;
            }

            protected int getVerticalSnapPreference() {
                return -1;
            }

            protected void onStop() {
                KTicketConfigurationAdapter kTicketConfigurationAdapter = KTicketConfigurationFragment.this.adapter;
                if (kTicketConfigurationAdapter != null) {
                    kTicketConfigurationAdapter.requestAccessibilityFocusForCalendarTitle();
                }
            }
        };
    }

    @JvmStatic
    @NotNull
    public static final KTicketConfigurationFragment newInstance(@Nullable String str, @Nullable String str2) {
        return INSTANCE.newInstance(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCardAnimationFinished$lambda$0(KTicketConfigurationFragment kTicketConfigurationFragment) {
        if (kTicketConfigurationFragment.getConfigureTicketsPresenter().hasSeasonalPassFeature()) {
            kTicketConfigurationFragment.getConfigureTicketsPresenter().loadTicketTypeAndBelowViews();
        } else {
            kTicketConfigurationFragment.getConfigureTicketsPresenter().loadNumberOfDays();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void addCalendar(@NotNull CalendarItem calendarItem) {
        Intrinsics.checkNotNullParameter(calendarItem, "calendarItem");
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.addCalendar(calendarItem);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void addCalendarDrawer(@NotNull KCalendarDrawerItem calendarDrawerItem) {
        Intrinsics.checkNotNullParameter(calendarDrawerItem, "calendarDrawerItem");
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.addCalendarDrawer(calendarDrawerItem);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void addCalendarErrorDrawer(@NotNull CalendarErrorDrawerItem calendarErrorDrawerItem) {
        Intrinsics.checkNotNullParameter(calendarErrorDrawerItem, "calendarErrorDrawerItem");
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.addCalendarErrorDrawer(calendarErrorDrawerItem);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void addChangeParkDividingLine() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.addParkDividingLine();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void addContinueButton(@NotNull ContinueButtonItem continueButtonItem) {
        Intrinsics.checkNotNullParameter(continueButtonItem, "continueButtonItem");
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.addContinueButton(continueButtonItem);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void addCurrentSelectionSubtotal(@NotNull CurrentSelectionSubtotalItem currentSelectionSubtotalItem) {
        Intrinsics.checkNotNullParameter(currentSelectionSubtotalItem, "currentSelectionSubtotalItem");
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.addCurrentSelectionSubtotal(currentSelectionSubtotalItem);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void addDividingLine() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.addDividingLine();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void addImportantDetailsTitle(@NotNull ImportantDetailsTitleItem importantDetailsTitleItem) {
        Intrinsics.checkNotNullParameter(importantDetailsTitleItem, "importantDetailsTitleItem");
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.addImportantDetailsTitle(importantDetailsTitleItem);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void addNoMarginDividingLine() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.addNoMarginDividingLine();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void addParkSelection(@Nullable ChangeParkItem changeParkItem) {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.addParkSelection(changeParkItem);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void addSelectTicketTypeInfo(@NotNull TextItem textItem) {
        Intrinsics.checkNotNullParameter(textItem, "textItem");
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.addSelectTicketTypeInfo(textItem);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void addSelectTicketTypeTitleAndDescription(@NotNull HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        Intrinsics.checkNotNullParameter(headerTitleAndDescriptionItem, "headerTitleAndDescriptionItem");
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.addSelectTicketTypeTitleAndDescription(headerTitleAndDescriptionItem);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void addSelectTicketTypeWithParks(@NotNull TicketTypeWithParksItem ticketTypeWithParks) {
        Intrinsics.checkNotNullParameter(ticketTypeWithParks, "ticketTypeWithParks");
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.addSelectTicketTypeWithParks(ticketTypeWithParks);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void addSubtotal(@NotNull SubtotalItem subtotalItem) {
        Intrinsics.checkNotNullParameter(subtotalItem, "subtotalItem");
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.addSubtotal(subtotalItem);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void addTax(@NotNull TaxItem taxItem) {
        Intrinsics.checkNotNullParameter(taxItem, "taxItem");
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.addTax(taxItem);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void addTicketTypes(@NotNull SelectTicketTypeItem selectionTicketTypeItem) {
        Intrinsics.checkNotNullParameter(selectionTicketTypeItem, "selectionTicketTypeItem");
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.addTicketTypes(selectionTicketTypeItem);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void clearViews() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.clearItemsAndNotify();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void displayAlertPartyMixMaxTicket(@NotNull DisplayAlertTitleItem displayAlertTitleItem, boolean displayAlert) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(displayAlertTitleItem, "displayAlertTitleItem");
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.displayAlertPartyMixMaxTicket(displayAlertTitleItem, displayAlert);
        }
        KTicketConfigurationAdapter kTicketConfigurationAdapter2 = this.adapter;
        if ((kTicketConfigurationAdapter2 == null || kTicketConfigurationAdapter2.getPartyMixMaximumAlertPosition() != -1) && (recyclerView = this.recyclerView) != null) {
            KTicketConfigurationAdapter kTicketConfigurationAdapter3 = this.adapter;
            Intrinsics.checkNotNull(kTicketConfigurationAdapter3);
            recyclerView.smoothScrollToPosition(kTicketConfigurationAdapter3.getPartyMixMaximumAlertPosition());
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void displayImageHeader(@NotNull HeaderImageItem headerImageItem) {
        Intrinsics.checkNotNullParameter(headerImageItem, "headerImageItem");
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.addHeader(headerImageItem);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    @Nullable
    public String getAccessibilityAgeGroupText(@NotNull String ageGroupText) {
        Intrinsics.checkNotNullParameter(ageGroupText, "ageGroupText");
        return TicketCommerceAccessibilityUtils.getAgeGroupForAccessibilityWithSlash(getResources(), ageGroupText);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    @NotNull
    public String getAccessibilitySelectNumberOfDays(int dayListSize, int floorDay, int ceilingDay) {
        TicketCommerceResourceProvider ticketCommerceResourceProvider = this.ticketCommerceResourceProvider;
        Intrinsics.checkNotNull(ticketCommerceResourceProvider);
        String strProvideSelectNumberOfDays = ticketCommerceResourceProvider.provideSelectNumberOfDays(dayListSize, floorDay, ceilingDay);
        Intrinsics.checkNotNullExpressionValue(strProvideSelectNumberOfDays, "provideSelectNumberOfDays(...)");
        return strProvideSelectNumberOfDays;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    @Nullable
    public String getAgeGroupName(@NotNull AgeGroup ageGroup) {
        Intrinsics.checkNotNullParameter(ageGroup, TicketCommerceConstants.AGE_GROUP_OPTION_TYPE);
        TicketCommerceResourceProvider ticketCommerceResourceProvider = this.ticketCommerceResourceProvider;
        if (ticketCommerceResourceProvider != null) {
            return ticketCommerceResourceProvider.provideTicketAgeGroupText(ageGroup);
        }
        return null;
    }

    @NotNull
    public String getAnalyticsLinkCategory() {
        return AnalyticsContextData.TKT_SALES;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceBaseFragment
    @NotNull
    public String getAnalyticsPageDetailName() {
        return AnalyticsContextData.CONFIGURE_TICKETS_PAGE_DETAIL_NAME;
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    @Nullable
    public KCalendarDrawerItem getCalendarDrawerItem() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            return kTicketConfigurationAdapter.getCalendarDrawerItem();
        }
        return null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    @Nullable
    public CalendarErrorDrawerItem getCalendarErrorDrawerItem() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            return kTicketConfigurationAdapter.getCalendarErrorDrawerItem();
        }
        return null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    @Nullable
    public CalendarItem getCalendarItem() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            return kTicketConfigurationAdapter.getCalendarItem();
        }
        return null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    @Nullable
    public HeaderTitleAndDescriptionItem getChangeParkTitleAndDescription() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        Intrinsics.checkNotNull(kTicketConfigurationAdapter);
        return kTicketConfigurationAdapter.getChangeParkTitleAndDescription();
    }

    @NotNull
    public final KConfigureTicketsPresenter getConfigureTicketsPresenter() {
        KConfigureTicketsPresenter kConfigureTicketsPresenter = this.configureTicketsPresenter;
        if (kConfigureTicketsPresenter != null) {
            return kConfigureTicketsPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("configureTicketsPresenter");
        return null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    @Nullable
    public ContinueButtonItem getContinueButtonItem() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            return kTicketConfigurationAdapter.getContinueButtonItem();
        }
        return null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    @Nullable
    public HeaderTitleAndDescriptionItem getCurrentSelectedTitle() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            return kTicketConfigurationAdapter.getCurrentSelectedTitle();
        }
        return null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    @Nullable
    public CurrentSelectionSubtotalItem getCurrentSelectionSubtotalItem() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            return kTicketConfigurationAdapter.getCurrentSelectionSubtotalItem();
        }
        return null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public int getHeaderPlaceholderResource() {
        DisneyThemePark themePark = this.ticketCommerceConfiguration.getThemePark();
        int i = themePark == null ? -1 : WhenMappings.$EnumSwitchMapping$0[themePark.ordinal()];
        if (i != 1) {
            return i != 2 ? R.drawable.ticket_sales_landing_header_wdw : R.drawable.ticket_sales_landing_header_wdw;
        }
        return R.drawable.ticket_sales_landing_header_dlr;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    @Nullable
    public ImportantDetailsTitleItem getImportantDetailsTitle() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            return kTicketConfigurationAdapter.getImportantDetailsTitle();
        }
        return null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    @Nullable
    public ImportantInformationSectionItem getImportantInformationSectionItem() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        Intrinsics.checkNotNull(kTicketConfigurationAdapter);
        return kTicketConfigurationAdapter.getImportantInformationSectionItem();
    }

    @NotNull
    public final p getLinearSmoothScrollerInstance() {
        final Context context = getContext();
        return new p(context) { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.KTicketConfigurationFragment$getLinearSmoothScrollerInstance$linearSmoothScrollerInstance$1
            protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                return 100.0f / displayMetrics.densityDpi;
            }

            protected int getVerticalSnapPreference() {
                return -1;
            }

            protected void onStop() {
                KTicketConfigurationAdapter kTicketConfigurationAdapter = this.this$0.adapter;
                if (kTicketConfigurationAdapter != null) {
                    kTicketConfigurationAdapter.requestAccessibilityFocusForCalendarTitle();
                }
            }
        };
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.BaseView
    @NotNull
    public String getLinkCategory() {
        return getAnalyticsLinkCategory();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    @Nullable
    public HeaderTitleAndDescriptionItem getNumberOfDaysTitleAndDescription() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        Intrinsics.checkNotNull(kTicketConfigurationAdapter);
        return kTicketConfigurationAdapter.getNumberOfDaysTitleAndDescription();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    @Nullable
    public List<PartyMixItem> getPartyMixItems() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            return kTicketConfigurationAdapter.getPartyMixItems();
        }
        return null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    @Nullable
    public List<PricePerCountItem> getPricePerCountItems() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            return kTicketConfigurationAdapter.getPricePerCountItems();
        }
        return null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    @Nullable
    public String getResolution() {
        int i = getResources().getDisplayMetrics().densityDpi;
        if (i == 120) {
            return ScreenResolutionConstants.LDPI;
        }
        if (i == 160) {
            return ScreenResolutionConstants.MDPI;
        }
        if (i == 240) {
            return ScreenResolutionConstants.HDPI;
        }
        if (i != 480) {
            return i != 640 ? ScreenResolutionConstants.XHDPI : ScreenResolutionConstants.XXXHDPI;
        }
        return ScreenResolutionConstants.XXHDPI;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceBaseFragment, com.disney.wdpro.ticketcommerce.ui.fragments.SalesFragment
    @Nullable
    public String getScreenTitle() {
        CouchbaseResourceManager couchbaseResourceManager = this.couchbaseResourceManager;
        if (couchbaseResourceManager != null) {
            return couchbaseResourceManager.getTicketDetailsString("navigationTitle");
        }
        return null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    @Nullable
    public SelectTicketTypeItem getSelectTicketType() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            return kTicketConfigurationAdapter.getSelectTicketType();
        }
        return null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    @Nullable
    public DayItem getSelectedDayItem() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            return kTicketConfigurationAdapter.getSelectedDayItem();
        }
        return null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    @Nullable
    public ParkItem getSelectedParkItem() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            return kTicketConfigurationAdapter.getSelectedParkItem();
        }
        return null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    @Nullable
    public HeaderTitleAndDescriptionItem getSelectedTicketNameAndValidDate() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            return kTicketConfigurationAdapter.getSelectedTicketNameAndValidDate();
        }
        return null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    @Nullable
    public String getSubtotalDisclaimers() {
        return getResources().getString(R.string.subtotal_disclaimer);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    @Nullable
    public SubtotalItem getSubtotalItem() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            return kTicketConfigurationAdapter.getSubtotalItem();
        }
        return null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    @Nullable
    public TaxItem getTaxItem() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            return kTicketConfigurationAdapter.getTaxItem();
        }
        return null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    @Nullable
    public TicketTypeWithParksItem getTicketTypeWithParks() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            return kTicketConfigurationAdapter.getTicketTypeWithParks();
        }
        return null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    @Nullable
    public SelectTicketTypeItem getTicketTypes() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            return kTicketConfigurationAdapter.getTicketTypes();
        }
        return null;
    }

    @NotNull
    public final x getTime() {
        x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceBaseFragment, com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView
    public void hideErrorBanner() {
        super.hideErrorBanner();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void hideGeneralLoader() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.hideLoader();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void hideLoader() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.hideLoader();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void initializeQueueIt() {
        this.isOnQueueCompleteInvoked = false;
        QueueItEngineOptions queueItEngineOptions = new QueueItEngineOptions();
        queueItEngineOptions.d(false);
        r activity = getActivity();
        RemoteConfiguration remoteConfiguration = this.remoteConfiguration;
        Intrinsics.checkNotNullExpressionValue(remoteConfiguration, "remoteConfiguration");
        String asString = RemoteConfigurationKt.getAsString(remoteConfiguration, "waitingRoomCustomerId");
        RemoteConfiguration remoteConfiguration2 = this.remoteConfiguration;
        Intrinsics.checkNotNullExpressionValue(remoteConfiguration2, "remoteConfiguration");
        com.disney.wdpro.queueit.h hVar = new com.disney.wdpro.queueit.h(activity, asString, RemoteConfigurationKt.getAsString(remoteConfiguration2, "ticketSalesWaitingRoomId"), (String) null, (String) null, new m() { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.KTicketConfigurationFragment.initializeQueueIt.1
            protected void onError(com.disney.wdpro.queueit.a error, String errorMessage) {
                KTicketConfigurationFragment.this.onQueueComplete();
            }

            protected void onQueueActivityClosed() {
                if (KTicketConfigurationFragment.this.getActivity() != null && !KTicketConfigurationFragment.this.isOnQueueCompleteInvoked) {
                    r activity2 = KTicketConfigurationFragment.this.getActivity();
                    Intrinsics.checkNotNull(activity2);
                    activity2.finish();
                }
                KTicketConfigurationFragment.this.isOnQueueCompleteInvoked = false;
                KTicketConfigurationFragment.this.isQueueItOpened = false;
            }

            protected void onQueueDisabled(com.disney.wdpro.queueit.e queueDisabledInfo) {
                if (queueDisabledInfo != null) {
                    queueDisabledInfo.a();
                }
                KTicketConfigurationFragment.this.onQueueComplete();
            }

            protected void onQueueItUnavailable() {
                KTicketConfigurationFragment.this.onQueueComplete();
            }

            protected void onQueuePassed(n queuePassedInfo) {
                Intrinsics.checkNotNullParameter(queuePassedInfo, "queuePassedInfo");
                queuePassedInfo.a();
                KTicketConfigurationFragment.this.onQueueComplete();
            }

            protected void onQueueViewWillOpen() {
                KTicketConfigurationFragment.this.isQueueItOpened = true;
            }

            protected void onSessionRestart(com.disney.wdpro.queueit.h queueITEngine) {
                Intrinsics.checkNotNullParameter(queueITEngine, "queueITEngine");
                if (KTicketConfigurationFragment.this.getActivity() != null) {
                    try {
                        queueITEngine.e(KTicketConfigurationFragment.this.getActivity());
                    } catch (com.disney.wdpro.queueit.i unused) {
                        Toast.makeText((Context) KTicketConfigurationFragment.this.getActivity(), (CharSequence) "Please try again.", 1).show();
                    }
                }
            }

            protected void onUserExited() {
            }

            protected void onWebViewClosed() {
            }
        }, queueItEngineOptions);
        this.queueItEngine = hVar;
        try {
            hVar.e(getActivity());
        } catch (com.disney.wdpro.queueit.i e) {
            e.printStackTrace();
            Toast.makeText((Context) getActivity(), (CharSequence) "Please try again.", 1).show();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public boolean isAccessibilityOn() {
        return com.disney.wdpro.support.util.b.u(getContext()).x();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public boolean isSelectedTicketPricePerCountAdded() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        Intrinsics.checkNotNull(kTicketConfigurationAdapter);
        return kTicketConfigurationAdapter.isSelectedTicketPricePerCountAdded();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    /* JADX INFO: renamed from: keepGuestSelection, reason: from getter */
    public boolean getKeepGuestSelection() {
        return this.keepGuestSelection;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void navigateToBrowser(@Nullable String url) {
        NavigationListener navigationListener = this.ticketConfigNavigationListener;
        if (navigationListener != null) {
            navigationListener.navigateToBrowser(url);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void navigateToConfirmPurchaseScreen(@NotNull Object body) {
        Intrinsics.checkNotNullParameter(body, "body");
        NavigationListener navigationListener = this.ticketConfigNavigationListener;
        if (navigationListener != null) {
            navigationListener.navigateToReviewAndPurchaseFragment(body);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void navigateToImportantDetails(@NotNull String header, @NotNull List<? extends ImportantDetails> importantDetailsList) {
        Intrinsics.checkNotNullParameter(header, com.disney.wdpro.ticketsandpasses.CouchbaseResourceConstants.HEADER);
        Intrinsics.checkNotNullParameter(importantDetailsList, "importantDetailsList");
        NavigationListener navigationListener = this.ticketConfigNavigationListener;
        if (navigationListener != null) {
            navigationListener.navToImportantDetailsFragment(header, importantDetailsList);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void navigateToSalesDownScreen() {
        hideErrorBanner();
        NavigationListener navigationListener = this.ticketConfigNavigationListener;
        if (navigationListener != null) {
            navigationListener.navigateToSalesDownFragment();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void navigateToUpdateAppScreen() {
        NavigationListener navigationListener = this.ticketConfigNavigationListener;
        if (navigationListener != null) {
            navigationListener.navigateToUpdateAppScreen();
        }
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        getConfigureTicketsPresenter().attachView(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.ticketcommerce.di.TicketCommerceComponentProvider");
        TicketCommerceComponent ticketCommerceComponent = ((TicketCommerceComponentProvider) application).getTicketCommerceComponent();
        ticketCommerceComponent.inject(this);
        this.ticketCommerceResourceProvider = ticketCommerceComponent.getTicketCommerceResourceProvider();
        this.ticketConfigNavigationListener = (NavigationListener) context;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.KTicketConfigurationAdapter.KConfigureTicketsAdapterListener
    public void onAvailCalendarLinkClicked(@NotNull String url, @NotNull String ctaText) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(ctaText, "ctaText");
        KConfigureTicketsPresenter configureTicketsPresenter = getConfigureTicketsPresenter();
        if (configureTicketsPresenter != null) {
            configureTicketsPresenter.trackViewCalendarAction(ctaText);
        }
        NavigationListener navigationListener = this.ticketConfigNavigationListener;
        if (navigationListener != null) {
            navigationListener.navigateToAvailCalendar(url);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.KTicketConfigurationAdapter.KConfigureTicketsAdapterListener
    public void onBlockoutDatesApplyClicked(@NotNull String offerName, @NotNull String description) {
        Intrinsics.checkNotNullParameter(offerName, "offerName");
        Intrinsics.checkNotNullParameter(description, "description");
        KConfigureTicketsPresenter configureTicketsPresenter = getConfigureTicketsPresenter();
        if (configureTicketsPresenter != null) {
            configureTicketsPresenter.trackBlockoutDatesApplyLink(offerName);
        }
        NavigationListener navigationListener = this.ticketConfigNavigationListener;
        if (navigationListener != null) {
            navigationListener.navigateToBlockoutDatesScreen(description);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.KTicketConfigurationAdapter.KConfigureTicketsAdapterListener
    public void onBlockoutDatesLinkClicked(@NotNull String offerName, @NotNull String description) {
        Intrinsics.checkNotNullParameter(offerName, "offerName");
        Intrinsics.checkNotNullParameter(description, "description");
        KConfigureTicketsPresenter configureTicketsPresenter = getConfigureTicketsPresenter();
        if (configureTicketsPresenter != null) {
            configureTicketsPresenter.trackBlockoutDatesLink(offerName);
        }
        NavigationListener navigationListener = this.ticketConfigNavigationListener;
        if (navigationListener != null) {
            navigationListener.navigateToBlockoutDatesScreen(description);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.KTicketConfigurationAdapter.KConfigureTicketsAdapterListener
    public void onCalendarDateSelected(@NotNull Calendar date) {
        Intrinsics.checkNotNullParameter(date, "date");
        KConfigureTicketsPresenter configureTicketsPresenter = getConfigureTicketsPresenter();
        if (configureTicketsPresenter != null) {
            configureTicketsPresenter.onCalendarDateSelected(date);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.KTicketConfigurationAdapter.KConfigureTicketsAdapterListener
    public void onCardAnimationFinished(@NotNull ProductType item) {
        Intrinsics.checkNotNullParameter(item, "item");
        RecyclerView recyclerView = this.recyclerView;
        Intrinsics.checkNotNull(recyclerView);
        recyclerView.post(new Runnable() { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.e
            @Override // java.lang.Runnable
            public final void run() {
                KTicketConfigurationFragment.onCardAnimationFinished$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.KTicketConfigurationAdapter.KConfigureTicketsAdapterListener
    public void onChangedMonth(@NotNull Calendar calendar) {
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        KConfigureTicketsPresenter configureTicketsPresenter = getConfigureTicketsPresenter();
        if (configureTicketsPresenter != null) {
            configureTicketsPresenter.onChangedMonth(calendar);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.KTicketConfigurationAdapter.KConfigureTicketsAdapterListener
    public void onContinueButtonSelected() {
        this.keepGuestSelection = true;
        KConfigureTicketsPresenter configureTicketsPresenter = getConfigureTicketsPresenter();
        if (configureTicketsPresenter != null) {
            configureTicketsPresenter.onContinueButtonSelected();
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        Intrinsics.checkNotNull(arguments);
        this.affiliation = arguments.getString(AFFILIATION);
        this.productTypeId = arguments.getString(PRODUCT_TYPE_ID);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_configure_tickets, container, false);
        Intrinsics.checkNotNull(viewInflate);
        initRecyclerView(viewInflate);
        return viewInflate;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.KTicketConfigurationAdapter.KConfigureTicketsAdapterListener
    public void onImportantDetailsSelected() {
        this.keepGuestSelection = true;
        KConfigureTicketsPresenter configureTicketsPresenter = getConfigureTicketsPresenter();
        if (configureTicketsPresenter != null) {
            configureTicketsPresenter.onImportantDetailsSelected();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.KTicketConfigurationAdapter.KConfigureTicketsAdapterListener
    public void onItemPickerValueChanged(@NotNull PartyMixItem item, int value) {
        Intrinsics.checkNotNullParameter(item, "item");
        KConfigureTicketsPresenter configureTicketsPresenter = getConfigureTicketsPresenter();
        if (configureTicketsPresenter != null) {
            configureTicketsPresenter.onItemPickerValueChanged(item, value);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.KTicketConfigurationAdapter.KConfigureTicketsAdapterListener
    public void onLearnMoreClicked(@NotNull GeneralDynamicDescription generalDynamicDescription) {
        Intrinsics.checkNotNullParameter(generalDynamicDescription, "generalDynamicDescription");
        NavigationListener navigationListener = this.ticketConfigNavigationListener;
        if (navigationListener != null) {
            navigationListener.navigateToInformationFragment(generalDynamicDescription);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.KTicketConfigurationAdapter.KConfigureTicketsAdapterListener
    public void onLowestPriceSelected(@NotNull String link) {
        Intrinsics.checkNotNullParameter(link, DescriptionInteractorImpl.TYPE_LINK);
        KConfigureTicketsPresenter configureTicketsPresenter = getConfigureTicketsPresenter();
        if (configureTicketsPresenter != null) {
            configureTicketsPresenter.trackOnLowestPricesSelectedLink();
        }
        KConfigureTicketsPresenter configureTicketsPresenter2 = getConfigureTicketsPresenter();
        if (configureTicketsPresenter2 != null) {
            configureTicketsPresenter2.onLowestPricesSelected(link);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.KTicketConfigurationAdapter.KConfigureTicketsAdapterListener
    public void onNumberOfDaysDescriptionSelected(@Nullable GeneralDynamicDescription generalDynamicDescription) {
        this.keepGuestSelection = true;
        NavigationListener navigationListener = this.ticketConfigNavigationListener;
        if (navigationListener != null) {
            navigationListener.navigateToInformationFragment(generalDynamicDescription);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.KTicketConfigurationAdapter.KConfigureTicketsAdapterListener
    public void onNumberOfDaysSelected(@NotNull DayItem dayItem) {
        Intrinsics.checkNotNullParameter(dayItem, "dayItem");
        KConfigureTicketsPresenter configureTicketsPresenter = getConfigureTicketsPresenter();
        if (configureTicketsPresenter != null) {
            configureTicketsPresenter.onNumberOfDaysSelected(dayItem);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.KTicketConfigurationAdapter.KConfigureTicketsAdapterListener
    public void onParkSelected(@Nullable ParkItem parkItem) {
        KConfigureTicketsPresenter configureTicketsPresenter = getConfigureTicketsPresenter();
        if (configureTicketsPresenter != null) {
            configureTicketsPresenter.onParkSelected(parkItem);
        }
    }

    public void onPause() {
        KConfigureTicketsPresenter configureTicketsPresenter = getConfigureTicketsPresenter();
        if (configureTicketsPresenter != null) {
            configureTicketsPresenter.detachView();
        }
        super.onPause();
    }

    public final void onQueueComplete() {
        this.isOnQueueCompleteInvoked = true;
        getConfigureTicketsPresenter().onQueueComplete();
        if (this.isQueueItOpened) {
            return;
        }
        getConfigureTicketsPresenter().fetchData(this.affiliation, this.productTypeId);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.SalesFragment
    public void onResume() {
        super.onResume();
        KConfigureTicketsPresenter configureTicketsPresenter = getConfigureTicketsPresenter();
        if (configureTicketsPresenter != null) {
            configureTicketsPresenter.attachView(this);
        }
        setScreenTitle();
        boolean z = this.shouldResetFlow;
        if (z) {
            getConfigureTicketsPresenter().resetFlow();
            getConfigureTicketsPresenter().init(this.affiliation, this.productTypeId);
        } else if (z || !this.isOnQueueCompleteInvoked) {
            RecyclerView recyclerView = this.recyclerView;
            Intrinsics.checkNotNull(recyclerView);
            RecyclerView.h adapter = recyclerView.getAdapter();
            Intrinsics.checkNotNull(adapter);
            if (adapter.getItemCount() < 3) {
                getConfigureTicketsPresenter().init(this.affiliation, this.productTypeId);
            }
        } else {
            getConfigureTicketsPresenter().fetchData(this.affiliation, this.productTypeId);
        }
        this.shouldResetFlow = false;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.KTicketConfigurationAdapter.KConfigureTicketsAdapterListener
    public void onSelectNumberOfDaysAnimationEnd(@NotNull HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        Intrinsics.checkNotNullParameter(headerTitleAndDescriptionItem, "headerTitleAndDescriptionItem");
        KConfigureTicketsPresenter configureTicketsPresenter = getConfigureTicketsPresenter();
        if (configureTicketsPresenter != null) {
            configureTicketsPresenter.onSelectNumberOfDaysAnimationEnd(headerTitleAndDescriptionItem);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.KTicketConfigurationAdapter.KConfigureTicketsAdapterListener
    public void onTicketTypeSelected(@NotNull TicketTypeItem ticketTypeItem) {
        Intrinsics.checkNotNullParameter(ticketTypeItem, "ticketTypeItem");
        KConfigureTicketsPresenter configureTicketsPresenter = getConfigureTicketsPresenter();
        if (configureTicketsPresenter != null) {
            configureTicketsPresenter.onTicketTypeSelected(ticketTypeItem);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.KTicketConfigurationAdapter.KConfigureTicketsAdapterListener
    public void onTrayLinkClicked(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        NavigationListener navigationListener = this.ticketConfigNavigationListener;
        if (navigationListener != null) {
            navigationListener.navigateToBrowser(url);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void removeAllViews() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.removeAllViews();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void removeCalendarDrawer() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.removeCalendarDrawer();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void removeCalendarErrorDrawer() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.removeCalendarErrorDrawer();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void removeCalendarTitle() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.removeCalendarTitle();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void removeChangePark() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.removeChangePark();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void removeContinueButtonItem() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.removeContinueButtonItem();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void removeCurrentSelectedTitle() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.removeCurrentSelectedTitle();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void removeCurrentSelectionSubtotal() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.removeCurrentSelectionSubtotal();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void removeLastDividingLine() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.removeLastDividingLine();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void removeLastNoMarginDividingLine() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.removeLastNoMarginDivideLine();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void removeSelectTicketType() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.removeSelectTicketType();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void removeSelectTicketTypeInfo() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.removeSelectTicketTypeInfo();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void removeSelectTicketTypeTitleAndDescription() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.removeSelectTicketTypeTitleAndDescription();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void removeSelectTicketTypeWithParks() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.removeSelectTicketTypeWithParks();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void removeSelectedTicketNameAndValidDate() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.removeSelectedTicketNameAndValidDate();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void removeSelectedTicketPricePerCount() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.removeSelectedTicketPricePerCount();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void removeTax() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.removeTax();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void removeViewsAfterParkSelection() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.removeViewsAfterParkSelection();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void removeViewsBelowCalendar() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.removeViewsBelowCalendar();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void removeViewsBelowNumberOfDays() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.removeViewsBelowNumberOfDays();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void removeViewsBelowTicketTypes() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.removeViewsBelowTicketTypes();
        }
    }

    public final void resetFlow() {
        this.keepGuestSelection = false;
        this.shouldResetFlow = true;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void scrollToCalendar() {
        RecyclerView.q layoutManager;
        p pVar = this.linearSmoothScroller;
        Intrinsics.checkNotNull(pVar);
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        Intrinsics.checkNotNull(kTicketConfigurationAdapter);
        pVar.setTargetPosition(kTicketConfigurationAdapter.getCalendarPosition());
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        layoutManager.startSmoothScroll(this.linearSmoothScroller);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void scrollToCalendarHeader() {
        RecyclerView.q layoutManager;
        p pVar = this.linearSmoothScroller;
        Intrinsics.checkNotNull(pVar);
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        Intrinsics.checkNotNull(kTicketConfigurationAdapter);
        pVar.setTargetPosition(kTicketConfigurationAdapter.getCalendarTitlePosition());
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        layoutManager.startSmoothScroll(this.linearSmoothScroller);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void scrollToParkSelectionHeader() {
        RecyclerView.q layoutManager;
        p pVar = this.linearSmoothScroller;
        Intrinsics.checkNotNull(pVar);
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        Intrinsics.checkNotNull(kTicketConfigurationAdapter);
        pVar.setTargetPosition(kTicketConfigurationAdapter.getChangeParkTitleAndDescriptionPosition());
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        layoutManager.startSmoothScroll(this.linearSmoothScroller);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void scrollToPartyMix() {
        RecyclerView.q layoutManager;
        p linearSmoothScrollerInstance = getLinearSmoothScrollerInstance();
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            linearSmoothScrollerInstance.setTargetPosition(kTicketConfigurationAdapter.getPartyMixPosition());
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
                return;
            }
            layoutManager.startSmoothScroll(linearSmoothScrollerInstance);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void scrollToSelectTicketType() {
        RecyclerView.q layoutManager;
        p linearSmoothScrollerInstance = getLinearSmoothScrollerInstance();
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            linearSmoothScrollerInstance.setTargetPosition(kTicketConfigurationAdapter.getSelectTicketTypeTitlePosition());
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
                return;
            }
            layoutManager.startSmoothScroll(linearSmoothScrollerInstance);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void scrollToTicketNameAndValidDate() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter;
        RecyclerView.q layoutManager;
        p linearSmoothScrollerInstance = getLinearSmoothScrollerInstance();
        if (!com.disney.wdpro.support.util.b.u(getContext()).x() || (kTicketConfigurationAdapter = this.adapter) == null) {
            return;
        }
        linearSmoothScrollerInstance.setTargetPosition(kTicketConfigurationAdapter.getTicketNameAndValidDatePosition());
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        layoutManager.startSmoothScroll(linearSmoothScrollerInstance);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void scrollToTop() {
        RecyclerView recyclerView;
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        Intrinsics.checkNotNull(kTicketConfigurationAdapter);
        int headerImagePosition = kTicketConfigurationAdapter.getHeaderImagePosition();
        if (headerImagePosition == -1 || (recyclerView = this.recyclerView) == null) {
            return;
        }
        recyclerView.scrollToPosition(headerImagePosition);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void setCalendarTitle(@NotNull CalendarTitleAndDescriptionItem titleAndDescriptionItem) {
        Intrinsics.checkNotNullParameter(titleAndDescriptionItem, "titleAndDescriptionItem");
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.setCalendarTitle(titleAndDescriptionItem);
        }
    }

    public final void setConfigureTicketsPresenter(@NotNull KConfigureTicketsPresenter kConfigureTicketsPresenter) {
        Intrinsics.checkNotNullParameter(kConfigureTicketsPresenter, "<set-?>");
        this.configureTicketsPresenter = kConfigureTicketsPresenter;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void setImportantInformation(@NotNull ImportantInformationSectionItem importantInformation) {
        Intrinsics.checkNotNullParameter(importantInformation, "importantInformation");
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.addImportantInformation(importantInformation);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void setNumberOfDays(@NotNull NumberOfDaysItem numberOfDaysItem) {
        Intrinsics.checkNotNullParameter(numberOfDaysItem, "numberOfDaysItem");
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.addNumberOfDays(numberOfDaysItem);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void setPartyMix(@NotNull HeaderTitleAndDescriptionItem titleAndDescriptionItem, @NotNull List<? extends PartyMixItem> partyMixItems) {
        Intrinsics.checkNotNullParameter(titleAndDescriptionItem, "titleAndDescriptionItem");
        Intrinsics.checkNotNullParameter(partyMixItems, "partyMixItems");
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.setPartyMixTitle(titleAndDescriptionItem);
        }
        KTicketConfigurationAdapter kTicketConfigurationAdapter2 = this.adapter;
        if (kTicketConfigurationAdapter2 != null) {
            kTicketConfigurationAdapter2.setPartyMix(partyMixItems);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceBaseFragment, com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void setScreenTitle() {
        super.setScreenTitle();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void setSelectedProductType(@NotNull ProductType productType, @NotNull AgeGroup ageGroup) {
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(ageGroup, TicketCommerceConstants.AGE_GROUP_OPTION_TYPE);
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.setProductType(productType);
        }
        KTicketConfigurationAdapter kTicketConfigurationAdapter2 = this.adapter;
        if (kTicketConfigurationAdapter2 != null) {
            kTicketConfigurationAdapter2.setAgeGroup(ageGroup);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void setSelectedTicketNameAndValidDate(@NotNull HeaderTitleAndDescriptionItem titleAndDescriptionItem) {
        Intrinsics.checkNotNullParameter(titleAndDescriptionItem, "titleAndDescriptionItem");
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.setSelectedTicketTitleAndDescription(titleAndDescriptionItem);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void setSelectedTicketPricePerCount(@NotNull List<? extends PricePerCountItem> pricePerCountItems) {
        Intrinsics.checkNotNullParameter(pricePerCountItems, "pricePerCountItems");
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.setSelectedTicketPricePerCount(pricePerCountItems);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void setSelectedTicketTitle(@NotNull HeaderTitleAndDescriptionItem selectedTicketTitleItem) {
        Intrinsics.checkNotNullParameter(selectedTicketTitleItem, "selectedTicketTitleItem");
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.setSelectedTicketTitle(selectedTicketTitleItem);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void setTicketSalesContentData(@Nullable TicketSalesContentData ticketSalesContentData) {
        this.ticketSalesContentData = ticketSalesContentData;
    }

    public final void setTime(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void setTitleAndDescription(@Nullable HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.addTitleAndDescription(headerTitleAndDescriptionItem);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void showDefaultLoader() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.showLoader();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void showErrorBanner(@NotNull final Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (isErrorBannerDismissed()) {
            showErrorBanner(TAG, throwable, new com.disney.wdpro.support.dialog.p.d() { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.KTicketConfigurationFragment.showErrorBanner.1
                public void onErrorBannerDismiss(String tag) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                }

                public void onErrorBannerRetry(String tag) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Throwable th = throwable;
                    if (th != null && Intrinsics.areEqual(EntitlementErrorHelper.MISSING_CHECKOUT_BODY_ERROR_MESSAGE, th.getMessage())) {
                        this.onContinueButtonSelected();
                        return;
                    }
                    KConfigureTicketsPresenter configureTicketsPresenter = this.getConfigureTicketsPresenter();
                    if (configureTicketsPresenter != null) {
                        configureTicketsPresenter.retryFetchCalendarPrices();
                    }
                }
            });
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void showErrorBannerWithCustomMessage(@NotNull String title, @NotNull String message) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, CouchbaseResourceConstants.MESSAGE);
        hideErrorBanner();
        showErrorBannerWithCustomMessage(TAG, title, message, false, false, new com.disney.wdpro.support.dialog.p.d() { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.KTicketConfigurationFragment.showErrorBannerWithCustomMessage.1
            public void onErrorBannerDismiss(String tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
            }

            public void onErrorBannerRetry(String tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
            }
        });
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void showGeneralLoader() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.showGeneralLoader();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceBaseFragment, com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void showHeader() {
        super.showHeader();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void showLoader() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.showLoader();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void showLowestPriceMonthsScreen(@NotNull List<String> lowestPrices, int numberOfDays, @Nullable String link) {
        Intrinsics.checkNotNullParameter(lowestPrices, "lowestPrices");
        this.keepGuestSelection = true;
        Intrinsics.checkNotNull(link);
        if (StringsKt.startsWith$default(link, HTTP, false, 2, (Object) null) && URLUtil.isValidUrl(link)) {
            NavigationListener navigationListener = this.ticketConfigNavigationListener;
            if (navigationListener != null) {
                navigationListener.navigateToBrowser(link);
                return;
            }
            return;
        }
        if (StringsKt.startsWith$default(link, MDX, false, 2, (Object) null) || StringsKt.startsWith$default(link, DLR, false, 2, (Object) null)) {
            NavigationListener navigationListener2 = this.ticketConfigNavigationListener;
            if (navigationListener2 != null) {
                navigationListener2.navigateToDeeplink(link);
                return;
            }
            return;
        }
        String lowestRateString = this.couchbaseResourceManager.getLowestRateString("title");
        String strReplace$default = StringsKt.replace$default(this.couchbaseResourceManager.getLowestRateString("description"), "[numDays]", String.valueOf(numberOfDays), false, 4, (Object) null);
        String str = "";
        if (!com.disney.wdpro.commons.utils.d.a(lowestPrices)) {
            Iterator<String> it = lowestPrices.iterator();
            while (it.hasNext()) {
                str = str + "<br>\t\t" + getString(R.string.ticket_sales_bullet_item, new Object[]{it.next()});
            }
        }
        String str2 = strReplace$default + NEW_LINE + str;
        GeneralDynamicDescription generalDynamicDescription = new GeneralDynamicDescription();
        generalDynamicDescription.setLinkTitle(lowestRateString);
        generalDynamicDescription.setLinkDescription(str2);
        NavigationListener navigationListener3 = this.ticketConfigNavigationListener;
        if (navigationListener3 != null) {
            navigationListener3.navigateToInformationFragment(generalDynamicDescription);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void updateCalendar() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter;
        RecyclerView recyclerView = this.recyclerView;
        Intrinsics.checkNotNull(recyclerView);
        if (recyclerView.isComputingLayout() || (kTicketConfigurationAdapter = this.adapter) == null) {
            return;
        }
        kTicketConfigurationAdapter.updateCalendar();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void updateCalendarDrawer() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.updateCalendarDrawer();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void updateCalendarErrorDrawer() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.updateCalendarErrorDrawer();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void updateCurrentSelectionSubtotal() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.updateCurrentSelectionSubtotal();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void updatePartyMix(@Nullable List<? extends PartyMixItem> partyMixItems) {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.updatePartyMix(partyMixItems);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void updateSelectedTicketNameAndValidDate() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.updateSelectedTicketTitleAndDescription();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void updateSelectedTicketPricePerCount(@Nullable List<? extends PricePerCountItem> pricePerCountItems) {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.updateSelectedTicketPricePerCount(pricePerCountItems);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void updateSubtotal(@NotNull SubtotalItem subtotalItem) {
        Intrinsics.checkNotNullParameter(subtotalItem, "subtotalItem");
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.updateSubtotal(subtotalItem);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void updateTax() {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.updateTax();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void updateTicketTypeWithParks(@NotNull TicketTypeWithParksItem ticketTypeWithParks, boolean hasParkSelected) {
        Intrinsics.checkNotNullParameter(ticketTypeWithParks, "ticketTypeWithParks");
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.updateTicketTypeWithParks(ticketTypeWithParks, hasParkSelected);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KTicketConfigurationView
    public void updateTicketTypes(@Nullable SelectTicketTypeItem selectTicketTypeItem) {
        KTicketConfigurationAdapter kTicketConfigurationAdapter = this.adapter;
        if (kTicketConfigurationAdapter != null) {
            kTicketConfigurationAdapter.updateTicketTypes(selectTicketTypeItem);
        }
    }
}

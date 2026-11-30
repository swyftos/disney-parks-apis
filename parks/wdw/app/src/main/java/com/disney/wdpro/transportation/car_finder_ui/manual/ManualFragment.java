package com.disney.wdpro.transportation.car_finder_ui.manual;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.NumberPicker;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.core.view.r0;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.d0;
import androidx.lifecycle.u1;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.transportation.car_finder_ui.R;
import com.disney.wdpro.transportation.car_finder_ui.databinding.FragmentManualBinding;
import com.disney.wdpro.transportation.car_finder_ui.databinding.ItemLocationSelectedBinding;
import com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderViewModel;
import com.disney.wdpro.transportation.car_finder_ui.di.CarFinderComponent;
import com.disney.wdpro.transportation.car_finder_ui.di.CarFinderComponentProvider;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.CarFinderModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.GarageModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.GridModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.GuestParkingModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LevelModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.ParkListCopiesModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.ParkModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.SectionModel;
import com.disney.wdpro.transportation.car_finder_ui.util.CarLocatorAnalyticsUtils;
import com.disney.wdpro.transportation.car_finder_ui.util.StringUtilsKt;
import com.disney.wdpro.transportation.car_finder_ui.util.TransformationUtilsKt;
import com.disney.wdpro.transportation.car_finder_ui.util.ValidationUtilsKt;
import com.disney.wdpro.transportation.car_finder_ui.util.ViewAccessibilityExtensions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000Ì\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0002¥\u0001\u0018\u0000 \u0088\u00022\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\b\u0089\u0002\u008a\u0002\u0088\u0002\u008b\u0002B\u0011\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0016J#\u0010\u001d\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u0019H\u0002¢\u0006\u0004\b$\u0010%J\u001d\u0010(\u001a\u00020\t2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00190&H\u0002¢\u0006\u0004\b(\u0010)J\u001d\u0010*\u001a\u00020\t2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00190&H\u0002¢\u0006\u0004\b*\u0010)J'\u0010,\u001a\u00020\t2\u0016\u0010'\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00190+\"\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b.\u0010/J\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020\u00190&2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u00020\t2\b\u00101\u001a\u0004\u0018\u000100H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\tH\u0002¢\u0006\u0004\b6\u0010\u000bJ%\u0010;\u001a\u00020\t2\u0006\u00108\u001a\u0002072\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\t09H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\tH\u0002¢\u0006\u0004\b=\u0010\u000bJ\u000f\u0010>\u001a\u00020\tH\u0002¢\u0006\u0004\b>\u0010\u000bJ\u0017\u0010@\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020?H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010D\u001a\u00020\t2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bD\u0010EJ\u001f\u0010G\u001a\u00020\u00052\u0006\u0010C\u001a\u00020B2\u0006\u0010F\u001a\u00020\u0005H\u0002¢\u0006\u0004\bG\u0010HJ\u0017\u0010I\u001a\u00020\t2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bI\u0010EJ\u001f\u0010N\u001a\u00020\t2\u0006\u0010K\u001a\u00020J2\u0006\u0010M\u001a\u00020LH\u0002¢\u0006\u0004\bN\u0010OJ3\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00190&2\u0006\u0010Q\u001a\u00020P2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00190&2\u0006\u0010S\u001a\u00020\u0005H\u0002¢\u0006\u0004\bT\u0010UJ\u0017\u0010W\u001a\u00020\t2\u0006\u0010M\u001a\u00020VH\u0002¢\u0006\u0004\bW\u0010XJ/\u0010[\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b[\u0010\\J/\u0010^\u001a\u00020\t2\u0006\u0010]\u001a\u00020?2\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b^\u0010_J\u0017\u0010`\u001a\u00020\t2\u0006\u0010Q\u001a\u00020PH\u0002¢\u0006\u0004\b`\u0010aJ\u0017\u0010b\u001a\u00020\u00192\u0006\u0010Q\u001a\u00020PH\u0002¢\u0006\u0004\bb\u0010cJ5\u0010i\u001a\u00020\t2\u0006\u0010S\u001a\u00020\u00052\b\u0010e\u001a\u0004\u0018\u00010d2\b\u0010g\u001a\u0004\u0018\u00010f2\b\b\u0002\u0010h\u001a\u00020\u0005H\u0002¢\u0006\u0004\bi\u0010jJ\u001f\u0010k\u001a\u00020\t2\u0006\u0010Q\u001a\u00020P2\u0006\u0010S\u001a\u00020\u0005H\u0002¢\u0006\u0004\bk\u0010lJ7\u0010o\u001a\u00020\t2\u0006\u0010m\u001a\u00020B2\b\u0010n\u001a\u0004\u0018\u00010B2\u0006\u0010S\u001a\u00020\u00052\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\t09H\u0002¢\u0006\u0004\bo\u0010pJ/\u0010q\u001a\u00020\t2\u0006\u0010S\u001a\u00020\u00052\n\b\u0002\u0010e\u001a\u0004\u0018\u00010d2\n\b\u0002\u0010g\u001a\u0004\u0018\u00010fH\u0002¢\u0006\u0004\bq\u0010rJ\u0017\u0010t\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020sH\u0002¢\u0006\u0004\bt\u0010uJ\u0017\u0010w\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020vH\u0002¢\u0006\u0004\bw\u0010xJ\u0017\u0010z\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020yH\u0002¢\u0006\u0004\bz\u0010{J\u0017\u0010}\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020|H\u0002¢\u0006\u0004\b}\u0010~J\u000f\u0010\u007f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u007f\u0010\u000bJ\u001e\u0010\u0082\u0001\u001a\u00020\t2\n\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u0001H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001JD\u0010\u008a\u0001\u001a\u00020\t2\n\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u00012\b\u0010\u0085\u0001\u001a\u00030\u0084\u00012\f\b\u0002\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u00012\f\b\u0002\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0088\u0001H\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J5\u0010\u008d\u0001\u001a\u00020\u001f2\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u00012\n\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u00012\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010fH\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J4\u0010\u0090\u0001\u001a\u00020\t2\n\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u00012\b\u0010\u008f\u0001\u001a\u00030\u0088\u00012\n\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u0001H\u0002¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J*\u0010\u0092\u0001\u001a\u00020\t2\n\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u00012\n\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u0088\u0001H\u0002¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J+\u0010\u0095\u0001\u001a\u00030\u0094\u00012\n\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0088\u00012\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u0001H\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001Jb\u0010\u0099\u0001\u001a\u00020\t2\n\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u00012\f\b\u0002\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0088\u00012\f\b\u0002\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u00012\u000b\b\u0002\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u001f2\u000b\b\u0002\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u001f2\f\b\u0002\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u0001H\u0002¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u001c\u0010\u009b\u0001\u001a\u00020\t2\b\u0010e\u001a\u0004\u0018\u00010dH\u0002¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u001c\u0010\u009e\u0001\u001a\u00020\t2\t\b\u0002\u0010\u009d\u0001\u001a\u00020\u0005H\u0002¢\u0006\u0005\b\u009e\u0001\u0010\bJ8\u0010¡\u0001\u001a\u00020\t2\b\u0010e\u001a\u0004\u0018\u00010d2\u000f\u0010\u009f\u0001\u001a\n\u0012\u0004\u0012\u00020f\u0018\u00010+2\t\u0010 \u0001\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u001a\u0010£\u0001\u001a\u00020\t2\u0006\u0010M\u001a\u00020LH\u0002¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u001b\u0010¦\u0001\u001a\u00030¥\u00012\u0006\u0010M\u001a\u00020LH\u0002¢\u0006\u0006\b¦\u0001\u0010§\u0001J1\u0010©\u0001\u001a\u0004\u0018\u00010f2\u0006\u0010C\u001a\u00020B2\t\u0010¨\u0001\u001a\u0004\u0018\u00010f2\b\u0010e\u001a\u0004\u0018\u00010dH\u0002¢\u0006\u0006\b©\u0001\u0010ª\u0001J\u001b\u0010«\u0001\u001a\u00020\t2\b\u0010C\u001a\u0004\u0018\u00010BH\u0002¢\u0006\u0005\b«\u0001\u0010EJk\u0010°\u0001\u001a\u00030¯\u00012\b\u0010Q\u001a\u0004\u0018\u00010P2\t\b\u0002\u0010¬\u0001\u001a\u00020\u00052\f\b\u0002\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0088\u00012\f\b\u0002\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u00012\n\b\u0002\u0010®\u0001\u001a\u00030\u00ad\u00012\f\b\u0002\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u00012\u000b\b\u0002\u0010\u008c\u0001\u001a\u0004\u0018\u00010fH\u0002¢\u0006\u0006\b°\u0001\u0010±\u0001J+\u0010³\u0001\u001a\u00020\t2\u0006\u0010C\u001a\u00020B2\u000f\u0010²\u0001\u001a\n\u0012\u0004\u0012\u00020f\u0018\u00010+H\u0002¢\u0006\u0006\b³\u0001\u0010´\u0001J6\u0010·\u0001\u001a\u00020\t2\b\u0010Q\u001a\u0004\u0018\u00010P2\u000f\u0010µ\u0001\u001a\n\u0012\u0004\u0012\u00020f\u0018\u00010+2\u0007\u0010¶\u0001\u001a\u00020\u001fH\u0002¢\u0006\u0006\b·\u0001\u0010¸\u0001JD\u0010»\u0001\u001a\b\u0012\u0004\u0012\u00020f0+2\u0007\u0010¹\u0001\u001a\u00020\u001f2\n\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0088\u00012\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u00012\t\u0010º\u0001\u001a\u0004\u0018\u00010fH\u0002¢\u0006\u0006\b»\u0001\u0010¼\u0001J\u0011\u0010½\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\b½\u0001\u0010\u000bJ\u0011\u0010¾\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\b¾\u0001\u0010\u000bJU\u0010Æ\u0001\u001a\u00020\t2\u0007\u0010¿\u0001\u001a\u00020\u001f2\u0007\u0010À\u0001\u001a\u00020\u001f2\u0007\u0010Á\u0001\u001a\u00020\u001f2\u0010\u0010Ã\u0001\u001a\u000b\u0012\u0005\u0012\u00030Â\u0001\u0018\u00010&2\u0014\u0010Å\u0001\u001a\u000f\u0012\u0004\u0012\u00020f\u0012\u0004\u0012\u00020\t0Ä\u0001H\u0002¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001JZ\u0010Í\u0001\u001a\u00020\t2\t\u0010È\u0001\u001a\u0004\u0018\u00010f2\u000f\u0010É\u0001\u001a\n\u0012\u0004\u0012\u00020f\u0018\u00010+2\t\u0010 \u0001\u001a\u0004\u0018\u00010\u001f2\b\u0010Ê\u0001\u001a\u00030\u0094\u00012\b\u0010Ë\u0001\u001a\u00030¯\u00012\u000b\b\u0002\u0010Ì\u0001\u001a\u0004\u0018\u00010fH\u0002¢\u0006\u0006\bÍ\u0001\u0010Î\u0001JC\u0010Ï\u0001\u001a\u00020\t2\t\u0010È\u0001\u001a\u0004\u0018\u00010f2\u000f\u0010É\u0001\u001a\n\u0012\u0004\u0012\u00020f\u0018\u00010+2\t\u0010 \u0001\u001a\u0004\u0018\u00010\u001f2\b\u0010Ë\u0001\u001a\u00030¯\u0001H\u0002¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J\u0011\u0010Ñ\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\bÑ\u0001\u0010\u000bJ\u0011\u0010Ò\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\bÒ\u0001\u0010\u000bJ\u0011\u0010Ó\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\bÓ\u0001\u0010\u000bJ\u0011\u0010Ô\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\bÔ\u0001\u0010\u000bJ\u0011\u0010Õ\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\bÕ\u0001\u0010\u000bJ\u0011\u0010Ö\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\bÖ\u0001\u0010\u000bJ\u0011\u0010×\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\b×\u0001\u0010\u000bJ\u0011\u0010Ø\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\bØ\u0001\u0010\u000bJe\u0010ß\u0001\u001a\u00020\t2\t\u0010È\u0001\u001a\u0004\u0018\u00010f2\u0007\u0010Ù\u0001\u001a\u00020f2\t\u0010Ú\u0001\u001a\u0004\u0018\u00010f2\t\u0010Û\u0001\u001a\u0004\u0018\u00010f2\u0007\u0010Ü\u0001\u001a\u00020f2\t\u0010Ý\u0001\u001a\u0004\u0018\u00010f2\t\u0010Þ\u0001\u001a\u0004\u0018\u00010f2\b\u0010Ê\u0001\u001a\u00030\u0094\u0001H\u0002¢\u0006\u0006\bß\u0001\u0010à\u0001JO\u0010á\u0001\u001a\u00020\t2\t\u0010È\u0001\u001a\u0004\u0018\u00010f2\u0007\u0010Ù\u0001\u001a\u00020f2\t\u0010Ú\u0001\u001a\u0004\u0018\u00010f2\t\u0010Û\u0001\u001a\u0004\u0018\u00010f2\u0007\u0010Ü\u0001\u001a\u00020f2\b\u0010Ê\u0001\u001a\u00030\u0094\u0001H\u0002¢\u0006\u0006\bá\u0001\u0010â\u0001J\u0011\u0010ã\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\bã\u0001\u0010\u000bJ\u0011\u0010ä\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\bä\u0001\u0010\u000bJ\u0012\u0010å\u0001\u001a\u00020fH\u0016¢\u0006\u0006\bå\u0001\u0010æ\u0001J\u001c\u0010é\u0001\u001a\u00020\u00022\b\u0010è\u0001\u001a\u00030ç\u0001H\u0016¢\u0006\u0006\bé\u0001\u0010ê\u0001J\u0011\u0010ë\u0001\u001a\u00020\tH\u0016¢\u0006\u0005\bë\u0001\u0010\u000bJ\u001e\u0010î\u0001\u001a\u00020\t2\n\u0010í\u0001\u001a\u0005\u0018\u00010ì\u0001H\u0016¢\u0006\u0006\bî\u0001\u0010ï\u0001J5\u0010ó\u0001\u001a\u0004\u0018\u00010\u00192\b\u0010ñ\u0001\u001a\u00030ð\u00012\t\u0010ò\u0001\u001a\u0004\u0018\u0001002\n\u0010í\u0001\u001a\u0005\u0018\u00010ì\u0001H\u0016¢\u0006\u0006\bó\u0001\u0010ô\u0001J&\u0010õ\u0001\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00192\n\u0010í\u0001\u001a\u0005\u0018\u00010ì\u0001H\u0016¢\u0006\u0006\bõ\u0001\u0010ö\u0001R\u0017\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0006\u0010÷\u0001R\u001a\u0010ù\u0001\u001a\u00030ø\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bù\u0001\u0010ú\u0001R\u0019\u0010Q\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bQ\u0010û\u0001R\u001c\u0010ý\u0001\u001a\u0005\u0018\u00010ü\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bý\u0001\u0010þ\u0001R\u0019\u0010ÿ\u0001\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÿ\u0001\u0010÷\u0001R\u0019\u0010\u0080\u0002\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0002\u0010÷\u0001R\u001b\u0010\u0081\u0002\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0002\u0010\u0082\u0002R\u001b\u0010\u0083\u0002\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0002\u0010\u0084\u0002R\u0018\u0010\u0086\u0002\u001a\u00030\u0085\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0002\u0010\u0087\u0002¨\u0006\u008c\u0002"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/manual/ManualFragment;", "Lcom/disney/wdpro/commons/viewmodels/b;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel;", "Landroidx/lifecycle/d0;", "Lcom/disney/wdpro/transportation/car_finder_ui/util/ViewAccessibilityExtensions;", "", "farAwayMode", "<init>", "(Z)V", "", "loadObservers", "()V", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State;", "state", "handleState", "(Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State;)V", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events;", "event", "handleEvents", "(Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events;)V", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$ManualLoadedState;", "handleLoadedState", "(Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$ManualLoadedState;)V", "initManual", "initTooFarAway", "Landroid/view/View;", "view", "", "delayMs", "requestAccessibilityFocus", "(Landroid/view/View;J)V", "", "ensureViewId", "(Landroid/view/View;)I", "before", "after", "linkFocusOrder", "(Landroid/view/View;Landroid/view/View;)V", "", "views", "wireLinearFocusOrder", "(Ljava/util/List;)V", "wireFocusOrderChain", "", "clearFocusOrder", "([Landroid/view/View;)V", "isFocusOrderTarget", "(Landroid/view/View;)Z", "Landroid/view/ViewGroup;", "parent", "collectFocusableChildrenInOrder", "(Landroid/view/ViewGroup;)Ljava/util/List;", "clearContainerFocusOrder", "(Landroid/view/ViewGroup;)V", "clearAllStepFocusOrder", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lkotlin/Function0;", "action", "runWhenRecyclerViewHasChildren", "(Landroidx/recyclerview/widget/RecyclerView;Lkotlin/jvm/functions/Function0;)V", "applyGridStepFocusOrder", "wireGridStepTraversal", "Landroid/widget/TextView;", "preparePickerLabelForFocusOrder", "(Landroid/widget/TextView;)V", "Landroid/widget/NumberPicker;", "picker", "prepareNumberPickerForFocusOrder", "(Landroid/widget/NumberPicker;)V", "forward", "scrollNumberPicker", "(Landroid/widget/NumberPicker;Z)Z", "suppressNumberPickerChildAccessibility", "Ly4/j;", "info", "Lcom/disney/wdpro/transportation/car_finder_ui/manual/ManualFragment$PickerAccessibilityContext;", "context", "populatePickerAccessibilityNodeInfo", "(Ly4/j;Lcom/disney/wdpro/transportation/car_finder_ui/manual/ManualFragment$PickerAccessibilityContext;)V", "Lcom/disney/wdpro/transportation/car_finder_ui/databinding/FragmentManualBinding;", "binding", "selectedFocusables", "includeSecondary", "buildPickerStepFocusChain", "(Lcom/disney/wdpro/transportation/car_finder_ui/databinding/FragmentManualBinding;Ljava/util/List;Z)Ljava/util/List;", "Lcom/disney/wdpro/transportation/car_finder_ui/manual/ManualFragment$PickerStepFocusChainContext;", "wirePickerStepFocusChain", "(Lcom/disney/wdpro/transportation/car_finder_ui/manual/ManualFragment$PickerStepFocusChainContext;)V", "traversalBefore", "traversalAfter", "applyTraversalDelegate", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;)V", "label", "applyLabelTraversalDelegate", "(Landroid/widget/TextView;Landroid/view/View;Landroid/view/View;)V", "preparePickerStepForFocusOrder", "(Lcom/disney/wdpro/transportation/car_finder_ui/databinding/FragmentManualBinding;)V", "resolvePickerSectionEntry", "(Lcom/disney/wdpro/transportation/car_finder_ui/databinding/FragmentManualBinding;)Landroid/view/View;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkListCopiesModel;", "parkListCopiesModel", "", "primaryTitleLabel", "requestFocus", "applyPickerStepFocusOrder", "(ZLcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkListCopiesModel;Ljava/lang/String;Z)V", "linkPickerStepCriticalFocusOrder", "(Lcom/disney/wdpro/transportation/car_finder_ui/databinding/FragmentManualBinding;Z)V", "primaryPicker", "secondaryPicker", "runWhenPickersHaveChildren", "(Landroid/widget/NumberPicker;Landroid/widget/NumberPicker;ZLkotlin/jvm/functions/Function0;)V", "wirePickerStepTraversal", "(ZLcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkListCopiesModel;Ljava/lang/String;)V", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events$OnChangeParkClicked;", "handleOnChangeParkClicked", "(Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events$OnChangeParkClicked;)V", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events$OnChangeGarageClicked;", "handleOnChangeGarageClicked", "(Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events$OnChangeGarageClicked;)V", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events$OnGarageSelected;", "handleOnGarageSelected", "(Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events$OnGarageSelected;)V", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events$OnLevelChangeClicked;", "handleOnLevelChangeClicked", "(Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events$OnLevelChangeClicked;)V", "handleOnRowConfirmed", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "carFinderModel", "showParksList", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;)V", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel;", "garageModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/SectionModel;", "sectionModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;", "parkModel", "showRowsOrLevels", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/SectionModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;)V", "pleaseSelectText", "getSectionInitValue", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/SectionModel;Ljava/lang/String;)I", "park", "showGaragesOrRows", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/SectionModel;)V", "showGarages", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;)V", "Landroid/view/View$OnClickListener;", "createDualPickerConfirmListener", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel;)Landroid/view/View$OnClickListener;", "primaryFirstSectionValue", "secondaryFirstSectionValue", "showLevelsOrAisles", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/SectionModel;)V", "showDoublePickerSubtitle", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkListCopiesModel;)V", "isDoublePicker", "setPickerTitlesStyle", "rows", "firstSectionValue", "showRows", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkListCopiesModel;[Ljava/lang/String;Ljava/lang/Integer;)V", "applyNumberPickerAccessibilityDelegate", "(Lcom/disney/wdpro/transportation/car_finder_ui/manual/ManualFragment$PickerAccessibilityContext;)V", "com/disney/wdpro/transportation/car_finder_ui/manual/ManualFragment$createNumberPickerAccessibilityDelegate$1", "createNumberPickerAccessibilityDelegate", "(Lcom/disney/wdpro/transportation/car_finder_ui/manual/ManualFragment$PickerAccessibilityContext;)Lcom/disney/wdpro/transportation/car_finder_ui/manual/ManualFragment$createNumberPickerAccessibilityDelegate$1;", "titleLabel", "buildPickerContentDescription", "(Landroid/widget/NumberPicker;Ljava/lang/String;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkListCopiesModel;)Ljava/lang/String;", "refreshNumberPickerAccessibility", "isLevel", "Lcom/disney/wdpro/transportation/car_finder_ui/manual/ManualFragment$TypeOfPicker;", "pickerType", "Landroid/widget/NumberPicker$OnValueChangeListener;", "setValueChangeListener", "(Lcom/disney/wdpro/transportation/car_finder_ui/databinding/FragmentManualBinding;ZLcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel;Lcom/disney/wdpro/transportation/car_finder_ui/manual/ManualFragment$TypeOfPicker;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/SectionModel;Ljava/lang/String;)Landroid/widget/NumberPicker$OnValueChangeListener;", "values", "applySecondaryPickerAvailability", "(Landroid/widget/NumberPicker;[Ljava/lang/String;)V", "array", "initValue", "updateSecondaryNumberPicker", "(Lcom/disney/wdpro/transportation/car_finder_ui/databinding/FragmentManualBinding;[Ljava/lang/String;I)V", "newVal", "displayedValue", "getSecondaryNumberPickerValues", "(ILcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel;Ljava/lang/String;)[Ljava/lang/String;", "clean", "hideRecyclerGrid", "paddingHorizontal", "paddingVertical", "columns", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GridModel;", "data", "Lkotlin/Function1;", "listener", "showRecyclerGrid", "(IIILjava/util/List;Lkotlin/jvm/functions/Function1;)V", "title", "pickerValues", "buttonListener", "numberPickerListener", "subtitle", "showPickerSection", "(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/Integer;Landroid/view/View$OnClickListener;Landroid/widget/NumberPicker$OnValueChangeListener;Ljava/lang/String;)V", "showSecondaryPickerSection", "(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/Integer;Landroid/widget/NumberPicker$OnValueChangeListener;)V", "hideRows", "showTooFarAwayButtons", "hideTooFarAwayButtons", "showLocateEventButtons", "hideLocateEventButtons", "removeLastSelectedView", "removeAllLastSelectedView", "resetNumberPicker", "locationTitle", "locationImage", "levelText", "buttonText", "trackId", "trackTier", "addAndTrackItemLocationSelected", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)V", "addItemLocationSelected", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)V", "hideSecondaryPicker", "showBothPicker", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroidx/lifecycle/u1$c;", "factory", "getOrCreateViewModel", "(Landroidx/lifecycle/u1$c;)Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel;", "injectThis", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Z", "Lcom/disney/wdpro/transportation/car_finder_ui/di/CarFinderComponent;", "carFinderComponent", "Lcom/disney/wdpro/transportation/car_finder_ui/di/CarFinderComponent;", "Lcom/disney/wdpro/transportation/car_finder_ui/databinding/FragmentManualBinding;", "Lcom/disney/wdpro/transportation/car_finder_ui/manual/CarLocatorBottomSheetDialogFragment;", "bottomSheetDialogFragment", "Lcom/disney/wdpro/transportation/car_finder_ui/manual/CarLocatorBottomSheetDialogFragment;", "isManual", "pickerStepIncludeSecondary", "pickerStepCopiesModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkListCopiesModel;", "pickerStepPrimaryTitleLabel", "Ljava/lang/String;", "Landroid/view/View$OnLayoutChangeListener;", "pickerChildSuppressLayoutListener", "Landroid/view/View$OnLayoutChangeListener;", "Companion", "PickerAccessibilityContext", "PickerStepFocusChainContext", "TypeOfPicker", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
@SourceDebugExtension({"SMAP\nManualFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ManualFragment.kt\ncom/disney/wdpro/transportation/car_finder_ui/manual/ManualFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,1450:1\n774#2:1451\n865#2,2:1452\n1869#2,2:1456\n1878#2,3:1459\n230#2,2:1462\n230#2,2:1468\n13805#3,2:1454\n1#4:1458\n37#5,2:1464\n37#5,2:1466\n*S KotlinDebug\n*F\n+ 1 ManualFragment.kt\ncom/disney/wdpro/transportation/car_finder_ui/manual/ManualFragment\n*L\n250#1:1451\n250#1:1452,2\n283#1:1456,2\n450#1:1459,3\n815#1:1462,2\n1103#1:1468,2\n258#1:1454,2\n1156#1:1464,2\n1159#1:1466,2\n*E\n"})
public final class ManualFragment extends com.disney.wdpro.commons.viewmodels.b<CarFinderViewModel> implements d0, ViewAccessibilityExtensions {
    public static final long ACCESSIBILITY_FOCUS_TIME = 500;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String[] DEFAULT_PICKER_VALUES = {" Please Select"};
    public static final float DISABLED_PICKER_ALPHA = 0.4f;
    public static final int GARAGES_LOT_COLUMNS = 3;
    public static final int GARAGES_LOT_PADDING_HORIZONTAL = 10;
    public static final int GARAGES_LOT_PADDING_VERTICAL = 8;
    public static final int PARKS_COLUMNS = 2;
    public static final int PARKS_PADDING = 12;

    @NotNull
    public static final String PLEASE_SELECT = "Please Select";

    @Nullable
    private FragmentManualBinding binding;

    @Nullable
    private CarLocatorBottomSheetDialogFragment bottomSheetDialogFragment;
    private CarFinderComponent carFinderComponent;
    private boolean farAwayMode;
    private boolean isManual;

    @NotNull
    private final View.OnLayoutChangeListener pickerChildSuppressLayoutListener;

    @Nullable
    private ParkListCopiesModel pickerStepCopiesModel;
    private boolean pickerStepIncludeSecondary;

    @Nullable
    private String pickerStepPrimaryTitleLabel;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u0019\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/manual/ManualFragment$Companion;", "", "<init>", "()V", "PARKS_PADDING", "", "PARKS_COLUMNS", "GARAGES_LOT_PADDING_HORIZONTAL", "GARAGES_LOT_PADDING_VERTICAL", "GARAGES_LOT_COLUMNS", "ACCESSIBILITY_FOCUS_TIME", "", "DISABLED_PICKER_ALPHA", "", "PLEASE_SELECT", "", "DEFAULT_PICKER_VALUES", "", "getDEFAULT_PICKER_VALUES", "()[Ljava/lang/String;", "[Ljava/lang/String;", "newInstance", "Lcom/disney/wdpro/transportation/car_finder_ui/manual/ManualFragment;", "farAwayMode", "", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ ManualFragment newInstance$default(Companion companion, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return companion.newInstance(z);
        }

        @NotNull
        public final String[] getDEFAULT_PICKER_VALUES() {
            return ManualFragment.DEFAULT_PICKER_VALUES;
        }

        @NotNull
        public final ManualFragment newInstance(boolean farAwayMode) {
            return new ManualFragment(farAwayMode);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/manual/ManualFragment$PickerStepFocusChainContext;", "", "binding", "Lcom/disney/wdpro/transportation/car_finder_ui/databinding/FragmentManualBinding;", "orderedViews", "", "Landroid/view/View;", "primaryTitleLabel", "", "parkListCopiesModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkListCopiesModel;", "<init>", "(Lcom/disney/wdpro/transportation/car_finder_ui/databinding/FragmentManualBinding;Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkListCopiesModel;)V", "getBinding", "()Lcom/disney/wdpro/transportation/car_finder_ui/databinding/FragmentManualBinding;", "getOrderedViews", "()Ljava/util/List;", "getPrimaryTitleLabel", "()Ljava/lang/String;", "getParkListCopiesModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkListCopiesModel;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    private static final /* data */ class PickerStepFocusChainContext {

        @NotNull
        private final FragmentManualBinding binding;

        @NotNull
        private final List<View> orderedViews;

        @Nullable
        private final ParkListCopiesModel parkListCopiesModel;

        @Nullable
        private final String primaryTitleLabel;

        /* JADX WARN: Multi-variable type inference failed */
        public PickerStepFocusChainContext(@NotNull FragmentManualBinding fragmentManualBinding, @NotNull List<? extends View> list, @Nullable String str, @Nullable ParkListCopiesModel parkListCopiesModel) {
            Intrinsics.checkNotNullParameter(fragmentManualBinding, "binding");
            Intrinsics.checkNotNullParameter(list, "orderedViews");
            this.binding = fragmentManualBinding;
            this.orderedViews = list;
            this.primaryTitleLabel = str;
            this.parkListCopiesModel = parkListCopiesModel;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PickerStepFocusChainContext copy$default(PickerStepFocusChainContext pickerStepFocusChainContext, FragmentManualBinding fragmentManualBinding, List list, String str, ParkListCopiesModel parkListCopiesModel, int i, Object obj) {
            if ((i & 1) != 0) {
                fragmentManualBinding = pickerStepFocusChainContext.binding;
            }
            if ((i & 2) != 0) {
                list = pickerStepFocusChainContext.orderedViews;
            }
            if ((i & 4) != 0) {
                str = pickerStepFocusChainContext.primaryTitleLabel;
            }
            if ((i & 8) != 0) {
                parkListCopiesModel = pickerStepFocusChainContext.parkListCopiesModel;
            }
            return pickerStepFocusChainContext.copy(fragmentManualBinding, list, str, parkListCopiesModel);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FragmentManualBinding getBinding() {
            return this.binding;
        }

        @NotNull
        public final List<View> component2() {
            return this.orderedViews;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPrimaryTitleLabel() {
            return this.primaryTitleLabel;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final ParkListCopiesModel getParkListCopiesModel() {
            return this.parkListCopiesModel;
        }

        @NotNull
        public final PickerStepFocusChainContext copy(@NotNull FragmentManualBinding binding, @NotNull List<? extends View> orderedViews, @Nullable String primaryTitleLabel, @Nullable ParkListCopiesModel parkListCopiesModel) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(orderedViews, "orderedViews");
            return new PickerStepFocusChainContext(binding, orderedViews, primaryTitleLabel, parkListCopiesModel);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PickerStepFocusChainContext)) {
                return false;
            }
            PickerStepFocusChainContext pickerStepFocusChainContext = (PickerStepFocusChainContext) other;
            return Intrinsics.areEqual(this.binding, pickerStepFocusChainContext.binding) && Intrinsics.areEqual(this.orderedViews, pickerStepFocusChainContext.orderedViews) && Intrinsics.areEqual(this.primaryTitleLabel, pickerStepFocusChainContext.primaryTitleLabel) && Intrinsics.areEqual(this.parkListCopiesModel, pickerStepFocusChainContext.parkListCopiesModel);
        }

        @NotNull
        public final FragmentManualBinding getBinding() {
            return this.binding;
        }

        @NotNull
        public final List<View> getOrderedViews() {
            return this.orderedViews;
        }

        @Nullable
        public final ParkListCopiesModel getParkListCopiesModel() {
            return this.parkListCopiesModel;
        }

        @Nullable
        public final String getPrimaryTitleLabel() {
            return this.primaryTitleLabel;
        }

        public int hashCode() {
            int iHashCode = ((this.binding.hashCode() * 31) + this.orderedViews.hashCode()) * 31;
            String str = this.primaryTitleLabel;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            ParkListCopiesModel parkListCopiesModel = this.parkListCopiesModel;
            return iHashCode2 + (parkListCopiesModel != null ? parkListCopiesModel.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PickerStepFocusChainContext(binding=" + this.binding + ", orderedViews=" + this.orderedViews + ", primaryTitleLabel=" + this.primaryTitleLabel + ", parkListCopiesModel=" + this.parkListCopiesModel + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/manual/ManualFragment$TypeOfPicker;", "", "<init>", "(Ljava/lang/String;I)V", "DEFAULT", "PRIMARY_DUAL_PICKER", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    public enum TypeOfPicker {
        DEFAULT,
        PRIMARY_DUAL_PICKER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<TypeOfPicker> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ParkModel.Type.values().length];
            try {
                iArr[ParkModel.Type.THREE_TIER_PARK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ParkModel.Type.TWO_TIER_PARK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ManualFragment() {
        this(false, 1, null);
    }

    private final void addAndTrackItemLocationSelected(String title, String locationTitle, String locationImage, String levelText, String buttonText, String trackId, String trackTier, View.OnClickListener buttonListener) {
        ((CarFinderViewModel) getViewModel()).trackPropertySelectionOptionsState(trackId, trackTier);
        addItemLocationSelected(title, locationTitle, locationImage, levelText, buttonText, buttonListener);
    }

    private final void addItemLocationSelected(String title, String locationTitle, String locationImage, String levelText, String buttonText, View.OnClickListener buttonListener) {
        FragmentManualBinding fragmentManualBinding = this.binding;
        if (fragmentManualBinding != null) {
            ItemLocationSelectedBinding itemLocationSelectedBindingInflate = ItemLocationSelectedBinding.inflate(getLayoutInflater(), fragmentManualBinding.selectedLayout, false);
            Intrinsics.checkNotNullExpressionValue(itemLocationSelectedBindingInflate, "inflate(...)");
            itemLocationSelectedBindingInflate.locationText.setText(ValidationUtilsKt.isNullOrEmpty(locationImage) ? levelText : TransformationUtilsKt.removeLineBreak(locationTitle));
            TextView textView = itemLocationSelectedBindingInflate.locationText;
            textView.setFocusable(false);
            textView.setFocusableInTouchMode(false);
            textView.setImportantForAccessibility(2);
            textView.setContentDescription(null);
            r0.o0(itemLocationSelectedBindingInflate.locationText, false);
            if (locationImage != null) {
                itemLocationSelectedBindingInflate.locationImageView.setVisibility(0);
                ImageView imageView = itemLocationSelectedBindingInflate.locationImageView;
                Intrinsics.checkNotNullExpressionValue(imageView, "locationImageView");
                c.e(imageView, locationImage);
                itemLocationSelectedBindingInflate.imageContainer.setContentDescription(null);
                itemLocationSelectedBindingInflate.imageContainer.setImportantForAccessibility(2);
                itemLocationSelectedBindingInflate.imageContainer.setFocusable(false);
                itemLocationSelectedBindingInflate.locationImageView.setContentDescription(null);
                itemLocationSelectedBindingInflate.locationImageView.setImportantForAccessibility(2);
            }
            if (levelText != null) {
                itemLocationSelectedBindingInflate.levelNumberText.setVisibility(0);
                itemLocationSelectedBindingInflate.levelNumberText.setText(locationTitle);
                itemLocationSelectedBindingInflate.imageContainer.setImportantForAccessibility(2);
                itemLocationSelectedBindingInflate.imageContainer.setFocusable(false);
                itemLocationSelectedBindingInflate.levelNumberText.setImportantForAccessibility(2);
                itemLocationSelectedBindingInflate.imageContainer.setFocusable(false);
            }
            if (title != null) {
                itemLocationSelectedBindingInflate.selectedTitle.setVisibility(0);
                itemLocationSelectedBindingInflate.selectedTitle.setText(title);
            }
            itemLocationSelectedBindingInflate.selectedButton.setText(buttonText);
            itemLocationSelectedBindingInflate.selectedButton.setId(r0.k());
            itemLocationSelectedBindingInflate.selectedButton.setFocusable(true);
            itemLocationSelectedBindingInflate.selectedButton.setContentDescription((title == null || StringsKt.isBlank(title)) ? requireContext().getString(R.string.accessibility_car_locator_button, buttonText) : requireContext().getString(R.string.accessibility_car_locator_change_button, buttonText, title));
            itemLocationSelectedBindingInflate.selectedButton.setOnClickListener(buttonListener);
            fragmentManualBinding.selectedLayout.addView(itemLocationSelectedBindingInflate.getRoot());
            fragmentManualBinding.selectedLayout.setVisibility(0);
        }
    }

    private final void applyGridStepFocusOrder() {
        View headerTitle;
        View closeButton;
        FragmentManualBinding fragmentManualBinding = this.binding;
        if (fragmentManualBinding != null) {
            RecyclerView recyclerView = fragmentManualBinding.recyclerViewGrid;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerViewGrid");
            List<View> listCollectFocusableChildrenInOrder = collectFocusableChildrenInOrder(recyclerView);
            if (listCollectFocusableChildrenInOrder.isEmpty()) {
                return;
            }
            TextView textView = fragmentManualBinding.manualTitle;
            textView.setContentDescription(textView.getText());
            fragmentManualBinding.manualTitle.setVisibility(0);
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            CarLocatorBottomSheetDialogFragment carLocatorBottomSheetDialogFragment = this.bottomSheetDialogFragment;
            if (carLocatorBottomSheetDialogFragment != null && (closeButton = carLocatorBottomSheetDialogFragment.getCloseButton()) != null) {
                listCreateListBuilder.add(closeButton);
            }
            CarLocatorBottomSheetDialogFragment carLocatorBottomSheetDialogFragment2 = this.bottomSheetDialogFragment;
            if (carLocatorBottomSheetDialogFragment2 != null && (headerTitle = carLocatorBottomSheetDialogFragment2.getHeaderTitle()) != null) {
                listCreateListBuilder.add(headerTitle);
            }
            LinearLayout linearLayout = fragmentManualBinding.selectedLayout;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "selectedLayout");
            listCreateListBuilder.addAll(collectFocusableChildrenInOrder(linearLayout));
            TextView textView2 = fragmentManualBinding.manualTitle;
            Intrinsics.checkNotNullExpressionValue(textView2, "manualTitle");
            listCreateListBuilder.add(textView2);
            listCreateListBuilder.addAll(listCollectFocusableChildrenInOrder);
            wireFocusOrderChain(CollectionsKt.build(listCreateListBuilder));
            requestAccessibilityFocus(fragmentManualBinding.manualTitle, 0L);
        }
    }

    private final void applyLabelTraversalDelegate(final TextView label, final View traversalBefore, final View traversalAfter) {
        preparePickerLabelForFocusOrder(label);
        r0.n0(label, new androidx.core.view.a() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.ManualFragment.applyLabelTraversalDelegate.1
            public void onInitializeAccessibilityNodeInfo(View host, y4.j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.E0(false);
                info.u0(label.getText());
                View view = traversalBefore;
                if (view != null) {
                    info.e1(view);
                }
                View view2 = traversalAfter;
                if (view2 != null) {
                    info.c1(view2);
                }
            }
        });
    }

    static /* synthetic */ void applyLabelTraversalDelegate$default(ManualFragment manualFragment, TextView textView, View view, View view2, int i, Object obj) {
        if ((i & 2) != 0) {
            view = null;
        }
        if ((i & 4) != 0) {
            view2 = null;
        }
        manualFragment.applyLabelTraversalDelegate(textView, view, view2);
    }

    private final void applyNumberPickerAccessibilityDelegate(PickerAccessibilityContext context) {
        r0.n0(context.getPicker(), createNumberPickerAccessibilityDelegate(context));
    }

    private final void applyPickerStepFocusOrder(final boolean includeSecondary, final ParkListCopiesModel parkListCopiesModel, final String primaryTitleLabel, boolean requestFocus) {
        final FragmentManualBinding fragmentManualBinding = this.binding;
        if (fragmentManualBinding == null) {
            return;
        }
        preparePickerStepForFocusOrder(fragmentManualBinding);
        TextView textView = fragmentManualBinding.primaryTitle;
        Intrinsics.checkNotNullExpressionValue(textView, "primaryTitle");
        preparePickerLabelForFocusOrder(textView);
        if (fragmentManualBinding.primarySubtitle.getVisibility() == 0) {
            TextView textView2 = fragmentManualBinding.primarySubtitle;
            Intrinsics.checkNotNullExpressionValue(textView2, "primarySubtitle");
            preparePickerLabelForFocusOrder(textView2);
        }
        if (fragmentManualBinding.sectionPickerSubtitle.getVisibility() == 0) {
            TextView textView3 = fragmentManualBinding.sectionPickerSubtitle;
            Intrinsics.checkNotNullExpressionValue(textView3, "sectionPickerSubtitle");
            preparePickerLabelForFocusOrder(textView3);
        }
        if (includeSecondary && fragmentManualBinding.secondaryPickerLayout.getVisibility() == 0) {
            TextView textView4 = fragmentManualBinding.secondaryTitle;
            Intrinsics.checkNotNullExpressionValue(textView4, "secondaryTitle");
            preparePickerLabelForFocusOrder(textView4);
        }
        LinearLayout linearLayout = fragmentManualBinding.selectedLayout;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "selectedLayout");
        final List<View> listBuildPickerStepFocusChain = buildPickerStepFocusChain(fragmentManualBinding, collectFocusableChildrenInOrder(linearLayout), includeSecondary);
        wirePickerStepFocusChain(new PickerStepFocusChainContext(fragmentManualBinding, listBuildPickerStepFocusChain, primaryTitleLabel, parkListCopiesModel));
        linkPickerStepCriticalFocusOrder(fragmentManualBinding, includeSecondary);
        Function0<Unit> function0 = new Function0() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.f
            public final Object invoke() {
                return ManualFragment.applyPickerStepFocusOrder$lambda$0(this.a, fragmentManualBinding, listBuildPickerStepFocusChain, primaryTitleLabel, parkListCopiesModel, includeSecondary);
            }
        };
        NumberPicker numberPicker = fragmentManualBinding.primaryNumberPicker;
        Intrinsics.checkNotNullExpressionValue(numberPicker, "primaryNumberPicker");
        runWhenPickersHaveChildren(numberPicker, fragmentManualBinding.secondaryNumberPicker, includeSecondary, function0);
        View viewResolvePickerSectionEntry = resolvePickerSectionEntry(fragmentManualBinding);
        if (requestFocus) {
            requestAccessibilityFocus(viewResolvePickerSectionEntry, 0L);
        }
    }

    static /* synthetic */ void applyPickerStepFocusOrder$default(ManualFragment manualFragment, boolean z, ParkListCopiesModel parkListCopiesModel, String str, boolean z2, int i, Object obj) {
        if ((i & 8) != 0) {
            z2 = true;
        }
        manualFragment.applyPickerStepFocusOrder(z, parkListCopiesModel, str, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit applyPickerStepFocusOrder$lambda$0(ManualFragment manualFragment, FragmentManualBinding fragmentManualBinding, List list, String str, ParkListCopiesModel parkListCopiesModel, boolean z) {
        NumberPicker numberPicker = fragmentManualBinding.primaryNumberPicker;
        Intrinsics.checkNotNullExpressionValue(numberPicker, "primaryNumberPicker");
        manualFragment.suppressNumberPickerChildAccessibility(numberPicker);
        NumberPicker numberPicker2 = fragmentManualBinding.secondaryNumberPicker;
        Intrinsics.checkNotNullExpressionValue(numberPicker2, "secondaryNumberPicker");
        manualFragment.suppressNumberPickerChildAccessibility(numberPicker2);
        manualFragment.wirePickerStepFocusChain(new PickerStepFocusChainContext(fragmentManualBinding, list, str, parkListCopiesModel));
        manualFragment.linkPickerStepCriticalFocusOrder(fragmentManualBinding, z);
        return Unit.INSTANCE;
    }

    private final void applySecondaryPickerAvailability(NumberPicker picker, String[] values) {
        picker.setEnabled(true);
        picker.setAlpha((values == null || values.length != 1) ? 1.0f : 0.4f);
    }

    private final void applyTraversalDelegate(View view, final View traversalBefore, final View traversalAfter) {
        r0.n0(view, new androidx.core.view.a() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.ManualFragment.applyTraversalDelegate.1
            public void onInitializeAccessibilityNodeInfo(View host, y4.j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                View view2 = traversalBefore;
                if (view2 != null) {
                    info.e1(view2);
                }
                View view3 = traversalAfter;
                if (view3 != null) {
                    info.c1(view3);
                }
            }
        });
    }

    static /* synthetic */ void applyTraversalDelegate$default(ManualFragment manualFragment, View view, View view2, View view3, int i, Object obj) {
        if ((i & 2) != 0) {
            view2 = null;
        }
        if ((i & 4) != 0) {
            view3 = null;
        }
        manualFragment.applyTraversalDelegate(view, view2, view3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String buildPickerContentDescription(NumberPicker picker, String titleLabel, ParkListCopiesModel parkListCopiesModel) {
        String rowListAccessibility;
        if (parkListCopiesModel == null || (rowListAccessibility = parkListCopiesModel.getRowListAccessibility()) == null) {
            return null;
        }
        String[] displayedValues = picker.getDisplayedValues();
        String str = displayedValues != null ? displayedValues[picker.getValue()] : null;
        Integer numValueOf = Integer.valueOf(picker.getValue() + 1);
        String[] displayedValues2 = picker.getDisplayedValues();
        String str2 = String.format(rowListAccessibility, Arrays.copyOf(new Object[]{titleLabel, str, numValueOf, Integer.valueOf(displayedValues2 != null ? displayedValues2.length : 0), titleLabel}, 5));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    private final List<View> buildPickerStepFocusChain(FragmentManualBinding binding, List<? extends View> selectedFocusables, boolean includeSecondary) {
        View headerTitle;
        View closeButton;
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        CarLocatorBottomSheetDialogFragment carLocatorBottomSheetDialogFragment = this.bottomSheetDialogFragment;
        if (carLocatorBottomSheetDialogFragment != null && (closeButton = carLocatorBottomSheetDialogFragment.getCloseButton()) != null) {
            listCreateListBuilder.add(closeButton);
        }
        CarLocatorBottomSheetDialogFragment carLocatorBottomSheetDialogFragment2 = this.bottomSheetDialogFragment;
        if (carLocatorBottomSheetDialogFragment2 != null && (headerTitle = carLocatorBottomSheetDialogFragment2.getHeaderTitle()) != null) {
            listCreateListBuilder.add(headerTitle);
        }
        listCreateListBuilder.addAll(selectedFocusables);
        if (binding.sectionPickerSubtitle.getVisibility() == 0) {
            TextView textView = binding.sectionPickerSubtitle;
            Intrinsics.checkNotNullExpressionValue(textView, "sectionPickerSubtitle");
            listCreateListBuilder.add(textView);
        }
        TextView textView2 = binding.primaryTitle;
        Intrinsics.checkNotNullExpressionValue(textView2, "primaryTitle");
        listCreateListBuilder.add(textView2);
        if (binding.primarySubtitle.getVisibility() == 0) {
            TextView textView3 = binding.primarySubtitle;
            Intrinsics.checkNotNullExpressionValue(textView3, "primarySubtitle");
            listCreateListBuilder.add(textView3);
        }
        NumberPicker numberPicker = binding.primaryNumberPicker;
        Intrinsics.checkNotNullExpressionValue(numberPicker, "primaryNumberPicker");
        listCreateListBuilder.add(numberPicker);
        if (includeSecondary && binding.secondaryPickerLayout.getVisibility() == 0) {
            TextView textView4 = binding.secondaryTitle;
            Intrinsics.checkNotNullExpressionValue(textView4, "secondaryTitle");
            listCreateListBuilder.add(textView4);
            NumberPicker numberPicker2 = binding.secondaryNumberPicker;
            Intrinsics.checkNotNullExpressionValue(numberPicker2, "secondaryNumberPicker");
            listCreateListBuilder.add(numberPicker2);
        }
        Button button = binding.confirmButton;
        Intrinsics.checkNotNullExpressionValue(button, "confirmButton");
        listCreateListBuilder.add(button);
        return CollectionsKt.build(listCreateListBuilder);
    }

    private final void clean() {
        hideRecyclerGrid();
        hideRows();
        removeAllLastSelectedView();
        hideTooFarAwayButtons();
        hideSecondaryPicker();
        clearAllStepFocusOrder();
    }

    private final void clearAllStepFocusOrder() {
        FragmentManualBinding fragmentManualBinding = this.binding;
        if (fragmentManualBinding != null) {
            CarLocatorBottomSheetDialogFragment carLocatorBottomSheetDialogFragment = this.bottomSheetDialogFragment;
            View closeButton = carLocatorBottomSheetDialogFragment != null ? carLocatorBottomSheetDialogFragment.getCloseButton() : null;
            CarLocatorBottomSheetDialogFragment carLocatorBottomSheetDialogFragment2 = this.bottomSheetDialogFragment;
            clearFocusOrder(closeButton, carLocatorBottomSheetDialogFragment2 != null ? carLocatorBottomSheetDialogFragment2.getHeaderTitle() : null, fragmentManualBinding.manualTitle, fragmentManualBinding.sectionPickerSubtitle, fragmentManualBinding.primaryTitle, fragmentManualBinding.primarySubtitle, fragmentManualBinding.primaryNumberPicker, fragmentManualBinding.secondaryTitle, fragmentManualBinding.secondaryNumberPicker, fragmentManualBinding.confirmButton, fragmentManualBinding.cancelButton, fragmentManualBinding.tooFarDesc);
            clearContainerFocusOrder(fragmentManualBinding.selectedLayout);
            clearContainerFocusOrder(fragmentManualBinding.recyclerViewGrid);
        }
    }

    private final void clearContainerFocusOrder(ViewGroup parent) {
        if (parent == null) {
            return;
        }
        Iterator<T> it = collectFocusableChildrenInOrder(parent).iterator();
        while (it.hasNext()) {
            clearFocusOrder((View) it.next());
        }
    }

    private final void clearFocusOrder(View... views) {
        for (View view : views) {
            if (view != null) {
                view.setAccessibilityTraversalAfter(-1);
            }
            if (view != null) {
                view.setAccessibilityTraversalBefore(-1);
            }
            if (view != null) {
                view.setNextFocusForwardId(-1);
            }
        }
    }

    private final List<View> collectFocusableChildrenInOrder(ViewGroup parent) {
        ArrayList arrayList = new ArrayList();
        int childCount = parent.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = parent.getChildAt(i);
            Intrinsics.checkNotNull(childAt);
            if (isFocusOrderTarget(childAt)) {
                arrayList.add(childAt);
            } else if (childAt instanceof ViewGroup) {
                arrayList.addAll(collectFocusableChildrenInOrder((ViewGroup) childAt));
            }
        }
        return arrayList;
    }

    private final View.OnClickListener createDualPickerConfirmListener(final ParkModel parkModel, final GarageModel garageModel) {
        return new View.OnClickListener() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManualFragment.createDualPickerConfirmListener$lambda$0(this.a, parkModel, garageModel, view);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    public static final void createDualPickerConfirmListener$lambda$0(ManualFragment manualFragment, ParkModel parkModel, GarageModel garageModel, View view) {
        String id;
        List<LevelModel> levels;
        String[] displayedValues;
        String[] displayedValues2;
        CarFinderViewModel carFinderViewModel = (CarFinderViewModel) manualFragment.getViewModel();
        FragmentManualBinding fragmentManualBinding = manualFragment.binding;
        String str = null;
        NumberPicker numberPicker = fragmentManualBinding != null ? fragmentManualBinding.primaryNumberPicker : null;
        if (parkModel != null && parkModel.isDLR()) {
            id = (numberPicker == null || (displayedValues2 = numberPicker.getDisplayedValues()) == null) ? null : displayedValues2[numberPicker.getValue()];
            if (id == null) {
                id = "";
            }
        } else if (garageModel == null || (levels = garageModel.getLevels()) == null) {
            id = null;
        } else {
            LevelModel levelModel = levels.get((numberPicker != null ? numberPicker.getValue() : 1) - 1);
            if (levelModel != null) {
                id = levelModel.getId();
            } else {
                id = null;
            }
        }
        carFinderViewModel.setLevelId(id);
        CarFinderViewModel carFinderViewModel2 = (CarFinderViewModel) manualFragment.getViewModel();
        FragmentManualBinding fragmentManualBinding2 = manualFragment.binding;
        NumberPicker numberPicker2 = fragmentManualBinding2 != null ? fragmentManualBinding2.secondaryNumberPicker : null;
        if (numberPicker2 != null && (displayedValues = numberPicker2.getDisplayedValues()) != null) {
            str = displayedValues[numberPicker2.getValue()];
        }
        carFinderViewModel2.setRowValue(str != null ? str : "");
        ((CarFinderViewModel) manualFragment.getViewModel()).onRowConfirmed();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.disney.wdpro.transportation.car_finder_ui.manual.ManualFragment$createNumberPickerAccessibilityDelegate$1] */
    private final C00151 createNumberPickerAccessibilityDelegate(final PickerAccessibilityContext context) {
        return new androidx.core.view.a() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.ManualFragment.createNumberPickerAccessibilityDelegate.1
            public void onInitializeAccessibilityNodeInfo(View host, y4.j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                ManualFragment.this.populatePickerAccessibilityNodeInfo(info, context);
                View traversalBefore = context.getTraversalBefore();
                if (traversalBefore != null) {
                    info.e1(traversalBefore);
                }
                View traversalAfter = context.getTraversalAfter();
                if (traversalAfter != null) {
                    info.c1(traversalAfter);
                }
            }

            public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(event, "event");
                String strBuildPickerContentDescription = ManualFragment.this.buildPickerContentDescription(context.getPicker(), context.getTitleLabel(), context.getParkListCopiesModel());
                if (strBuildPickerContentDescription == null) {
                    return;
                }
                event.setBeforeText(null);
                event.getText().clear();
                event.getText().add(strBuildPickerContentDescription);
                event.setContentDescription(strBuildPickerContentDescription);
            }

            public boolean performAccessibilityAction(View host, int action, Bundle args) {
                Intrinsics.checkNotNullParameter(host, "host");
                if (action != 4096) {
                    return action != 8192 ? super.performAccessibilityAction(host, action, args) : ManualFragment.this.scrollNumberPicker(context.getPicker(), false);
                }
                return ManualFragment.this.scrollNumberPicker(context.getPicker(), true);
            }
        };
    }

    private final int ensureViewId(View view) {
        NestedScrollView rootView;
        if (view.getId() == -1) {
            view.setId(r0.k());
            return view.getId();
        }
        FragmentManualBinding fragmentManualBinding = this.binding;
        if (fragmentManualBinding == null || (rootView = fragmentManualBinding.getRoot()) == null) {
            rootView = view.getRootView();
        }
        if (rootView.findViewById(view.getId()) != view) {
            view.setId(r0.k());
        }
        return view.getId();
    }

    private final String[] getSecondaryNumberPickerValues(int newVal, ParkModel parkModel, GarageModel garageModel, String displayedValue) {
        List<LevelModel> levels;
        LevelModel levelModel;
        String[] rowsPicker;
        List<String> list;
        String[] strArr;
        List<String> list2;
        String[] strArr2;
        if ((parkModel != null ? parkModel.getSectionMap() : null) != null) {
            HashMap<String, List<String>> sectionMap = parkModel.getSectionMap();
            return (sectionMap == null || (list2 = sectionMap.get(displayedValue)) == null || (strArr2 = (String[]) list2.toArray(new String[0])) == null) ? DEFAULT_PICKER_VALUES : strArr2;
        }
        if ((garageModel != null ? garageModel.getSectionMap() : null) != null) {
            HashMap<String, List<String>> sectionMap2 = garageModel.getSectionMap();
            return (sectionMap2 == null || (list = sectionMap2.get(displayedValue)) == null || (strArr = (String[]) list.toArray(new String[0])) == null) ? DEFAULT_PICKER_VALUES : strArr;
        }
        if (newVal > 0) {
            return (garageModel == null || (levels = garageModel.getLevels()) == null || (levelModel = levels.get(newVal + (-1))) == null || (rowsPicker = levelModel.getRowsPicker()) == null) ? DEFAULT_PICKER_VALUES : rowsPicker;
        }
        return DEFAULT_PICKER_VALUES;
    }

    private final int getSectionInitValue(GarageModel garageModel, SectionModel sectionModel, String pleaseSelectText) {
        HashMap<String, List<String>> sectionMap;
        List<String> sections;
        List<String> aisles;
        if (garageModel == null || (sectionMap = garageModel.getSectionMap()) == null) {
            return -1;
        }
        String str = null;
        List<String> list = sectionMap.get((sectionModel == null || (aisles = sectionModel.getAisles()) == null) ? null : (String) CollectionsKt.first(aisles));
        if (list == null) {
            return -1;
        }
        if (sectionModel != null && (sections = sectionModel.getSections()) != null) {
            for (String str2 : sections) {
                if (!Intrinsics.areEqual(str2, pleaseSelectText)) {
                    str = str2;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        return CollectionsKt.indexOf(list, str);
    }

    private final void handleEvents(CarFinderViewModel.Events event) {
        if (event instanceof CarFinderViewModel.Events.OnChangeParkClicked) {
            handleOnChangeParkClicked((CarFinderViewModel.Events.OnChangeParkClicked) event);
            return;
        }
        if (event instanceof CarFinderViewModel.Events.OnGarageSelected) {
            handleOnGarageSelected((CarFinderViewModel.Events.OnGarageSelected) event);
            return;
        }
        if (event instanceof CarFinderViewModel.Events.OnChangeGarageClicked) {
            handleOnChangeGarageClicked((CarFinderViewModel.Events.OnChangeGarageClicked) event);
        } else if (event instanceof CarFinderViewModel.Events.OnLevelChangeClicked) {
            handleOnLevelChangeClicked((CarFinderViewModel.Events.OnLevelChangeClicked) event);
        } else if (event instanceof CarFinderViewModel.Events.OnRowConfirmed) {
            handleOnRowConfirmed();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleLoadedState(CarFinderViewModel.State.ManualLoadedState state) throws NoWhenBranchMatchedException {
        FragmentManualBinding fragmentManualBinding = this.binding;
        if (fragmentManualBinding == null || state.getCarFinderModel().getParkListCopiesModel() == null) {
            return;
        }
        if (this.farAwayMode) {
            initTooFarAway(state);
            this.farAwayMode = false;
            this.isManual = true;
        } else {
            this.isManual = state.getIsManualEnter();
            initManual(state);
        }
        fragmentManualBinding.cancelButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManualFragment.handleLoadedState$lambda$0$0$0(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleLoadedState$lambda$0$0$0(ManualFragment manualFragment, View view) {
        manualFragment.hideTooFarAwayButtons();
        manualFragment.hideLocateEventButtons();
        CarLocatorBottomSheetDialogFragment carLocatorBottomSheetDialogFragment = manualFragment.bottomSheetDialogFragment;
        if (carLocatorBottomSheetDialogFragment != null) {
            carLocatorBottomSheetDialogFragment.dismiss();
        }
        ((CarFinderViewModel) manualFragment.getViewModel()).trackTFAExitAction();
    }

    private final void handleOnChangeGarageClicked(CarFinderViewModel.Events.OnChangeGarageClicked event) {
        LinearLayout linearLayout;
        hideRows();
        hideLocateEventButtons();
        removeLastSelectedView();
        FragmentManualBinding fragmentManualBinding = this.binding;
        if (((fragmentManualBinding == null || (linearLayout = fragmentManualBinding.selectedLayout) == null) ? 0 : linearLayout.getChildCount()) >= 2) {
            removeLastSelectedView();
        }
        showGarages(event.getCarFinderModel(), event.getParkModel());
        hideSecondaryPicker();
    }

    private final void handleOnChangeParkClicked(CarFinderViewModel.Events.OnChangeParkClicked event) {
        clean();
        showParksList(event.getCarFinderModel());
    }

    private final void handleOnGarageSelected(CarFinderViewModel.Events.OnGarageSelected event) {
        if (event.getGarageModel() != null) {
            showRowsOrLevels(event.getCarFinderModel(), event.getGarageModel(), null, event.getParkModel());
        }
    }

    private final void handleOnLevelChangeClicked(CarFinderViewModel.Events.OnLevelChangeClicked event) {
        removeLastSelectedView();
        hideRows();
        showLevelsOrAisles$default(this, event.getCarFinderModel(), event.getParkModel(), event.getGarageModel(), null, null, null, 56, null);
        resetNumberPicker();
    }

    private final void handleOnRowConfirmed() {
        hideLocateEventButtons();
        CarLocatorBottomSheetDialogFragment carLocatorBottomSheetDialogFragment = this.bottomSheetDialogFragment;
        if (carLocatorBottomSheetDialogFragment != null) {
            carLocatorBottomSheetDialogFragment.dismiss();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleState(CarFinderViewModel.State state) throws NoWhenBranchMatchedException {
        if (state instanceof CarFinderViewModel.State.ManualLoadedState) {
            handleLoadedState((CarFinderViewModel.State.ManualLoadedState) state);
        } else if (state instanceof CarFinderViewModel.State.ManualError) {
            c.l(this, 0, 0, (com.disney.wdpro.support.dialog.p.d) null, 7, (Object) null);
        }
    }

    private final void hideLocateEventButtons() {
        FragmentManualBinding fragmentManualBinding = this.binding;
        if (fragmentManualBinding != null) {
            fragmentManualBinding.confirmButton.setVisibility(8);
        }
    }

    private final void hideRecyclerGrid() {
        FragmentManualBinding fragmentManualBinding = this.binding;
        if (fragmentManualBinding != null) {
            fragmentManualBinding.recyclerViewGrid.setVisibility(8);
        }
    }

    private final void hideRows() {
        FragmentManualBinding fragmentManualBinding = this.binding;
        if (fragmentManualBinding != null) {
            fragmentManualBinding.sectionPicker.setVisibility(8);
            fragmentManualBinding.sectionPickerSubtitle.setVisibility(8);
        }
    }

    private final void hideSecondaryPicker() {
        FragmentManualBinding fragmentManualBinding = this.binding;
        if (fragmentManualBinding != null) {
            fragmentManualBinding.secondaryPickerLayout.setVisibility(8);
        }
    }

    private final void hideTooFarAwayButtons() {
        FragmentManualBinding fragmentManualBinding = this.binding;
        if (fragmentManualBinding != null) {
            fragmentManualBinding.cancelButton.setVisibility(8);
            fragmentManualBinding.confirmButton.setVisibility(8);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void initManual(CarFinderViewModel.State.ManualLoadedState state) throws NoWhenBranchMatchedException {
        ParkListCopiesModel parkListCopiesModel;
        FragmentManualBinding fragmentManualBinding = this.binding;
        if (fragmentManualBinding != null && (parkListCopiesModel = state.getCarFinderModel().getParkListCopiesModel()) != null) {
            fragmentManualBinding.tooFarDesc.setVisibility(8);
            fragmentManualBinding.sectionPicker.setVisibility(8);
            fragmentManualBinding.confirmButton.setText(parkListCopiesModel.getConfirmAndSaveButtonText());
            fragmentManualBinding.confirmButton.setEnabled(false);
            fragmentManualBinding.primaryNumberPicker.setWrapSelectorWheel(false);
            fragmentManualBinding.secondaryNumberPicker.setWrapSelectorWheel(false);
        }
        clean();
        if (state.getParkModel() == null) {
            showParksList(state.getCarFinderModel());
            ((CarFinderViewModel) getViewModel()).trackNoPropertySelectedState();
            return;
        }
        showGaragesOrRows(state.getCarFinderModel(), state.getParkModel(), state.getSectionModel());
        if (state.getGarageModel() == null || !state.getItShouldSelectLevel()) {
            return;
        }
        showRowsOrLevels(state.getCarFinderModel(), state.getGarageModel(), state.getSectionModel(), state.getParkModel());
    }

    private final void initTooFarAway(final CarFinderViewModel.State.ManualLoadedState state) {
        ParkListCopiesModel parkListCopiesModel;
        CarFinderViewModel carFinderViewModel = (CarFinderViewModel) getViewModel();
        ParkListCopiesModel parkListCopiesModel2 = state.getCarFinderModel().getParkListCopiesModel();
        String tooFarTitle = parkListCopiesModel2 != null ? parkListCopiesModel2.getTooFarTitle() : null;
        ParkListCopiesModel parkListCopiesModel3 = state.getCarFinderModel().getParkListCopiesModel();
        carFinderViewModel.trackTooFarAwayState(tooFarTitle, parkListCopiesModel3 != null ? parkListCopiesModel3.getTooFarDescription() : null);
        showTooFarAwayButtons();
        FragmentManualBinding fragmentManualBinding = this.binding;
        if (fragmentManualBinding == null || (parkListCopiesModel = state.getCarFinderModel().getParkListCopiesModel()) == null) {
            return;
        }
        fragmentManualBinding.tooFarDesc.setText(parkListCopiesModel.getTooFarDescription());
        fragmentManualBinding.tooFarDesc.setContentDescription(parkListCopiesModel.getTooFarDescription());
        fragmentManualBinding.confirmButton.setText(parkListCopiesModel.getManualButtonText());
        fragmentManualBinding.confirmButton.setContentDescription(parkListCopiesModel.getManualButtonText());
        fragmentManualBinding.confirmButton.setEnabled(true);
        fragmentManualBinding.cancelButton.setText(parkListCopiesModel.getExitButtonText());
        fragmentManualBinding.cancelButton.setContentDescription(parkListCopiesModel.getExitButtonText());
        fragmentManualBinding.tooFarDesc.setVisibility(0);
        fragmentManualBinding.sectionPicker.setVisibility(8);
        fragmentManualBinding.recyclerViewGrid.setVisibility(8);
        fragmentManualBinding.confirmButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.c
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws NoWhenBranchMatchedException {
                ManualFragment.initTooFarAway$lambda$0$0$0(this.a, state, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void initTooFarAway$lambda$0$0$0(ManualFragment manualFragment, CarFinderViewModel.State.ManualLoadedState manualLoadedState, View view) throws NoWhenBranchMatchedException {
        ((CarFinderViewModel) manualFragment.getViewModel()).trackTFAManuallyEntryAction();
        manualFragment.hideTooFarAwayButtons();
        manualFragment.initManual(manualLoadedState);
    }

    private final boolean isFocusOrderTarget(View view) {
        if (view.getVisibility() == 0) {
            return view.isFocusable() || view.isClickable();
        }
        return false;
    }

    private final void linkFocusOrder(View before, View after) {
        int iEnsureViewId = ensureViewId(after);
        int iEnsureViewId2 = ensureViewId(before);
        before.setAccessibilityTraversalAfter(iEnsureViewId);
        before.setNextFocusForwardId(iEnsureViewId);
        after.setAccessibilityTraversalBefore(iEnsureViewId2);
    }

    private final void linkPickerStepCriticalFocusOrder(FragmentManualBinding binding, boolean includeSecondary) {
        Object obj;
        View closeButton;
        LinearLayout linearLayout = binding.selectedLayout;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "selectedLayout");
        View view = (View) CollectionsKt.lastOrNull(collectFocusableChildrenInOrder(linearLayout));
        View viewResolvePickerSectionEntry = resolvePickerSectionEntry(binding);
        if (view != null) {
            linkFocusOrder(view, viewResolvePickerSectionEntry);
        }
        TextView textView = binding.primarySubtitle.getVisibility() == 0 ? binding.primarySubtitle : binding.primaryTitle;
        Intrinsics.checkNotNull(textView);
        NumberPicker numberPicker = binding.primaryNumberPicker;
        Intrinsics.checkNotNullExpressionValue(numberPicker, "primaryNumberPicker");
        linkFocusOrder(textView, numberPicker);
        if (includeSecondary && binding.secondaryPickerLayout.getVisibility() == 0) {
            obj = binding.secondaryNumberPicker;
            Intrinsics.checkNotNull(obj);
        } else {
            obj = binding.confirmButton;
            Intrinsics.checkNotNull(obj);
        }
        if (Intrinsics.areEqual(obj, binding.confirmButton)) {
            NumberPicker numberPicker2 = binding.primaryNumberPicker;
            Intrinsics.checkNotNullExpressionValue(numberPicker2, "primaryNumberPicker");
            Button button = binding.confirmButton;
            Intrinsics.checkNotNullExpressionValue(button, "confirmButton");
            linkFocusOrder(numberPicker2, button);
        } else {
            NumberPicker numberPicker3 = binding.primaryNumberPicker;
            Intrinsics.checkNotNullExpressionValue(numberPicker3, "primaryNumberPicker");
            TextView textView2 = binding.secondaryTitle;
            Intrinsics.checkNotNullExpressionValue(textView2, "secondaryTitle");
            linkFocusOrder(numberPicker3, textView2);
            TextView textView3 = binding.secondaryTitle;
            Intrinsics.checkNotNullExpressionValue(textView3, "secondaryTitle");
            NumberPicker numberPicker4 = binding.secondaryNumberPicker;
            Intrinsics.checkNotNullExpressionValue(numberPicker4, "secondaryNumberPicker");
            linkFocusOrder(textView3, numberPicker4);
            NumberPicker numberPicker5 = binding.secondaryNumberPicker;
            Intrinsics.checkNotNullExpressionValue(numberPicker5, "secondaryNumberPicker");
            Button button2 = binding.confirmButton;
            Intrinsics.checkNotNullExpressionValue(button2, "confirmButton");
            linkFocusOrder(numberPicker5, button2);
        }
        CarLocatorBottomSheetDialogFragment carLocatorBottomSheetDialogFragment = this.bottomSheetDialogFragment;
        if (carLocatorBottomSheetDialogFragment == null || (closeButton = carLocatorBottomSheetDialogFragment.getCloseButton()) == null) {
            return;
        }
        Button button3 = binding.confirmButton;
        Intrinsics.checkNotNullExpressionValue(button3, "confirmButton");
        linkFocusOrder(button3, closeButton);
    }

    private final void loadObservers() {
        ((CarFinderViewModel) getViewModel()).getCarFinderStatesLiveData().observe(this, new ManualFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.g
            public final Object invoke(Object obj) {
                return ManualFragment.loadObservers$lambda$0(this.a, (CarFinderViewModel.State) obj);
            }
        }));
        ((CarFinderViewModel) getViewModel()).getCarFinderEventsLiveData().observe(this, new ManualFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.h
            public final Object invoke(Object obj) {
                return ManualFragment.loadObservers$lambda$1(this.a, (CarFinderViewModel.Events) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit loadObservers$lambda$0(ManualFragment manualFragment, CarFinderViewModel.State state) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(state);
        manualFragment.handleState(state);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadObservers$lambda$1(ManualFragment manualFragment, CarFinderViewModel.Events events) {
        Intrinsics.checkNotNull(events);
        manualFragment.handleEvents(events);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pickerChildSuppressLayoutListener$lambda$0(ManualFragment manualFragment, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (view instanceof NumberPicker) {
            manualFragment.suppressNumberPickerChildAccessibility((NumberPicker) view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void populatePickerAccessibilityNodeInfo(y4.j info, PickerAccessibilityContext context) {
        String strBuildPickerContentDescription = buildPickerContentDescription(context.getPicker(), context.getTitleLabel(), context.getParkListCopiesModel());
        info.q0(Spinner.class.getName());
        info.B0(true);
        info.U0(true);
        info.z0(context.getPicker().isEnabled());
        info.a1(strBuildPickerContentDescription);
        info.u0(strBuildPickerContentDescription);
        info.b(y4.j.a.q);
        info.b(y4.j.a.r);
    }

    private final void prepareNumberPickerForFocusOrder(NumberPicker picker) {
        picker.setVisibility(0);
        picker.setFocusable(true);
        picker.setFocusableInTouchMode(false);
        picker.setImportantForAccessibility(1);
        r0.C0(picker, true);
        suppressNumberPickerChildAccessibility(picker);
    }

    private final void preparePickerLabelForFocusOrder(TextView view) {
        view.setContentDescription(view.getText());
        r0.o0(view, false);
        view.setFocusable(true);
        view.setFocusableInTouchMode(false);
    }

    private final void preparePickerStepForFocusOrder(FragmentManualBinding binding) {
        binding.sectionPicker.setVisibility(0);
        binding.sectionPicker.setImportantForAccessibility(2);
        binding.confirmButton.setVisibility(0);
        NumberPicker numberPicker = binding.primaryNumberPicker;
        Intrinsics.checkNotNullExpressionValue(numberPicker, "primaryNumberPicker");
        prepareNumberPickerForFocusOrder(numberPicker);
        NumberPicker numberPicker2 = binding.secondaryNumberPicker;
        Intrinsics.checkNotNullExpressionValue(numberPicker2, "secondaryNumberPicker");
        prepareNumberPickerForFocusOrder(numberPicker2);
        binding.primaryNumberPicker.addOnLayoutChangeListener(this.pickerChildSuppressLayoutListener);
        binding.secondaryNumberPicker.addOnLayoutChangeListener(this.pickerChildSuppressLayoutListener);
    }

    private final void refreshNumberPickerAccessibility(NumberPicker picker) {
        if (picker != null) {
            picker.sendAccessibilityEvent(4);
        }
    }

    private final void removeAllLastSelectedView() {
        FragmentManualBinding fragmentManualBinding = this.binding;
        if (fragmentManualBinding == null || fragmentManualBinding.selectedLayout.getChildCount() <= 0) {
            return;
        }
        fragmentManualBinding.selectedLayout.removeAllViews();
        fragmentManualBinding.selectedLayout.setVisibility(8);
    }

    private final void removeLastSelectedView() {
        FragmentManualBinding fragmentManualBinding = this.binding;
        if (fragmentManualBinding != null) {
            if (fragmentManualBinding.selectedLayout.getChildCount() == 0) {
                fragmentManualBinding.selectedLayout.setVisibility(8);
            } else {
                LinearLayout linearLayout = fragmentManualBinding.selectedLayout;
                linearLayout.removeViewAt(linearLayout.getChildCount() - 1);
            }
        }
    }

    private final void requestAccessibilityFocus(final View view, long delayMs) {
        if (view == null) {
            return;
        }
        final Function0 function0 = new Function0() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.j
            public final Object invoke() {
                return ManualFragment.requestAccessibilityFocus$lambda$0(view);
            }
        };
        if (delayMs <= 0) {
            view.post(new Runnable() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.k
                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.l
                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            }, delayMs);
        }
    }

    static /* synthetic */ void requestAccessibilityFocus$default(ManualFragment manualFragment, View view, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 500;
        }
        manualFragment.requestAccessibilityFocus(view, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestAccessibilityFocus$lambda$0(View view) {
        view.requestFocus();
        view.sendAccessibilityEvent(8);
        return Unit.INSTANCE;
    }

    private final void resetNumberPicker() {
        FragmentManualBinding fragmentManualBinding = this.binding;
        if (fragmentManualBinding != null) {
            fragmentManualBinding.primaryNumberPicker.setValue(0);
        }
    }

    private final View resolvePickerSectionEntry(FragmentManualBinding binding) {
        if (binding.sectionPickerSubtitle.getVisibility() != 0) {
            TextView textView = binding.primaryTitle;
            Intrinsics.checkNotNull(textView);
            return textView;
        }
        TextView textView2 = binding.sectionPickerSubtitle;
        Intrinsics.checkNotNullExpressionValue(textView2, "sectionPickerSubtitle");
        preparePickerLabelForFocusOrder(textView2);
        TextView textView3 = binding.sectionPickerSubtitle;
        Intrinsics.checkNotNull(textView3);
        return textView3;
    }

    private final void runWhenPickersHaveChildren(final NumberPicker primaryPicker, final NumberPicker secondaryPicker, final boolean includeSecondary, final Function0<Unit> action) {
        if (runWhenPickersHaveChildren$pickersReady(primaryPicker, includeSecondary, secondaryPicker)) {
            primaryPicker.post(new Runnable() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.x
                @Override // java.lang.Runnable
                public final void run() {
                    action.invoke();
                }
            });
            return;
        }
        primaryPicker.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.ManualFragment$runWhenPickersHaveChildren$listener$1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (ManualFragment.runWhenPickersHaveChildren$pickersReady(primaryPicker, includeSecondary, secondaryPicker)) {
                    primaryPicker.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    action.invoke();
                }
            }
        });
        primaryPicker.requestLayout();
        if (secondaryPicker != null) {
            secondaryPicker.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean runWhenPickersHaveChildren$pickersReady(NumberPicker numberPicker, boolean z, NumberPicker numberPicker2) {
        return (numberPicker.getChildCount() > 0) && (!z || numberPicker2 == null || numberPicker2.getVisibility() != 0 || numberPicker2.getChildCount() > 0);
    }

    private final void runWhenRecyclerViewHasChildren(final RecyclerView recyclerView, final Function0<Unit> action) {
        if (recyclerView.getChildCount() > 0) {
            recyclerView.post(new Runnable() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.m
                @Override // java.lang.Runnable
                public final void run() {
                    action.invoke();
                }
            });
            return;
        }
        recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.ManualFragment$runWhenRecyclerViewHasChildren$listener$1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (recyclerView.getChildCount() == 0) {
                    return;
                }
                recyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                action.invoke();
            }
        });
        recyclerView.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean scrollNumberPicker(NumberPicker picker, boolean forward) {
        if (forward) {
            if (picker.getValue() >= picker.getMaxValue()) {
                return false;
            }
        } else if (picker.getValue() <= picker.getMinValue()) {
            return false;
        }
        picker.setValue(picker.getValue() + (forward ? 1 : -1));
        refreshNumberPickerAccessibility(picker);
        return true;
    }

    private final void setPickerTitlesStyle(boolean isDoublePicker) {
        FragmentManualBinding fragmentManualBinding = this.binding;
        if (fragmentManualBinding != null) {
            TextView textView = fragmentManualBinding.primaryTitle;
            Intrinsics.checkNotNullExpressionValue(textView, "primaryTitle");
            c.i(textView, isDoublePicker);
            TextView textView2 = fragmentManualBinding.primaryTitle;
            Intrinsics.checkNotNullExpressionValue(textView2, "primaryTitle");
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            c.b(textView2, contextRequireContext, isDoublePicker);
            TextView textView3 = fragmentManualBinding.secondaryTitle;
            Intrinsics.checkNotNullExpressionValue(textView3, "secondaryTitle");
            c.i(textView3, isDoublePicker);
            TextView textView4 = fragmentManualBinding.secondaryTitle;
            Intrinsics.checkNotNullExpressionValue(textView4, "secondaryTitle");
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            c.b(textView4, contextRequireContext2, isDoublePicker);
        }
    }

    static /* synthetic */ void setPickerTitlesStyle$default(ManualFragment manualFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        manualFragment.setPickerTitlesStyle(z);
    }

    private final NumberPicker.OnValueChangeListener setValueChangeListener(final FragmentManualBinding binding, final boolean isLevel, final ParkModel parkModel, final GarageModel garageModel, final TypeOfPicker pickerType, final SectionModel sectionModel, final String pleaseSelectText) {
        return new NumberPicker.OnValueChangeListener() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.s
            @Override // android.widget.NumberPicker.OnValueChangeListener
            public final void onValueChange(NumberPicker numberPicker, int i, int i2) {
                ManualFragment.setValueChangeListener$lambda$0(pickerType, binding, pleaseSelectText, isLevel, this, parkModel, garageModel, sectionModel, numberPicker, i, i2);
            }
        };
    }

    static /* synthetic */ NumberPicker.OnValueChangeListener setValueChangeListener$default(ManualFragment manualFragment, FragmentManualBinding fragmentManualBinding, boolean z, ParkModel parkModel, GarageModel garageModel, TypeOfPicker typeOfPicker, SectionModel sectionModel, String str, int i, Object obj) {
        return manualFragment.setValueChangeListener(fragmentManualBinding, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : parkModel, (i & 8) != 0 ? null : garageModel, (i & 16) != 0 ? TypeOfPicker.DEFAULT : typeOfPicker, (i & 32) == 0 ? sectionModel : null, (i & 64) != 0 ? PLEASE_SELECT : str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setValueChangeListener$lambda$0(TypeOfPicker typeOfPicker, FragmentManualBinding fragmentManualBinding, String str, boolean z, ManualFragment manualFragment, ParkModel parkModel, GarageModel garageModel, SectionModel sectionModel, NumberPicker numberPicker, int i, int i2) {
        Button button;
        Button button2;
        List<String> sections;
        Button button3;
        String[] displayedValues;
        String[] displayedValues2 = numberPicker.getDisplayedValues();
        String str2 = null;
        String str3 = displayedValues2 != null ? displayedValues2[i2] : null;
        if (str3 == null) {
            str3 = "";
        }
        if (typeOfPicker == TypeOfPicker.PRIMARY_DUAL_PICKER) {
            NumberPicker numberPicker2 = fragmentManualBinding != null ? fragmentManualBinding.secondaryNumberPicker : null;
            String str4 = (numberPicker2 == null || (displayedValues = numberPicker2.getDisplayedValues()) == null) ? null : displayedValues[numberPicker2.getValue()];
            String str5 = str4 != null ? str4 : "";
            if (fragmentManualBinding != null && (button3 = fragmentManualBinding.confirmButton) != null) {
                button3.setEnabled((StringsKt.equals(StringsKt.trimStart(str3).toString(), str, true) || StringsKt.equals(StringsKt.trimStart(str5).toString(), str, true)) ? false : true);
            }
        } else if (fragmentManualBinding != null && (button = fragmentManualBinding.confirmButton) != null) {
            button.setEnabled(!StringsKt.equals(StringsKt.trimStart(str3).toString(), str, true));
        }
        if (z) {
            String[] secondaryNumberPickerValues = manualFragment.getSecondaryNumberPickerValues(i2, parkModel, garageModel, str3);
            if (sectionModel != null && (sections = sectionModel.getSections()) != null) {
                Iterator<T> it = sections.iterator();
                do {
                    if (!it.hasNext()) {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    str2 = (String) it.next();
                } while (Intrinsics.areEqual(str2, StringUtilsKt.DELIMITER + str));
            }
            int iIndexOf = ArraysKt.indexOf(secondaryNumberPickerValues, str2);
            manualFragment.updateSecondaryNumberPicker(fragmentManualBinding, secondaryNumberPickerValues, iIndexOf);
            if (fragmentManualBinding != null && (button2 = fragmentManualBinding.confirmButton) != null) {
                button2.setEnabled(iIndexOf != -1);
            }
            ((CarFinderViewModel) manualFragment.getViewModel()).trackSelectLevelAction();
        } else {
            ((CarFinderViewModel) manualFragment.getViewModel()).trackSelectRowAction();
        }
        manualFragment.refreshNumberPickerAccessibility(numberPicker);
    }

    private final void showBothPicker() {
        FragmentManualBinding fragmentManualBinding = this.binding;
        if (fragmentManualBinding != null) {
            fragmentManualBinding.secondaryPickerLayout.setVisibility(0);
        }
    }

    private final void showDoublePickerSubtitle(ParkListCopiesModel parkListCopiesModel) {
        FragmentManualBinding fragmentManualBinding = this.binding;
        if (fragmentManualBinding != null) {
            setPickerTitlesStyle$default(this, false, 1, null);
            fragmentManualBinding.primarySubtitle.setVisibility(8);
            fragmentManualBinding.sectionPickerSubtitle.setVisibility(0);
            String pickerSubtitle = parkListCopiesModel != null ? parkListCopiesModel.getPickerSubtitle(this.isManual) : null;
            fragmentManualBinding.sectionPickerSubtitle.setText(pickerSubtitle);
            fragmentManualBinding.sectionPickerSubtitle.setContentDescription(pickerSubtitle);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028  */
    private final void showGarages(final CarFinderModel carFinderModel, final ParkModel park) {
        String sectionListTitle;
        Map<String, ParkListCopiesModel> parkListByPark;
        FragmentManualBinding fragmentManualBinding = this.binding;
        if (fragmentManualBinding != null) {
            TextView textView = fragmentManualBinding.manualTitle;
            if (carFinderModel == null || (parkListByPark = carFinderModel.getParkListByPark()) == null) {
                sectionListTitle = null;
            } else {
                ParkListCopiesModel orDefault = parkListByPark.getOrDefault(park != null ? park.getId() : null, carFinderModel.getParkListCopiesModel());
                if (orDefault != null) {
                    sectionListTitle = orDefault.getSectionListTitle();
                } else {
                    sectionListTitle = null;
                }
            }
            if (sectionListTitle == null) {
                sectionListTitle = "";
            }
            textView.setText(sectionListTitle);
            showRecyclerGrid(10, 8, 3, park != null ? park.getGridModel() : null, new Function1() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.r
                public final Object invoke(Object obj) {
                    return ManualFragment.showGarages$lambda$0$0(this.a, carFinderModel, park, (String) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showGarages$lambda$0$0(ManualFragment manualFragment, CarFinderModel carFinderModel, ParkModel parkModel, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        ((CarFinderViewModel) manualFragment.getViewModel()).onGarageSelected(carFinderModel, parkModel, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    private final void showGaragesOrRows(final CarFinderModel carFinderModel, ParkModel park, SectionModel sectionModel) throws NoWhenBranchMatchedException {
        String str;
        List<String> sections;
        List<String> aisles;
        List<String> aisles2;
        List<String> rows;
        ParkListCopiesModel parkListCopiesModel;
        ParkListCopiesModel parkListCopiesModel2;
        ((CarFinderViewModel) getViewModel()).setPropertyId(park.getId());
        hideRows();
        hideRecyclerGrid();
        removeLastSelectedView();
        Object objValueOf = null;
        String parkTileTitle = (carFinderModel == null || (parkListCopiesModel2 = carFinderModel.getParkListCopiesModel()) == null) ? null : parkListCopiesModel2.getParkTileTitle();
        if (parkTileTitle == null) {
            parkTileTitle = "";
            str = parkTileTitle;
        } else {
            str = "";
        }
        String title = park.getTitle();
        String str2 = str;
        String image = park.getImage();
        String parkTitleButtonText = (carFinderModel == null || (parkListCopiesModel = carFinderModel.getParkListCopiesModel()) == null) ? null : parkListCopiesModel.getParkTitleButtonText();
        if (parkTitleButtonText == null) {
            parkTitleButtonText = str2;
        }
        addAndTrackItemLocationSelected(parkTileTitle, title, image, null, parkTitleButtonText, park.getId(), CarLocatorAnalyticsUtils.ITEM_LOCATION_TRACK_TIER_1, new View.OnClickListener() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManualFragment.showGaragesOrRows$lambda$0(this.a, carFinderModel, view);
            }
        });
        int i = WhenMappings.$EnumSwitchMapping$0[park.getType().ordinal()];
        if (i == 1) {
            showGarages(carFinderModel, park);
            return;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        if (!park.isDLR()) {
            ParkListCopiesModel parkListCopiesModel3 = carFinderModel != null ? carFinderModel.getParkListCopiesModel() : null;
            String[] rowsPicker = park.getRowsPicker();
            String[] rowsPicker2 = park.getRowsPicker();
            if (sectionModel != null && (rows = sectionModel.getRows()) != null) {
                objValueOf = (String) CollectionsKt.first(rows);
            }
            showRows(parkListCopiesModel3, rowsPicker, Integer.valueOf(ArraysKt.indexOf(rowsPicker2, objValueOf)));
            return;
        }
        Integer numValueOf = Integer.valueOf(ArraysKt.indexOf(park.getRowsPicker(), (sectionModel == null || (aisles2 = sectionModel.getAisles()) == null) ? null : (String) CollectionsKt.first(aisles2)));
        HashMap<String, List<String>> sectionMap = park.getSectionMap();
        if (sectionMap != null) {
            List<String> list = sectionMap.get((sectionModel == null || (aisles = sectionModel.getAisles()) == null) ? null : (String) CollectionsKt.first(aisles));
            if (list != null) {
                if (sectionModel != null && (sections = sectionModel.getSections()) != null) {
                    objValueOf = (String) CollectionsKt.first(sections);
                }
                objValueOf = Integer.valueOf(CollectionsKt.indexOf(list, objValueOf));
            }
        }
        showLevelsOrAisles$default(this, carFinderModel, park, null, numValueOf, objValueOf, sectionModel, 4, null);
        ((CarFinderViewModel) getViewModel()).trackNoRowSelectedState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showGaragesOrRows$lambda$0(ManualFragment manualFragment, CarFinderModel carFinderModel, View view) {
        ((CarFinderViewModel) manualFragment.getViewModel()).onChangeParkClicked(carFinderModel);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    private final void showLevelsOrAisles(CarFinderModel carFinderModel, ParkModel parkModel, GarageModel garageModel, Integer primaryFirstSectionValue, Integer secondaryFirstSectionValue, SectionModel sectionModel) {
        String[] levelsPicker;
        String[] strArr;
        ParkListCopiesModel parkListCopiesModel;
        ParkListCopiesModel parkListCopiesModel2;
        String[] displayedValues;
        ParkListCopiesModel parkListCopiesModel3;
        ParkListCopiesModel parkListCopiesModel4;
        ParkListCopiesModel parkListCopiesModel5;
        ParkListCopiesModel parkListCopiesModel6;
        showLocateEventButtons();
        showBothPicker();
        String levelListTitle = null;
        showDoublePickerSubtitle(carFinderModel != null ? carFinderModel.getParkListCopiesModel() : null);
        String levelListTitle2 = (carFinderModel == null || (parkListCopiesModel6 = carFinderModel.getParkListCopiesModel()) == null) ? null : parkListCopiesModel6.getLevelListTitle();
        if (ValidationUtilsKt.isNullOrEmpty(garageModel)) {
            if (parkModel != null) {
                levelsPicker = parkModel.getRowsPicker();
                strArr = levelsPicker;
            } else {
                strArr = null;
            }
        } else if (garageModel != null) {
            levelsPicker = garageModel.getLevelsPicker();
            strArr = levelsPicker;
        } else {
            strArr = null;
        }
        showPickerSection(levelListTitle2, strArr, (primaryFirstSectionValue != null && primaryFirstSectionValue.intValue() == -1) ? null : primaryFirstSectionValue, createDualPickerConfirmListener(parkModel, garageModel), setValueChangeListener(this.binding, true, parkModel, garageModel, TypeOfPicker.PRIMARY_DUAL_PICKER, sectionModel, (carFinderModel == null || (parkListCopiesModel5 = carFinderModel.getParkListCopiesModel()) == null) ? null : parkListCopiesModel5.getPleaseSelectText()), (carFinderModel == null || (parkListCopiesModel4 = carFinderModel.getParkListCopiesModel()) == null) ? null : parkListCopiesModel4.getPickerSubtitle(this.isManual));
        String rowListTitle = (carFinderModel == null || (parkListCopiesModel3 = carFinderModel.getParkListCopiesModel()) == null) ? null : parkListCopiesModel3.getRowListTitle();
        int iIntValue = secondaryFirstSectionValue != null ? secondaryFirstSectionValue.intValue() : 0;
        FragmentManualBinding fragmentManualBinding = this.binding;
        NumberPicker numberPicker = fragmentManualBinding != null ? fragmentManualBinding.primaryNumberPicker : null;
        String str = (numberPicker == null || (displayedValues = numberPicker.getDisplayedValues()) == null) ? null : displayedValues[numberPicker.getValue()];
        if (str == null) {
            str = "";
        }
        showSecondaryPickerSection(rowListTitle, getSecondaryNumberPickerValues(iIntValue, parkModel, garageModel, str), (secondaryFirstSectionValue != null && secondaryFirstSectionValue.intValue() == -1) ? null : secondaryFirstSectionValue, setValueChangeListener$default(this, this.binding, false, null, null, null, null, null, 126, null));
        FragmentManualBinding fragmentManualBinding2 = this.binding;
        if (fragmentManualBinding2 != null) {
            fragmentManualBinding2.confirmButton.setText((carFinderModel == null || (parkListCopiesModel2 = carFinderModel.getParkListCopiesModel()) == null) ? null : parkListCopiesModel2.getConfirmAndSaveButtonText());
            fragmentManualBinding2.confirmButton.setEnabled((primaryFirstSectionValue == null || secondaryFirstSectionValue == null) ? false : true);
            fragmentManualBinding2.confirmButton.setVisibility(0);
        }
        ParkListCopiesModel parkListCopiesModel7 = carFinderModel != null ? carFinderModel.getParkListCopiesModel() : null;
        if (carFinderModel != null && (parkListCopiesModel = carFinderModel.getParkListCopiesModel()) != null) {
            levelListTitle = parkListCopiesModel.getLevelListTitle();
        }
        wirePickerStepTraversal(true, parkListCopiesModel7, levelListTitle);
    }

    static /* synthetic */ void showLevelsOrAisles$default(ManualFragment manualFragment, CarFinderModel carFinderModel, ParkModel parkModel, GarageModel garageModel, Integer num, Integer num2, SectionModel sectionModel, int i, Object obj) {
        if ((i & 2) != 0) {
            parkModel = null;
        }
        if ((i & 4) != 0) {
            garageModel = null;
        }
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            num2 = null;
        }
        if ((i & 32) != 0) {
            sectionModel = null;
        }
        manualFragment.showLevelsOrAisles(carFinderModel, parkModel, garageModel, num, num2, sectionModel);
    }

    private final void showLocateEventButtons() {
        FragmentManualBinding fragmentManualBinding = this.binding;
        if (fragmentManualBinding != null) {
            fragmentManualBinding.confirmButton.setVisibility(0);
        }
    }

    private final void showParksList(CarFinderModel carFinderModel) {
        ParkListCopiesModel parkListCopiesModel;
        ParkListCopiesModel parkListCopiesModel2;
        FragmentManualBinding fragmentManualBinding = this.binding;
        if (fragmentManualBinding != null) {
            String manualEntryTitle = (carFinderModel == null || (parkListCopiesModel2 = carFinderModel.getParkListCopiesModel()) == null) ? null : parkListCopiesModel2.getManualEntryTitle();
            CarLocatorBottomSheetDialogFragment carLocatorBottomSheetDialogFragment = this.bottomSheetDialogFragment;
            if (carLocatorBottomSheetDialogFragment != null) {
                carLocatorBottomSheetDialogFragment.updateTitle(manualEntryTitle);
            }
            fragmentManualBinding.manualTitle.setText((carFinderModel == null || (parkListCopiesModel = carFinderModel.getParkListCopiesModel()) == null) ? null : parkListCopiesModel.getParkListTitle());
            showRecyclerGrid(12, 12, 2, carFinderModel != null ? carFinderModel.getGridModel() : null, new Function1() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.w
                public final Object invoke(Object obj) {
                    return ManualFragment.showParksList$lambda$0$0(this.a, (String) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showParksList$lambda$0$0(ManualFragment manualFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        ((CarFinderViewModel) manualFragment.getViewModel()).onParkClicked(str);
        return Unit.INSTANCE;
    }

    private final void showPickerSection(String title, String[] pickerValues, Integer firstSectionValue, View.OnClickListener buttonListener, NumberPicker.OnValueChangeListener numberPickerListener, String subtitle) {
        FragmentManualBinding fragmentManualBinding = this.binding;
        if (fragmentManualBinding != null) {
            fragmentManualBinding.primaryTitle.setText(title);
            fragmentManualBinding.primaryNumberPicker.setDisplayedValues(null);
            fragmentManualBinding.primaryNumberPicker.setMinValue(0);
            fragmentManualBinding.primaryNumberPicker.setMaxValue((pickerValues != null ? pickerValues.length : 1) - 1);
            fragmentManualBinding.primaryNumberPicker.setValue(TransformationUtilsKt.orZero(firstSectionValue));
            fragmentManualBinding.primaryNumberPicker.setDisplayedValues(pickerValues);
            fragmentManualBinding.primaryNumberPicker.setOnValueChangedListener(numberPickerListener);
            fragmentManualBinding.confirmButton.setOnClickListener(buttonListener);
            fragmentManualBinding.confirmButton.setEnabled((firstSectionValue == null || firstSectionValue.intValue() == -1) ? false : true);
            fragmentManualBinding.sectionPicker.setVisibility(0);
            fragmentManualBinding.manualTitle.setVisibility(8);
            fragmentManualBinding.primarySubtitle.setText(subtitle);
        }
    }

    static /* synthetic */ void showPickerSection$default(ManualFragment manualFragment, String str, String[] strArr, Integer num, View.OnClickListener onClickListener, NumberPicker.OnValueChangeListener onValueChangeListener, String str2, int i, Object obj) {
        if ((i & 32) != 0) {
            str2 = null;
        }
        manualFragment.showPickerSection(str, strArr, num, onClickListener, onValueChangeListener, str2);
    }

    private final void showRecyclerGrid(int paddingHorizontal, int paddingVertical, int columns, List<GridModel> data, final Function1<? super String, Unit> listener) {
        FragmentManualBinding fragmentManualBinding = this.binding;
        if (fragmentManualBinding != null) {
            fragmentManualBinding.recyclerViewGrid.setVisibility(0);
            fragmentManualBinding.recyclerViewGrid.setLayoutManager(new GridLayoutManager(requireContext(), columns));
            if (fragmentManualBinding.recyclerViewGrid.getItemDecorationCount() > 0) {
                fragmentManualBinding.recyclerViewGrid.removeItemDecorationAt(0);
            }
            fragmentManualBinding.recyclerViewGrid.addItemDecoration(new GridItemDecorator(paddingHorizontal, paddingVertical, columns));
            GridAdapter gridAdapter = new GridAdapter(new Function1() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.i
                public final Object invoke(Object obj) {
                    return ManualFragment.showRecyclerGrid$lambda$0$0(listener, (String) obj);
                }
            });
            gridAdapter.setData(data);
            fragmentManualBinding.recyclerViewGrid.setAdapter(gridAdapter);
            wireGridStepTraversal();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showRecyclerGrid$lambda$0$0(Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, "id");
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    private final void showRows(ParkListCopiesModel parkListCopiesModel, String[] rows, Integer firstSectionValue) {
        showLocateEventButtons();
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManualFragment.showRows$lambda$0(this.a, view);
            }
        };
        setPickerTitlesStyle(false);
        showPickerSection(parkListCopiesModel != null ? parkListCopiesModel.getRowListTitle() : null, rows, firstSectionValue, onClickListener, setValueChangeListener$default(this, this.binding, false, null, null, null, null, null, 126, null), parkListCopiesModel != null ? parkListCopiesModel.getPickerSubtitle(this.isManual) : null);
        FragmentManualBinding fragmentManualBinding = this.binding;
        if (fragmentManualBinding != null) {
            fragmentManualBinding.confirmButton.setText(parkListCopiesModel != null ? parkListCopiesModel.getConfirmAndSaveButtonText() : null);
            fragmentManualBinding.confirmButton.setVisibility(0);
            fragmentManualBinding.primarySubtitle.setVisibility(0);
        }
        wirePickerStepTraversal(false, parkListCopiesModel, parkListCopiesModel != null ? parkListCopiesModel.getRowListTitle() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRows$lambda$0(ManualFragment manualFragment, View view) {
        String[] displayedValues;
        CarFinderViewModel carFinderViewModel = (CarFinderViewModel) manualFragment.getViewModel();
        FragmentManualBinding fragmentManualBinding = manualFragment.binding;
        String str = null;
        NumberPicker numberPicker = fragmentManualBinding != null ? fragmentManualBinding.primaryNumberPicker : null;
        if (numberPicker != null && (displayedValues = numberPicker.getDisplayedValues()) != null) {
            str = displayedValues[numberPicker.getValue()];
        }
        if (str == null) {
            str = "";
        }
        carFinderViewModel.setRowValue(str);
        ((CarFinderViewModel) manualFragment.getViewModel()).onRowConfirmed();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    /* JADX WARN: Code duplicated, block: B:66:0x0112  */
    private final void showRowsOrLevels(CarFinderModel carFinderModel, GarageModel garageModel, SectionModel sectionModel, ParkModel parkModel) {
        String sectionTileTitle;
        String str;
        int iIndexOf;
        GuestParkingModel guestParkingModel;
        Integer numValueOf;
        String str2;
        ParkListCopiesModel parkListCopiesModel;
        String pleaseSelectText;
        List<String> aisles;
        List<String> rows;
        ParkListCopiesModel parkListCopiesModel2;
        Map<String, ParkListCopiesModel> parkListByPark;
        hideRecyclerGrid();
        showLocateEventButtons();
        String str3 = null;
        if (carFinderModel == null || (parkListByPark = carFinderModel.getParkListByPark()) == null) {
            sectionTileTitle = null;
        } else {
            ParkListCopiesModel orDefault = parkListByPark.getOrDefault(parkModel != null ? parkModel.getId() : null, carFinderModel.getParkListCopiesModel());
            if (orDefault != null) {
                sectionTileTitle = orDefault.getSectionTileTitle();
            } else {
                sectionTileTitle = null;
            }
        }
        if (sectionTileTitle == null) {
            sectionTileTitle = "";
            str = sectionTileTitle;
        } else {
            str = "";
        }
        String title = garageModel.getTitle();
        String str4 = str;
        String image = garageModel.getImage();
        String sectionTitleButtonText = (carFinderModel == null || (parkListCopiesModel2 = carFinderModel.getParkListCopiesModel()) == null) ? null : parkListCopiesModel2.getSectionTitleButtonText();
        if (sectionTitleButtonText == null) {
            sectionTitleButtonText = str4;
        }
        addAndTrackItemLocationSelected(sectionTileTitle, title, image, null, sectionTitleButtonText, garageModel.getId(), CarLocatorAnalyticsUtils.ITEM_LOCATION_TRACK_TIER_2, new View.OnClickListener() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManualFragment.showRowsOrLevels$lambda$0(this.a, view);
            }
        });
        if (garageModel.getType() == GarageModel.Type.LOT) {
            ((CarFinderViewModel) getViewModel()).setLotId(garageModel.getId());
            ParkListCopiesModel parkListCopiesModel3 = carFinderModel != null ? carFinderModel.getParkListCopiesModel() : null;
            String[] rowsPicker = garageModel.getRowsPicker();
            String[] rowsPicker2 = garageModel.getRowsPicker();
            if (sectionModel != null && (rows = sectionModel.getRows()) != null) {
                str3 = (String) CollectionsKt.first(rows);
            }
            showRows(parkListCopiesModel3, rowsPicker, Integer.valueOf(ArraysKt.indexOf(rowsPicker2, str3)));
            ((CarFinderViewModel) getViewModel()).trackNoRowSelectedState();
            return;
        }
        ((CarFinderViewModel) getViewModel()).setGarageId(garageModel.getId());
        if (parkModel == null || !parkModel.isDLR()) {
            iIndexOf = ArraysKt.indexOf(garageModel.getLevelsPicker(), (carFinderModel == null || (guestParkingModel = carFinderModel.getGuestParkingModel()) == null) ? null : guestParkingModel.getRowVal());
        } else {
            iIndexOf = ArraysKt.indexOf(garageModel.getLevelsPicker(), (sectionModel == null || (aisles = sectionModel.getAisles()) == null) ? null : (String) CollectionsKt.first(aisles));
        }
        if (parkModel == null || !parkModel.isDLR()) {
            numValueOf = null;
        } else {
            if (carFinderModel == null || (parkListCopiesModel = carFinderModel.getParkListCopiesModel()) == null || (pleaseSelectText = parkListCopiesModel.getPleaseSelectText()) == null) {
                str2 = " Please Select";
            } else {
                str2 = StringUtilsKt.DELIMITER + pleaseSelectText;
                if (str2 == null) {
                    str2 = " Please Select";
                }
            }
            numValueOf = Integer.valueOf(getSectionInitValue(garageModel, sectionModel, str2));
        }
        showLevelsOrAisles(carFinderModel, parkModel, garageModel, iIndexOf != -1 ? Integer.valueOf(iIndexOf) : null, (numValueOf != null && numValueOf.intValue() == -1) ? null : numValueOf, sectionModel);
    }

    static /* synthetic */ void showRowsOrLevels$default(ManualFragment manualFragment, CarFinderModel carFinderModel, GarageModel garageModel, SectionModel sectionModel, ParkModel parkModel, int i, Object obj) {
        if ((i & 4) != 0) {
            sectionModel = null;
        }
        if ((i & 8) != 0) {
            parkModel = null;
        }
        manualFragment.showRowsOrLevels(carFinderModel, garageModel, sectionModel, parkModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRowsOrLevels$lambda$0(ManualFragment manualFragment, View view) {
        ((CarFinderViewModel) manualFragment.getViewModel()).onChangeGarageClicked();
    }

    private final void showSecondaryPickerSection(String title, String[] pickerValues, Integer firstSectionValue, NumberPicker.OnValueChangeListener numberPickerListener) {
        FragmentManualBinding fragmentManualBinding = this.binding;
        if (fragmentManualBinding != null) {
            fragmentManualBinding.secondaryTitle.setText(title);
            fragmentManualBinding.secondaryNumberPicker.setDisplayedValues(null);
            fragmentManualBinding.secondaryNumberPicker.setMinValue(0);
            fragmentManualBinding.secondaryNumberPicker.setMaxValue((pickerValues != null ? pickerValues.length : 1) - 1);
            fragmentManualBinding.secondaryNumberPicker.setValue(TransformationUtilsKt.orZero(firstSectionValue));
            fragmentManualBinding.secondaryNumberPicker.setDisplayedValues(pickerValues);
            NumberPicker numberPicker = fragmentManualBinding.secondaryNumberPicker;
            Intrinsics.checkNotNullExpressionValue(numberPicker, "secondaryNumberPicker");
            applySecondaryPickerAvailability(numberPicker, pickerValues);
            fragmentManualBinding.secondaryNumberPicker.setOnValueChangedListener(numberPickerListener);
            fragmentManualBinding.sectionPicker.setVisibility(0);
            fragmentManualBinding.manualTitle.setVisibility(8);
        }
    }

    private final void showTooFarAwayButtons() {
        FragmentManualBinding fragmentManualBinding = this.binding;
        if (fragmentManualBinding != null) {
            fragmentManualBinding.cancelButton.setVisibility(0);
            fragmentManualBinding.confirmButton.setVisibility(0);
        }
    }

    private final void suppressNumberPickerChildAccessibility(NumberPicker picker) {
        int childCount = picker.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = picker.getChildAt(i);
            childAt.setImportantForAccessibility(4);
            childAt.setFocusable(false);
            childAt.setFocusableInTouchMode(false);
            r0.n0(childAt, new androidx.core.view.a() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.ManualFragment.suppressNumberPickerChildAccessibility.1
                public void onInitializeAccessibilityNodeInfo(View host, y4.j info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    info.h1(false);
                    info.B0(false);
                    info.r0(false);
                }
            });
        }
    }

    private final void updateSecondaryNumberPicker(final FragmentManualBinding binding, String[] array, int initValue) {
        NumberPicker numberPicker;
        if (binding != null && (numberPicker = binding.secondaryNumberPicker) != null) {
            applySecondaryPickerAvailability(numberPicker, array);
            numberPicker.setDisplayedValues(null);
            numberPicker.setMinValue(0);
            numberPicker.setMaxValue((array != null ? array.length : 1) - 1);
            numberPicker.setDisplayedValues(array);
            if (initValue == -1) {
                initValue = 0;
            }
            numberPicker.setValue(initValue);
            refreshNumberPickerAccessibility(numberPicker);
        }
        if (binding != null) {
            binding.sectionPicker.post(new Runnable() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.t
                @Override // java.lang.Runnable
                public final void run() {
                    ManualFragment.updateSecondaryNumberPicker$lambda$1$0(this.a, binding);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateSecondaryNumberPicker$lambda$1$0(ManualFragment manualFragment, FragmentManualBinding fragmentManualBinding) {
        NumberPicker numberPicker = fragmentManualBinding.primaryNumberPicker;
        Intrinsics.checkNotNullExpressionValue(numberPicker, "primaryNumberPicker");
        manualFragment.suppressNumberPickerChildAccessibility(numberPicker);
        NumberPicker numberPicker2 = fragmentManualBinding.secondaryNumberPicker;
        Intrinsics.checkNotNullExpressionValue(numberPicker2, "secondaryNumberPicker");
        manualFragment.suppressNumberPickerChildAccessibility(numberPicker2);
        manualFragment.applyPickerStepFocusOrder(manualFragment.pickerStepIncludeSecondary, manualFragment.pickerStepCopiesModel, manualFragment.pickerStepPrimaryTitleLabel, false);
    }

    private final void wireFocusOrderChain(List<? extends View> views) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : views) {
            if (((View) obj).getVisibility() == 0) {
                arrayList.add(obj);
            }
        }
        wireLinearFocusOrder(arrayList);
        if (arrayList.size() >= 2) {
            linkFocusOrder((View) CollectionsKt.last(arrayList), (View) CollectionsKt.first(arrayList));
        }
    }

    private final void wireGridStepTraversal() {
        FragmentManualBinding fragmentManualBinding = this.binding;
        if (fragmentManualBinding != null) {
            clearAllStepFocusOrder();
            fragmentManualBinding.recyclerViewGrid.suppressLayout(false);
            RecyclerView recyclerView = fragmentManualBinding.recyclerViewGrid;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerViewGrid");
            runWhenRecyclerViewHasChildren(recyclerView, new Function0() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.d
                public final Object invoke() {
                    return ManualFragment.wireGridStepTraversal$lambda$0$0(this.a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit wireGridStepTraversal$lambda$0$0(ManualFragment manualFragment) {
        manualFragment.applyGridStepFocusOrder();
        return Unit.INSTANCE;
    }

    private final void wireLinearFocusOrder(List<? extends View> views) {
        if (views.size() < 2) {
            return;
        }
        int size = views.size() - 1;
        int i = 0;
        while (i < size) {
            View view = views.get(i);
            i++;
            linkFocusOrder(view, views.get(i));
        }
    }

    private final void wirePickerStepFocusChain(PickerStepFocusChainContext context) {
        if (context.getOrderedViews().size() < 2) {
            return;
        }
        wireLinearFocusOrder(context.getOrderedViews());
        int i = 0;
        for (Object obj : context.getOrderedViews()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            View view = (View) obj;
            View view2 = (View) CollectionsKt.getOrNull(context.getOrderedViews(), i - 1);
            View view3 = (View) CollectionsKt.getOrNull(context.getOrderedViews(), i2);
            if (Intrinsics.areEqual(view, context.getBinding().sectionPickerSubtitle) || Intrinsics.areEqual(view, context.getBinding().primaryTitle) || Intrinsics.areEqual(view, context.getBinding().primarySubtitle) || Intrinsics.areEqual(view, context.getBinding().secondaryTitle)) {
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
                applyLabelTraversalDelegate((TextView) view, view2, view3);
            } else if (Intrinsics.areEqual(view, context.getBinding().primaryNumberPicker)) {
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.NumberPicker");
                NumberPicker numberPicker = (NumberPicker) view;
                prepareNumberPickerForFocusOrder(numberPicker);
                applyNumberPickerAccessibilityDelegate(new PickerAccessibilityContext(numberPicker, context.getPrimaryTitleLabel(), context.getParkListCopiesModel(), view2, view3));
            } else if (Intrinsics.areEqual(view, context.getBinding().secondaryNumberPicker)) {
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.NumberPicker");
                NumberPicker numberPicker2 = (NumberPicker) view;
                prepareNumberPickerForFocusOrder(numberPicker2);
                ParkListCopiesModel parkListCopiesModel = context.getParkListCopiesModel();
                applyNumberPickerAccessibilityDelegate(new PickerAccessibilityContext(numberPicker2, parkListCopiesModel != null ? parkListCopiesModel.getRowListTitle() : null, context.getParkListCopiesModel(), view2, view3));
            } else {
                applyTraversalDelegate(view, view2, view3);
            }
            i = i2;
        }
    }

    private final void wirePickerStepTraversal(final boolean includeSecondary, final ParkListCopiesModel parkListCopiesModel, final String primaryTitleLabel) {
        this.pickerStepIncludeSecondary = includeSecondary;
        this.pickerStepCopiesModel = parkListCopiesModel;
        this.pickerStepPrimaryTitleLabel = primaryTitleLabel;
        FragmentManualBinding fragmentManualBinding = this.binding;
        if (fragmentManualBinding != null) {
            clearAllStepFocusOrder();
            NumberPicker numberPicker = fragmentManualBinding.primaryNumberPicker;
            Intrinsics.checkNotNullExpressionValue(numberPicker, "primaryNumberPicker");
            runWhenPickersHaveChildren(numberPicker, fragmentManualBinding.secondaryNumberPicker, includeSecondary, new Function0() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.e
                public final Object invoke() {
                    return ManualFragment.wirePickerStepTraversal$lambda$0$0(this.a, includeSecondary, parkListCopiesModel, primaryTitleLabel);
                }
            });
        }
    }

    static /* synthetic */ void wirePickerStepTraversal$default(ManualFragment manualFragment, boolean z, ParkListCopiesModel parkListCopiesModel, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            parkListCopiesModel = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        manualFragment.wirePickerStepTraversal(z, parkListCopiesModel, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit wirePickerStepTraversal$lambda$0$0(ManualFragment manualFragment, boolean z, ParkListCopiesModel parkListCopiesModel, String str) {
        applyPickerStepFocusOrder$default(manualFragment, z, parkListCopiesModel, str, false, 8, null);
        return Unit.INSTANCE;
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void injectThis() {
        Object applicationContext = requireContext().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.transportation.car_finder_ui.di.CarFinderComponentProvider");
        CarFinderComponent carFinderComponent = ((CarFinderComponentProvider) applicationContext).getCarFinderComponent();
        this.carFinderComponent = carFinderComponent;
        if (carFinderComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("carFinderComponent");
            carFinderComponent = null;
        }
        carFinderComponent.inject(this);
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*com.disney.wdpro.commons.f*/.onCreate(savedInstanceState);
        loadObservers();
        ((CarFinderViewModel) getViewModel()).onCreateManualFragment();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentManualBinding fragmentManualBindingInflate = FragmentManualBinding.inflate(getLayoutInflater(), container, false);
        this.binding = fragmentManualBindingInflate;
        if (fragmentManualBindingInflate != null) {
            return fragmentManualBindingInflate.getRoot();
        }
        return null;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        if (getParentFragment() instanceof CarLocatorBottomSheetDialogFragment) {
            CarLocatorBottomSheetDialogFragment parentFragment = getParentFragment();
            this.bottomSheetDialogFragment = parentFragment instanceof CarLocatorBottomSheetDialogFragment ? parentFragment : null;
        }
        showBothPicker();
        hideSecondaryPicker();
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.util.ViewAccessibilityExtensions
    public /* bridge */ void setRoleDescription(@NotNull View view, @NotNull String str) {
        super.setRoleDescription(view, str);
    }

    public ManualFragment(boolean z) {
        this.farAwayMode = z;
        this.pickerChildSuppressLayoutListener = new View.OnLayoutChangeListener() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.u
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                ManualFragment.pickerChildSuppressLayoutListener$lambda$0(this.a, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        };
    }

    @NotNull
    /* JADX INFO: renamed from: getOrCreateViewModel, reason: merged with bridge method [inline-methods] */
    public CarFinderViewModel m100getOrCreateViewModel(@NotNull u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (CarFinderViewModel) new u1(rVarRequireActivity, factory).a(CarFinderViewModel.class);
    }

    public /* synthetic */ ManualFragment(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003JC\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006\""}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/manual/ManualFragment$PickerAccessibilityContext;", "", "picker", "Landroid/widget/NumberPicker;", "titleLabel", "", "parkListCopiesModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkListCopiesModel;", "traversalBefore", "Landroid/view/View;", "traversalAfter", "<init>", "(Landroid/widget/NumberPicker;Ljava/lang/String;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkListCopiesModel;Landroid/view/View;Landroid/view/View;)V", "getPicker", "()Landroid/widget/NumberPicker;", "getTitleLabel", "()Ljava/lang/String;", "getParkListCopiesModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkListCopiesModel;", "getTraversalBefore", "()Landroid/view/View;", "getTraversalAfter", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    private static final /* data */ class PickerAccessibilityContext {

        @Nullable
        private final ParkListCopiesModel parkListCopiesModel;

        @NotNull
        private final NumberPicker picker;

        @Nullable
        private final String titleLabel;

        @Nullable
        private final View traversalAfter;

        @Nullable
        private final View traversalBefore;

        public PickerAccessibilityContext(@NotNull NumberPicker numberPicker, @Nullable String str, @Nullable ParkListCopiesModel parkListCopiesModel, @Nullable View view, @Nullable View view2) {
            Intrinsics.checkNotNullParameter(numberPicker, "picker");
            this.picker = numberPicker;
            this.titleLabel = str;
            this.parkListCopiesModel = parkListCopiesModel;
            this.traversalBefore = view;
            this.traversalAfter = view2;
        }

        public static /* synthetic */ PickerAccessibilityContext copy$default(PickerAccessibilityContext pickerAccessibilityContext, NumberPicker numberPicker, String str, ParkListCopiesModel parkListCopiesModel, View view, View view2, int i, Object obj) {
            if ((i & 1) != 0) {
                numberPicker = pickerAccessibilityContext.picker;
            }
            if ((i & 2) != 0) {
                str = pickerAccessibilityContext.titleLabel;
            }
            if ((i & 4) != 0) {
                parkListCopiesModel = pickerAccessibilityContext.parkListCopiesModel;
            }
            if ((i & 8) != 0) {
                view = pickerAccessibilityContext.traversalBefore;
            }
            if ((i & 16) != 0) {
                view2 = pickerAccessibilityContext.traversalAfter;
            }
            View view3 = view2;
            ParkListCopiesModel parkListCopiesModel2 = parkListCopiesModel;
            return pickerAccessibilityContext.copy(numberPicker, str, parkListCopiesModel2, view, view3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NumberPicker getPicker() {
            return this.picker;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitleLabel() {
            return this.titleLabel;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ParkListCopiesModel getParkListCopiesModel() {
            return this.parkListCopiesModel;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final View getTraversalBefore() {
            return this.traversalBefore;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final View getTraversalAfter() {
            return this.traversalAfter;
        }

        @NotNull
        public final PickerAccessibilityContext copy(@NotNull NumberPicker picker, @Nullable String titleLabel, @Nullable ParkListCopiesModel parkListCopiesModel, @Nullable View traversalBefore, @Nullable View traversalAfter) {
            Intrinsics.checkNotNullParameter(picker, "picker");
            return new PickerAccessibilityContext(picker, titleLabel, parkListCopiesModel, traversalBefore, traversalAfter);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PickerAccessibilityContext)) {
                return false;
            }
            PickerAccessibilityContext pickerAccessibilityContext = (PickerAccessibilityContext) other;
            return Intrinsics.areEqual(this.picker, pickerAccessibilityContext.picker) && Intrinsics.areEqual(this.titleLabel, pickerAccessibilityContext.titleLabel) && Intrinsics.areEqual(this.parkListCopiesModel, pickerAccessibilityContext.parkListCopiesModel) && Intrinsics.areEqual(this.traversalBefore, pickerAccessibilityContext.traversalBefore) && Intrinsics.areEqual(this.traversalAfter, pickerAccessibilityContext.traversalAfter);
        }

        @Nullable
        public final ParkListCopiesModel getParkListCopiesModel() {
            return this.parkListCopiesModel;
        }

        @NotNull
        public final NumberPicker getPicker() {
            return this.picker;
        }

        @Nullable
        public final String getTitleLabel() {
            return this.titleLabel;
        }

        @Nullable
        public final View getTraversalAfter() {
            return this.traversalAfter;
        }

        @Nullable
        public final View getTraversalBefore() {
            return this.traversalBefore;
        }

        public int hashCode() {
            int iHashCode = this.picker.hashCode() * 31;
            String str = this.titleLabel;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            ParkListCopiesModel parkListCopiesModel = this.parkListCopiesModel;
            int iHashCode3 = (iHashCode2 + (parkListCopiesModel == null ? 0 : parkListCopiesModel.hashCode())) * 31;
            View view = this.traversalBefore;
            int iHashCode4 = (iHashCode3 + (view == null ? 0 : view.hashCode())) * 31;
            View view2 = this.traversalAfter;
            return iHashCode4 + (view2 != null ? view2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PickerAccessibilityContext(picker=" + this.picker + ", titleLabel=" + this.titleLabel + ", parkListCopiesModel=" + this.parkListCopiesModel + ", traversalBefore=" + this.traversalBefore + ", traversalAfter=" + this.traversalAfter + ")";
        }

        public /* synthetic */ PickerAccessibilityContext(NumberPicker numberPicker, String str, ParkListCopiesModel parkListCopiesModel, View view, View view2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(numberPicker, str, parkListCopiesModel, (i & 8) != 0 ? null : view, (i & 16) != 0 ? null : view2);
        }
    }
}

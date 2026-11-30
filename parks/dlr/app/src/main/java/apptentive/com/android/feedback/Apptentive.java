package apptentive.com.android.feedback;

import ab.e;
import android.app.Activity;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import apptentive.com.android.core.i;
import apptentive.com.android.core.p;
import apptentive.com.android.core.w;
import apptentive.com.android.feedback.engagement.Event;
import apptentive.com.android.feedback.model.EventNotification;
import apptentive.com.android.feedback.model.MessageCenterNotification;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import apptentive.com.android.feedback.platform.ApptentiveKitSDKState;
import apptentive.com.android.feedback.platform.DefaultStateMachine;
import apptentive.com.android.feedback.platform.DefaultStateMachineKt;
import apptentive.com.android.feedback.platform.SDKEvent;
import apptentive.com.android.feedback.platform.SDKState;
import apptentive.com.android.feedback.utils.EncryptionUtilsKt;
import apptentive.com.android.feedback.utils.SensitiveDataUtils;
import apptentive.com.android.feedback.utils.ThrottleUtils;
import bb.HttpNetworkResponse;
import bb.c;
import bb.m;
import bb.q;
import bb.r;
import cb.a;
import fb.d;
import fb.f;
import fb.g;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0086\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0004\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\u0003J+\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0011J>\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142%\b\u0002\u0010\u000f\u001a\u001f\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001d\u0010\u0003J>\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142%\b\u0002\u0010\u000f\u001a\u001f\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\u001e\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J=\u0010*\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00142\u0018\b\u0002\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010'2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010)H\u0007¢\u0006\u0004\b*\u0010+JE\u0010*\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00142\u0016\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010'2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0016H\u0002¢\u0006\u0004\b*\u0010-J\u0017\u0010/\u001a\u00020.2\u0006\u0010&\u001a\u00020\u0014H\u0007¢\u0006\u0004\b/\u00100J\u001d\u00105\u001a\u00020\u00062\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u001401H\u0001¢\u0006\u0004\b3\u00104J5\u00106\u001a\u00020\u00062\u0018\b\u0002\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010'2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010)H\u0007¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u000208H\u0007¢\u0006\u0004\b9\u0010:J\u000f\u00109\u001a\u00020.H\u0007¢\u0006\u0004\b9\u0010;J\u000f\u0010=\u001a\u00020<H\u0007¢\u0006\u0004\b=\u0010>J\u0019\u0010@\u001a\u00020\u00062\b\u0010?\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\b@\u0010AJ\u0019\u0010C\u001a\u00020\u00062\b\u0010B\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\bC\u0010AJ#\u0010C\u001a\u00020\u00062\b\u0010E\u001a\u0004\u0018\u00010D2\b\u0010F\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\bC\u0010GJ#\u0010C\u001a\u00020\u00062\b\u0010I\u001a\u0004\u0018\u00010H2\b\u0010F\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\bC\u0010JJ\u0019\u0010K\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\bK\u0010AJ\u0011\u0010L\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\bL\u0010MJ\u0019\u0010O\u001a\u00020\u00062\b\u0010N\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\bO\u0010AJ\u0011\u0010P\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\bP\u0010MJ#\u0010S\u001a\u00020\u00062\b\u0010Q\u001a\u0004\u0018\u00010\u00142\b\u0010R\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\bS\u0010TJ#\u0010S\u001a\u00020\u00062\b\u0010Q\u001a\u0004\u0018\u00010\u00142\b\u0010R\u001a\u0004\u0018\u00010UH\u0007¢\u0006\u0004\bS\u0010VJ#\u0010S\u001a\u00020\u00062\b\u0010Q\u001a\u0004\u0018\u00010\u00142\b\u0010R\u001a\u0004\u0018\u00010.H\u0007¢\u0006\u0004\bS\u0010WJ\u0019\u0010X\u001a\u00020\u00062\b\u0010Q\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\bX\u0010AJ\u0017\u0010Z\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020\u0014H\u0007¢\u0006\u0004\bZ\u0010AJ#\u0010[\u001a\u00020\u00062\b\u0010Q\u001a\u0004\u0018\u00010\u00142\b\u0010R\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\b[\u0010TJ#\u0010[\u001a\u00020\u00062\b\u0010Q\u001a\u0004\u0018\u00010\u00142\b\u0010R\u001a\u0004\u0018\u00010UH\u0007¢\u0006\u0004\b[\u0010VJ#\u0010[\u001a\u00020\u00062\b\u0010Q\u001a\u0004\u0018\u00010\u00142\b\u0010R\u001a\u0004\u0018\u00010.H\u0007¢\u0006\u0004\b[\u0010WJ\u0019\u0010\\\u001a\u00020\u00062\b\u0010Q\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\b\\\u0010AJ'\u0010_\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010]\u001a\u00020<2\u0006\u0010^\u001a\u00020\u0014H\u0007¢\u0006\u0004\b_\u0010`J\u0019\u0010c\u001a\u00020.2\b\u0010b\u001a\u0004\u0018\u00010aH\u0007¢\u0006\u0004\bc\u0010dJ%\u0010c\u001a\u00020.2\u0014\u0010e\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0018\u00010'H\u0007¢\u0006\u0004\bc\u0010fJ'\u0010h\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u000f\u001a\u00020g2\u0006\u0010b\u001a\u00020aH\u0007¢\u0006\u0004\bh\u0010iJ3\u0010h\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u000f\u001a\u00020g2\u0012\u0010e\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140'H\u0007¢\u0006\u0004\bh\u0010jJ\u001b\u0010k\u001a\u0004\u0018\u00010\u00142\b\u0010b\u001a\u0004\u0018\u00010aH\u0007¢\u0006\u0004\bk\u0010lJ\u001b\u0010m\u001a\u0004\u0018\u00010\u00142\b\u0010b\u001a\u0004\u0018\u00010aH\u0007¢\u0006\u0004\bm\u0010lJ\u001b\u0010k\u001a\u0004\u0018\u00010\u00142\b\u0010o\u001a\u0004\u0018\u00010nH\u0007¢\u0006\u0004\bk\u0010pJ\u001b\u0010m\u001a\u0004\u0018\u00010\u00142\b\u0010o\u001a\u0004\u0018\u00010nH\u0007¢\u0006\u0004\bm\u0010pJ'\u0010k\u001a\u0004\u0018\u00010\u00142\u0014\u0010e\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0018\u00010'H\u0007¢\u0006\u0004\bk\u0010qJ'\u0010m\u001a\u0004\u0018\u00010\u00142\u0014\u0010e\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0018\u00010'H\u0007¢\u0006\u0004\bm\u0010qJ\r\u0010r\u001a\u00020.¢\u0006\u0004\br\u0010;J\u0011\u0010s\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\bs\u0010tJD\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2%\b\u0002\u0010\u000f\u001a\u001f\u0012\u0013\u0012\u00110u¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0016¢\u0006\u0004\b\u0010\u0010vJ\r\u0010w\u001a\u00020.¢\u0006\u0004\bw\u0010;J>\u0010z\u001a\u00020\u00062%\b\u0002\u0010\u000f\u001a\u001f\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00162\u0006\u0010\u001a\u001a\u00020\u0017H\u0000¢\u0006\u0004\bx\u0010yJ\u0015\u0010}\u001a\u00020\u00062\u0006\u0010|\u001a\u00020{¢\u0006\u0004\b}\u0010~J\u0012\u0010\u0080\u0001\u001a\u00020\u007fH\u0007¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001c\u0010\u0083\u0001\u001a\u00020.2\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0005\b\u0083\u0001\u00100J\u0011\u0010\u0084\u0001\u001a\u00020\u0006H\u0007¢\u0006\u0005\b\u0084\u0001\u0010\u0003R\u001a\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\"\u0010\u0089\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001a\u0010\u008c\u0001\u001a\u00030\u008b\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001a\u0010\u008e\u0001\u001a\u00030\u008b\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008d\u0001R(\u0010\u0090\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010.0\u008f\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R)\u0010\u0095\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0094\u00010\u008f\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u0091\u0001\u001a\u0006\b\u0096\u0001\u0010\u0093\u0001R)\u0010\u0098\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0097\u00010\u008f\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0098\u0001\u0010\u0091\u0001\u001a\u0006\b\u0099\u0001\u0010\u0093\u0001R\u0017\u0010\u009a\u0001\u001a\u00020<8\u0006X\u0086T¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0017\u0010\u009c\u0001\u001a\u00020<8\u0006X\u0086T¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009b\u0001R\u0017\u0010\u009d\u0001\u001a\u00020<8\u0006X\u0086T¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009b\u0001R\u0017\u0010\u009e\u0001\u001a\u00020<8\u0006X\u0086T¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009b\u0001R\u0017\u0010\u009f\u0001\u001a\u00020<8\u0006X\u0086T¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u009b\u0001R\u001a\u0010¢\u0001\u001a\u00020.8F¢\u0006\u000e\u0012\u0005\b¡\u0001\u0010\u0003\u001a\u0005\b \u0001\u0010;R'\u0010§\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010.0£\u00018FX\u0087\u0004¢\u0006\u000f\u0012\u0005\b¦\u0001\u0010\u0003\u001a\u0006\b¤\u0001\u0010¥\u0001R(\u0010ª\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0094\u00010£\u00018FX\u0087\u0004¢\u0006\u000f\u0012\u0005\b©\u0001\u0010\u0003\u001a\u0006\b¨\u0001\u0010¥\u0001R(\u0010\u00ad\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0097\u00010£\u00018FX\u0087\u0004¢\u0006\u000f\u0012\u0005\b¬\u0001\u0010\u0003\u001a\u0006\b«\u0001\u0010¥\u0001¨\u0006®\u0001"}, d2 = {"Lapptentive/com/android/feedback/Apptentive;", "", "<init>", "()V", "Lapptentive/com/android/feedback/ApptentiveActivityInfo;", "apptentiveActivityInfo", "", "registerApptentiveActivityInfoCallback", "(Lapptentive/com/android/feedback/ApptentiveActivityInfo;)V", "unregisterApptentiveActivityInfoCallback", "Landroid/app/Application;", "application", "Lapptentive/com/android/feedback/ApptentiveConfiguration;", "configuration", "Lapptentive/com/android/feedback/RegisterCallback;", "callback", "register", "(Landroid/app/Application;Lapptentive/com/android/feedback/ApptentiveConfiguration;Lapptentive/com/android/feedback/RegisterCallback;)V", "_register", "rebootSDK", "", "jwtToken", "Lkotlin/Function1;", "Lapptentive/com/android/feedback/LoginResult;", "Lkotlin/ParameterName;", "name", "result", "login", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "logout", "updateToken", "checkSavedKeyAndSignature", "(Lapptentive/com/android/feedback/ApptentiveConfiguration;)V", "Landroid/content/Context;", "context", "Lbb/g;", "createHttpClient", "(Landroid/content/Context;)Lbb/g;", "eventName", "", "customData", "Lapptentive/com/android/feedback/EngagementCallback;", "engage", "(Ljava/lang/String;Ljava/util/Map;Lapptentive/com/android/feedback/EngagementCallback;)V", "Lapptentive/com/android/feedback/EngagementResult;", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V", "", "canShowInteraction", "(Ljava/lang/String;)Z", "", "events", "excludeEventsFromThrottling$apptentive_feedback_release", "(Ljava/util/List;)V", "excludeEventsFromThrottling", "showMessageCenter", "(Ljava/util/Map;Lapptentive/com/android/feedback/EngagementCallback;)V", "Lapptentive/com/android/feedback/BooleanCallback;", "canShowMessageCenter", "(Lapptentive/com/android/feedback/BooleanCallback;)V", "()Z", "", "getUnreadMessageCount", "()I", "text", "sendAttachmentText", "(Ljava/lang/String;)V", "uri", "sendAttachmentFile", "", "content", "mimeType", "([BLjava/lang/String;)V", "Ljava/io/InputStream;", "inputStream", "(Ljava/io/InputStream;Ljava/lang/String;)V", "setPersonName", "getPersonName", "()Ljava/lang/String;", "email", "setPersonEmail", "getPersonEmail", "key", "value", "addCustomPersonData", "(Ljava/lang/String;Ljava/lang/String;)V", "", "(Ljava/lang/String;Ljava/lang/Number;)V", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "removeCustomPersonData", "id", "setMParticleId", "addCustomDeviceData", "removeCustomDeviceData", "pushProvider", NotificationUtils.KEY_TOKEN, "setPushNotificationIntegration", "(Landroid/content/Context;ILjava/lang/String;)V", "Landroid/content/Intent;", "intent", "isApptentivePushNotification", "(Landroid/content/Intent;)Z", "data", "(Ljava/util/Map;)Z", "Lapptentive/com/android/feedback/PendingIntentCallback;", "buildPendingIntentFromPushNotification", "(Landroid/content/Context;Lapptentive/com/android/feedback/PendingIntentCallback;Landroid/content/Intent;)V", "(Landroid/content/Context;Lapptentive/com/android/feedback/PendingIntentCallback;Ljava/util/Map;)V", "getTitleFromApptentivePush", "(Landroid/content/Intent;)Ljava/lang/String;", "getBodyFromApptentivePush", "Landroid/os/Bundle;", "bundle", "(Landroid/os/Bundle;)Ljava/lang/String;", "(Ljava/util/Map;)Ljava/lang/String;", "isApptentiveActivityInfoCallbackRegistered", "getApptentiveActivityCallback", "()Lapptentive/com/android/feedback/ApptentiveActivityInfo;", "Lapptentive/com/android/feedback/RegisterResult;", "(Landroid/app/Application;Lapptentive/com/android/feedback/ApptentiveConfiguration;Lkotlin/jvm/functions/Function1;)V", "isRegistered", "executeCallbackInMainExecutor$apptentive_feedback_release", "(Lkotlin/jvm/functions/Function1;Lapptentive/com/android/feedback/LoginResult;)V", "executeCallbackInMainExecutor", "Lapptentive/com/android/feedback/AuthenticationFailedListener;", "listener", "setAuthenticationFailedListener", "(Lapptentive/com/android/feedback/AuthenticationFailedListener;)V", "Lapptentive/com/android/feedback/platform/SDKState;", "getCurrentState", "()Lapptentive/com/android/feedback/platform/SDKState;", "json", "setLocalManifest", "clearDependencies", "Lapptentive/com/android/feedback/ApptentiveClient;", "client", "Lapptentive/com/android/feedback/ApptentiveClient;", "Ljava/lang/ref/WeakReference;", "activityInfoCallback", "Ljava/lang/ref/WeakReference;", "Lab/e;", "stateExecutor", "Lab/e;", "mainExecutor", "Lapptentive/com/android/core/i;", "rebootSDKSubject", "Lapptentive/com/android/core/i;", "getRebootSDKSubject$apptentive_feedback_release", "()Lapptentive/com/android/core/i;", "Lapptentive/com/android/feedback/model/EventNotification;", "eventNotificationSubject", "getEventNotificationSubject$apptentive_feedback_release", "Lapptentive/com/android/feedback/model/MessageCenterNotification;", "messageCenterNotificationSubject", "getMessageCenterNotificationSubject$apptentive_feedback_release", "APPTENTIVE_NOTIFICATION_ID", "I", "PUSH_PROVIDER_APPTENTIVE", "PUSH_PROVIDER_PARSE", "PUSH_PROVIDER_URBAN_AIRSHIP", "PUSH_PROVIDER_AMAZON_AWS_SNS", "getRegistered", "getRegistered$annotations", "registered", "Lapptentive/com/android/core/q;", "getRebootSDKSubjectObservable", "()Lapptentive/com/android/core/q;", "getRebootSDKSubjectObservable$annotations", "rebootSDKSubjectObservable", "getEventNotificationObservable", "getEventNotificationObservable$annotations", "eventNotificationObservable", "getMessageCenterNotificationObservable", "getMessageCenterNotificationObservable$annotations", "messageCenterNotificationObservable", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class Apptentive {
    public static final int APPTENTIVE_NOTIFICATION_ID = 1056;

    @NotNull
    public static final Apptentive INSTANCE;
    public static final int PUSH_PROVIDER_AMAZON_AWS_SNS = 3;
    public static final int PUSH_PROVIDER_APPTENTIVE = 0;
    public static final int PUSH_PROVIDER_PARSE = 1;
    public static final int PUSH_PROVIDER_URBAN_AIRSHIP = 2;

    @Nullable
    private static WeakReference<ApptentiveActivityInfo> activityInfoCallback;

    @NotNull
    private static ApptentiveClient client;

    @NotNull
    private static final i<EventNotification> eventNotificationSubject;
    private static e mainExecutor;

    @NotNull
    private static final i<MessageCenterNotification> messageCenterNotificationSubject;

    @NotNull
    private static final i<Boolean> rebootSDKSubject;
    private static e stateExecutor;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SDKState.values().length];
            try {
                iArr[SDKState.LOGGED_IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SDKState.UNINITIALIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        Apptentive apptentive2 = new Apptentive();
        INSTANCE = apptentive2;
        client = ApptentiveClient.INSTANCE.getNULL();
        rebootSDKSubject = new i<>((Object) null);
        eventNotificationSubject = new i<>((Object) null);
        messageCenterNotificationSubject = new i<>(apptentive2.getRegistered() ? new MessageCenterNotification(false, 0, null, null, 15, null) : null);
    }

    private Apptentive() {
    }

    @JvmStatic
    public static final void addCustomDeviceData(@Nullable final String key, @Nullable final String value) {
        try {
            e eVar = stateExecutor;
            if (eVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateExecutor");
                eVar = null;
            }
            eVar.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive.addCustomDeviceData.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m1invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1invoke() {
                    if (key == null || value == null) {
                        return;
                    }
                    ApptentiveClient.DefaultImpls.updateDevice$default(Apptentive.client, new Pair(key, value), null, 2, null);
                }
            });
        } catch (Exception e) {
            d.e(g.a.g(), "Exception when adding String Device data with the key " + key, e);
        }
    }

    @JvmStatic
    public static final void addCustomPersonData(@Nullable final String key, @Nullable final String value) {
        try {
            e eVar = stateExecutor;
            if (eVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateExecutor");
                eVar = null;
            }
            eVar.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive.addCustomPersonData.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m4invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m4invoke() {
                    if (key == null || value == null) {
                        return;
                    }
                    ApptentiveClient.DefaultImpls.updatePerson$default(Apptentive.client, null, null, new Pair(key, value), null, 11, null);
                }
            });
        } catch (Exception e) {
            d.e(g.a.t(), "Exception while adding a String custom person data with a key " + key, e);
        }
    }

    @JvmStatic
    public static final void buildPendingIntentFromPushNotification(@NotNull final Context context, @NotNull final PendingIntentCallback callback, @NotNull final Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(intent, "intent");
        try {
            if (!INSTANCE.getRegistered()) {
                d.n(g.a.x(), "Apptentive is not registered. Cannot build Push Intent.");
                return;
            }
            e eVar = stateExecutor;
            if (eVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateExecutor");
                eVar = null;
            }
            eVar.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive.buildPendingIntentFromPushNotification.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m7invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m7invoke() {
                    NotificationUtils notificationUtils = NotificationUtils.INSTANCE;
                    String apptentivePushNotificationData = notificationUtils.getApptentivePushNotificationData(intent);
                    Context context2 = context;
                    ApptentiveClient apptentiveClient = Apptentive.client;
                    Intrinsics.checkNotNull(apptentiveClient, "null cannot be cast to non-null type apptentive.com.android.feedback.ApptentiveDefaultClient");
                    final PendingIntent pendingIntentGeneratePendingIntentFromApptentivePushData = notificationUtils.generatePendingIntentFromApptentivePushData(context2, (ApptentiveDefaultClient) apptentiveClient, apptentivePushNotificationData);
                    e eVar2 = Apptentive.mainExecutor;
                    if (eVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mainExecutor");
                        eVar2 = null;
                    }
                    final PendingIntentCallback pendingIntentCallback = callback;
                    eVar2.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive.buildPendingIntentFromPushNotification.1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m8invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m8invoke() {
                            pendingIntentCallback.onPendingIntent(pendingIntentGeneratePendingIntentFromApptentivePushData);
                        }
                    });
                }
            });
        } catch (Exception e) {
            d.e(g.a.x(), "Exception while building pending Intent from push notification", e);
        }
    }

    @JvmStatic
    public static final boolean canShowInteraction(@NotNull String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return client.canShowInteraction(Event.INSTANCE.local(eventName));
    }

    @JvmStatic
    public static final void canShowMessageCenter(@NotNull BooleanCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            callback.onFinish(Boolean.valueOf(canShowMessageCenter()));
        } catch (Exception e) {
            d.e(g.a.p(), "Exception while checking canShowMessageCenter", e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    private final void checkSavedKeyAndSignature(ApptentiveConfiguration configuration) throws p, NoSuchAlgorithmException {
        a sharedPrefDataStore = ApptentiveKitSDKState.INSTANCE.getSharedPrefDataStore();
        String str = null;
        String strB = sharedPrefDataStore.b("com.apptentive.sdk.registrationinfo", "apptentive_key_hash", null);
        String strB2 = sharedPrefDataStore.b("com.apptentive.sdk.registrationinfo", "apptentive_signature_hash", null);
        if ((strB == null || strB.length() == 0) && (strB2 == null || strB2.length() == 0)) {
            sharedPrefDataStore.i("com.apptentive.sdk.registrationinfo", "apptentive_key_hash", EncryptionUtilsKt.sha256(configuration.getApptentiveKey()));
            sharedPrefDataStore.i("com.apptentive.sdk.registrationinfo", "apptentive_signature_hash", EncryptionUtilsKt.sha256(configuration.getApptentiveSignature()));
            d.b(g.a.b(), "Saving current ApptentiveKey and ApptentiveSignature hash");
            return;
        }
        String strSha256 = EncryptionUtilsKt.sha256(configuration.getApptentiveKey());
        String strSha257 = EncryptionUtilsKt.sha256(configuration.getApptentiveSignature());
        if (!Intrinsics.areEqual(strSha256, strB) && !Intrinsics.areEqual(strSha257, strB2)) {
            str = "ApptentiveKey and ApptentiveSignature do not match saved ApptentiveKey and ApptentiveSignature";
        } else if (!Intrinsics.areEqual(strSha256, strB)) {
            str = "ApptentiveKey does not match saved ApptentiveKey";
        } else if (!Intrinsics.areEqual(strSha257, strB2)) {
            str = "ApptentiveSignature does not match saved ApptentiveSignature";
        }
        if (str != null) {
            d.n(g.a.b(), str);
        }
    }

    private final bb.g createHttpClient(Context context) {
        e eVar;
        m mVar = new m() { // from class: apptentive.com.android.feedback.Apptentive$createHttpClient$loggingInterceptor$1
            @Override // bb.m
            public void intercept(@NotNull q<?> request) {
                Intrinsics.checkNotNullParameter(request, "request");
                g gVar = g.a;
                d.b(gVar.r(), "--> " + request.getMethod() + ' ' + request.getUrl());
                f fVarR = gVar.r();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Headers:\n");
                sb2.append(SensitiveDataUtils.hideIfSanitized(request.getHeaders()));
                d.l(fVarR, sb2.toString());
                f fVarR2 = gVar.r();
                StringBuilder sb3 = new StringBuilder();
                sb3.append("Content-Type: ");
                r requestBody = request.getRequestBody();
                sb3.append(requestBody != null ? requestBody.getContentType() : null);
                d.l(fVarR2, sb3.toString());
                f fVarR3 = gVar.r();
                StringBuilder sb4 = new StringBuilder();
                sb4.append("Request Body: ");
                r requestBody2 = request.getRequestBody();
                sb4.append(SensitiveDataUtils.hideIfSanitized(requestBody2 != null ? requestBody2.b() : null));
                d.l(fVarR3, sb4.toString());
            }

            @Override // bb.m
            public void retry(@NotNull q<?> request, double delay) {
                Intrinsics.checkNotNullParameter(request, "request");
                d.b(g.a.r(), "Retrying request " + request.getMethod() + ' ' + request.getUrl() + " in " + w.b(delay, 0, 1, (Object) null) + " sec...");
            }

            @Override // bb.m
            public void intercept(@NotNull HttpNetworkResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                int statusCode = response.getStatusCode();
                String statusMessage = response.getStatusMessage();
                g gVar = g.a;
                d.b(gVar.r(), "<-- " + statusCode + ' ' + statusMessage + " (" + w.b(response.getDuration(), 0, 1, (Object) null) + " sec)");
                f fVarR = gVar.r();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Response Body: ");
                sb2.append(SensitiveDataUtils.hideIfSanitized(response.a()));
                d.l(fVarR, sb2.toString());
            }
        };
        bb.d dVar = new bb.d(context, 0.0d, 0.0d, 6, null);
        ab.f fVarC = ab.f.a.c(ab.f.b, "Network", (Integer) null, 2, (Object) null);
        e eVar2 = stateExecutor;
        if (eVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateExecutor");
            eVar = null;
        } else {
            eVar = eVar2;
        }
        return new c(dVar, fVarC, eVar, new bb.e(0, 0.0d, 3, null), null, mVar, 16, null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void engage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "eventName");
        engage$default(str, null, null, 6, null);
    }

    public static /* synthetic */ void engage$default(String str, Map map, EngagementCallback engagementCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        if ((i & 4) != 0) {
            engagementCallback = null;
        }
        engage(str, (Map<String, ? extends Object>) map, engagementCallback);
    }

    @JvmStatic
    public static final void excludeEventsFromThrottling$apptentive_feedback_release(@NotNull final List<String> events) {
        Intrinsics.checkNotNullParameter(events, "events");
        if (!INSTANCE.isRegistered()) {
            d.n(g.a.k(), "SDK is not registered");
            return;
        }
        try {
            e eVar = stateExecutor;
            if (eVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateExecutor");
                eVar = null;
            }
            eVar.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive$excludeEventsFromThrottling$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m14invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m14invoke() {
                    Apptentive.client.excludeEventsFromThrottling(events);
                }
            });
        } catch (Exception e) {
            d.e(g.a.k(), "Exception while excluding events from throttling", e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void executeCallbackInMainExecutor$apptentive_feedback_release$default(Apptentive apptentive2, Function1 function1, LoginResult loginResult, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = null;
        }
        apptentive2.executeCallbackInMainExecutor$apptentive_feedback_release(function1, loginResult);
    }

    @JvmStatic
    @Nullable
    public static final String getBodyFromApptentivePush(@Nullable Intent intent) {
        try {
            if (!INSTANCE.getRegistered() || intent == null) {
                return null;
            }
            return getBodyFromApptentivePush(intent.getExtras());
        } catch (Exception e) {
            d.e(g.a.x(), "Exception while getting body from Apptentive push", e);
            return null;
        }
    }

    @NotNull
    public static final apptentive.com.android.core.q<EventNotification> getEventNotificationObservable() {
        return eventNotificationSubject;
    }

    @JvmStatic
    public static /* synthetic */ void getEventNotificationObservable$annotations() {
    }

    @NotNull
    public static final apptentive.com.android.core.q<MessageCenterNotification> getMessageCenterNotificationObservable() {
        return messageCenterNotificationSubject;
    }

    @JvmStatic
    public static /* synthetic */ void getMessageCenterNotificationObservable$annotations() {
    }

    @JvmStatic
    @Nullable
    public static final String getPersonEmail() {
        try {
            if (INSTANCE.getRegistered()) {
                return client.getPersonEmail();
            }
            d.n(g.a.v(), "Apptentive not registered. Cannot get Person email.");
            return null;
        } catch (Exception e) {
            d.e(g.a.t(), "Exception while getting Person's email", e);
            return null;
        }
    }

    @JvmStatic
    @Nullable
    public static final String getPersonName() {
        try {
            if (DefaultStateMachine.INSTANCE.getState() == SDKState.LOGGED_OUT) {
                d.n(g.a.k(), "SDK is in logged out state. Please login to get person name");
                return null;
            }
            if (INSTANCE.getRegistered()) {
                return client.getPersonName();
            }
            d.n(g.a.v(), "Apptentive not registered. Cannot get Person name.");
            return null;
        } catch (Exception e) {
            d.e(g.a.t(), "Exception while getting Person's name", e);
            return null;
        }
    }

    @NotNull
    public static final apptentive.com.android.core.q<Boolean> getRebootSDKSubjectObservable() {
        return rebootSDKSubject;
    }

    @JvmStatic
    public static /* synthetic */ void getRebootSDKSubjectObservable$annotations() {
    }

    public static /* synthetic */ void getRegistered$annotations() {
    }

    @JvmStatic
    @Nullable
    public static final String getTitleFromApptentivePush(@Nullable Intent intent) {
        try {
            if (!INSTANCE.getRegistered() || intent == null) {
                return null;
            }
            return getTitleFromApptentivePush(intent.getExtras());
        } catch (Exception e) {
            d.e(g.a.x(), "Exception while getting title from Apptentive push", e);
            return null;
        }
    }

    @JvmStatic
    public static final int getUnreadMessageCount() {
        try {
            if (DefaultStateMachine.INSTANCE.getState() == SDKState.LOGGED_OUT) {
                d.n(g.a.k(), "SDK is in logged out state. Please login to get unread message count");
            } else {
                client.getUnreadMessageCount();
            }
            return client.getUnreadMessageCount();
        } catch (Exception e) {
            d.o(g.a.p(), "Exception while getting unread message count", e);
            return 0;
        }
    }

    @JvmStatic
    public static final boolean isApptentivePushNotification(@Nullable Intent intent) {
        try {
            return INSTANCE.getRegistered() && NotificationUtils.INSTANCE.getApptentivePushNotificationData(intent) != null;
        } catch (Exception e) {
            d.e(g.a.x(), "Exception while checking for Apptentive push notification intent", e);
            return false;
        }
    }

    @JvmStatic
    public static final synchronized void login(@NotNull final String jwtToken, @Nullable final Function1<? super LoginResult, Unit> callback) {
        try {
            Intrinsics.checkNotNullParameter(jwtToken, "jwtToken");
            int i = WhenMappings.$EnumSwitchMapping$0[DefaultStateMachine.INSTANCE.getState().ordinal()];
            if (i == 1) {
                d.n(g.a.k(), "The SDK is already logged in. Logout first to login again");
                INSTANCE.executeCallbackInMainExecutor$apptentive_feedback_release(callback, new LoginResult.Error("The SDK is already logged in. Logout first to login again"));
            } else if (i != 2) {
                try {
                    e eVar = stateExecutor;
                    if (eVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stateExecutor");
                        eVar = null;
                    }
                    eVar.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive.login.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m16invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m16invoke() {
                            Apptentive.client.login(jwtToken, callback);
                        }
                    });
                } catch (Exception e) {
                    d.e(g.a.k(), "Exception thrown in the SDK login", e);
                    INSTANCE.executeCallbackInMainExecutor$apptentive_feedback_release(callback, new LoginResult.Exception(e));
                }
            } else {
                d.n(g.a.k(), "The SDK is not initialized yet. Please register the SDK first");
                INSTANCE.executeCallbackInMainExecutor$apptentive_feedback_release(callback, new LoginResult.Error("The SDK is not initialized yet. Please register the SDK first"));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static /* synthetic */ void login$default(String str, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        login(str, function1);
    }

    @JvmStatic
    public static final synchronized void logout() {
        try {
            e eVar = null;
            if (DefaultStateMachine.INSTANCE.getState() != SDKState.LOGGED_IN) {
                d.e(g.a.k(), "The SDK is not logged in. Nothing to logout", new apptentive.com.android.core.g("The SDK is not logged in. Nothing to logout", (Throwable) null, 2, (DefaultConstructorMarker) null));
                return;
            }
            e eVar2 = stateExecutor;
            if (eVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateExecutor");
            } else {
                eVar = eVar2;
            }
            eVar.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive.logout.1
                public /* bridge */ /* synthetic */ Object invoke() {
                    m17invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m17invoke() {
                    Apptentive.client.logout();
                }
            });
        } catch (Exception e) {
            d.e(g.a.k(), "Exception thrown in the SDK logout", e);
        }
    }

    @JvmStatic
    public static final void rebootSDK(@NotNull Application application, @NotNull ApptentiveConfiguration configuration, @Nullable RegisterCallback callback) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        DefaultStateMachine.INSTANCE.reset();
        client = ApptentiveClient.INSTANCE.getNULL();
        register(application, configuration, callback);
    }

    public static /* synthetic */ void rebootSDK$default(Application application, ApptentiveConfiguration apptentiveConfiguration, RegisterCallback registerCallback, int i, Object obj) {
        if ((i & 4) != 0) {
            registerCallback = null;
        }
        rebootSDK(application, apptentiveConfiguration, registerCallback);
    }

    @JvmStatic
    @JvmOverloads
    @JvmName(name = "register")
    public static final void register(@NotNull Application application, @NotNull ApptentiveConfiguration apptentiveConfiguration) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(apptentiveConfiguration, "configuration");
        register$default(application, apptentiveConfiguration, null, 4, null);
    }

    public static /* synthetic */ void register$default(Application application, ApptentiveConfiguration apptentiveConfiguration, RegisterCallback registerCallback, int i, Object obj) {
        if ((i & 4) != 0) {
            registerCallback = null;
        }
        register(application, apptentiveConfiguration, registerCallback);
    }

    @JvmStatic
    public static final void registerApptentiveActivityInfoCallback(@NotNull ApptentiveActivityInfo apptentiveActivityInfo) {
        ApptentiveActivityInfo apptentiveActivityInfo2;
        Activity apptentiveActivityInfo3;
        Intrinsics.checkNotNullParameter(apptentiveActivityInfo, "apptentiveActivityInfo");
        if (INSTANCE.getRegistered()) {
            try {
                activityInfoCallback = new WeakReference<>(apptentiveActivityInfo);
                f fVarK = g.a.k();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Activity info callback for ");
                WeakReference<ApptentiveActivityInfo> weakReference = activityInfoCallback;
                sb2.append((weakReference == null || (apptentiveActivityInfo2 = weakReference.get()) == null || (apptentiveActivityInfo3 = apptentiveActivityInfo2.getApptentiveActivityInfo()) == null) ? null : apptentiveActivityInfo3.getLocalClassName());
                sb2.append(" registered");
                d.b(fVarK, sb2.toString());
            } catch (Exception e) {
                d.e(g.a.k(), "Exception thrown while registered activity info callback", e);
            }
        }
    }

    @JvmStatic
    public static final void removeCustomDeviceData(@Nullable final String key) {
        try {
            e eVar = stateExecutor;
            if (eVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateExecutor");
                eVar = null;
            }
            eVar.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive.removeCustomDeviceData.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m20invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m20invoke() {
                    if (key != null) {
                        ApptentiveClient.DefaultImpls.updateDevice$default(Apptentive.client, null, key, 1, null);
                    }
                }
            });
        } catch (Exception e) {
            d.e(g.a.g(), "Exception when removing Device data with the key " + key, e);
        }
    }

    @JvmStatic
    public static final void removeCustomPersonData(@Nullable final String key) {
        try {
            e eVar = stateExecutor;
            if (eVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateExecutor");
                eVar = null;
            }
            eVar.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive.removeCustomPersonData.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m21invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m21invoke() {
                    if (key != null) {
                        ApptentiveClient.DefaultImpls.updatePerson$default(Apptentive.client, null, null, null, key, 7, null);
                    }
                }
            });
        } catch (Exception e) {
            d.e(g.a.t(), "Exception when removing a custom person data with the key " + key, e);
        }
    }

    @JvmStatic
    public static final void sendAttachmentFile(@Nullable final String uri) {
        if (uri != null) {
            try {
                if (!StringsKt.isBlank(uri)) {
                    e eVar = stateExecutor;
                    if (eVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stateExecutor");
                        eVar = null;
                    }
                    eVar.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive.sendAttachmentFile.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m22invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m22invoke() {
                            if (DefaultStateMachine.INSTANCE.getState() == SDKState.LOGGED_OUT) {
                                d.n(g.a.k(), "SDK is in logged out state. Please login to send attachment file");
                            } else {
                                Apptentive.client.sendHiddenAttachmentFileUri(uri);
                            }
                        }
                    });
                    return;
                }
            } catch (Exception e) {
                d.e(g.a.p(), "Exception while trying to send attachment file to server", e);
                return;
            }
        }
        d.b(g.a.p(), "URI String was null or blank. URI: " + uri);
    }

    @JvmStatic
    public static final void sendAttachmentText(@Nullable final String text) {
        try {
            e eVar = stateExecutor;
            if (eVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateExecutor");
                eVar = null;
            }
            eVar.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive.sendAttachmentText.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m25invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m25invoke() {
                    Unit unit;
                    if (DefaultStateMachine.INSTANCE.getState() == SDKState.LOGGED_OUT) {
                        d.n(g.a.k(), "SDK is in logged out state. Please login to get unread message count");
                        return;
                    }
                    String str = text;
                    if (str != null) {
                        Apptentive.client.sendHiddenTextMessage(str);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        Apptentive apptentive2 = Apptentive.INSTANCE;
                        d.b(g.a.p(), "Attachment text was null");
                    }
                }
            });
        } catch (Exception e) {
            d.e(g.a.p(), "Exception sending text to server", e);
        }
    }

    @JvmStatic
    public static final void setMParticleId(@NotNull final String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        try {
            e eVar = stateExecutor;
            if (eVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateExecutor");
                eVar = null;
            }
            eVar.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive.setMParticleId.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m27invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m27invoke() {
                    Apptentive.client.updateMParticleID(id2);
                }
            });
        } catch (Exception e) {
            d.e(g.a.t(), "Exception setting MParticle ID", e);
        }
    }

    @JvmStatic
    public static final void setPersonEmail(@Nullable final String email) {
        try {
            e eVar = stateExecutor;
            if (eVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateExecutor");
                eVar = null;
            }
            eVar.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive.setPersonEmail.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m28invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m28invoke() {
                    String str = email;
                    if (str == null || StringsKt.isBlank(str)) {
                        d.b(g.a.w(), "Null or Empty/Blank strings are not supported for email");
                    } else {
                        ApptentiveClient.DefaultImpls.updatePerson$default(Apptentive.client, null, email, null, null, 13, null);
                    }
                }
            });
        } catch (Exception e) {
            d.e(g.a.t(), "Exception while setting Person's email", e);
        }
    }

    @JvmStatic
    public static final void setPersonName(@Nullable final String name) {
        try {
            e eVar = stateExecutor;
            if (eVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateExecutor");
                eVar = null;
            }
            eVar.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive.setPersonName.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m29invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m29invoke() {
                    if (DefaultStateMachine.INSTANCE.getState() == SDKState.LOGGED_OUT) {
                        d.n(g.a.k(), "SDK is in logged out state. Please login to set person name");
                        return;
                    }
                    String str = name;
                    if (str == null || StringsKt.isBlank(str)) {
                        d.b(g.a.w(), "Null or Empty/Blank strings are not supported for name");
                    } else {
                        ApptentiveClient.DefaultImpls.updatePerson$default(Apptentive.client, name, null, null, null, 14, null);
                    }
                }
            });
        } catch (Exception e) {
            d.e(g.a.t(), "Exception setting Person's name", e);
        }
    }

    @JvmStatic
    public static final void setPushNotificationIntegration(@NotNull final Context context, final int pushProvider, @NotNull final String token) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(token, NotificationUtils.KEY_TOKEN);
        if (DefaultStateMachineKt.isSDKLoading(DefaultStateMachine.INSTANCE)) {
            d.n(g.a.x(), "Apptentive is not initialized. Cannot set push notification integration.");
            return;
        }
        try {
            e eVar = stateExecutor;
            if (eVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateExecutor");
                eVar = null;
            }
            eVar.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive.setPushNotificationIntegration.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m30invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m30invoke() {
                    context.getSharedPreferences("APPTENTIVE", 0).edit().putInt("pushProvider", pushProvider).putString("pushToken", token).apply();
                    Apptentive.client.setPushIntegration(pushProvider, token);
                }
            });
        } catch (Exception e) {
            d.e(g.a.x(), " Exception while setting push notification integration", e);
        }
    }

    @JvmStatic
    @JvmOverloads
    public static final void showMessageCenter() {
        showMessageCenter$default(null, null, 3, null);
    }

    public static /* synthetic */ void showMessageCenter$default(Map map, EngagementCallback engagementCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            map = null;
        }
        if ((i & 2) != 0) {
            engagementCallback = null;
        }
        showMessageCenter(map, engagementCallback);
    }

    @JvmStatic
    public static final void unregisterApptentiveActivityInfoCallback() {
        ApptentiveActivityInfo apptentiveActivityInfo;
        Activity apptentiveActivityInfo2;
        if (INSTANCE.getRegistered()) {
            try {
                f fVarK = g.a.k();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Activity info callback for ");
                WeakReference<ApptentiveActivityInfo> weakReference = activityInfoCallback;
                sb2.append((weakReference == null || (apptentiveActivityInfo = weakReference.get()) == null || (apptentiveActivityInfo2 = apptentiveActivityInfo.getApptentiveActivityInfo()) == null) ? null : apptentiveActivityInfo2.getLocalClassName());
                sb2.append(" unregistered");
                d.b(fVarK, sb2.toString());
                activityInfoCallback = null;
            } catch (Exception unused) {
                d.d(g.a.k(), "Exception thrown while unregistering activity info callback");
            }
        }
    }

    @JvmStatic
    public static final synchronized void updateToken(@NotNull final String jwtToken, @Nullable final Function1<? super LoginResult, Unit> callback) {
        Intrinsics.checkNotNullParameter(jwtToken, "jwtToken");
        if (DefaultStateMachine.INSTANCE.getState() != SDKState.LOGGED_IN) {
            d.n(g.a.k(), "Need to login first to update token");
            if (callback != null) {
                callback.invoke(new LoginResult.Error("Need to login first to update token"));
            }
        } else {
            try {
                e eVar = stateExecutor;
                if (eVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stateExecutor");
                    eVar = null;
                }
                eVar.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive.updateToken.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m33invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m33invoke() {
                        Apptentive.client.updateToken(jwtToken, callback);
                    }
                });
            } catch (Exception e) {
                d.e(g.a.k(), "Exception thrown in the SDK udpate token", e);
                if (callback != null) {
                    callback.invoke(new LoginResult.Exception(e));
                }
            }
        }
    }

    public static /* synthetic */ void updateToken$default(String str, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        updateToken(str, function1);
    }

    public final void clearDependencies() {
        e eVar = stateExecutor;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateExecutor");
            eVar = null;
        }
        eVar.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive.clearDependencies.1
            public /* bridge */ /* synthetic */ Object invoke() {
                m11invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m11invoke() {
                Apptentive.client.clearDependencies();
            }
        });
    }

    public final void executeCallbackInMainExecutor$apptentive_feedback_release(@Nullable final Function1<? super LoginResult, Unit> callback, @NotNull final LoginResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        e eVar = mainExecutor;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainExecutor");
            eVar = null;
        }
        eVar.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive$executeCallbackInMainExecutor$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m15invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m15invoke() {
                Function1<LoginResult, Unit> function1 = callback;
                if (function1 != null) {
                    function1.invoke(result);
                }
            }
        });
    }

    @Nullable
    public final ApptentiveActivityInfo getApptentiveActivityCallback() {
        WeakReference<ApptentiveActivityInfo> weakReference = activityInfoCallback;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @NotNull
    public final SDKState getCurrentState() {
        return DefaultStateMachine.INSTANCE.getState();
    }

    @NotNull
    public final i<EventNotification> getEventNotificationSubject$apptentive_feedback_release() {
        return eventNotificationSubject;
    }

    @NotNull
    public final i<MessageCenterNotification> getMessageCenterNotificationSubject$apptentive_feedback_release() {
        return messageCenterNotificationSubject;
    }

    @NotNull
    public final i<Boolean> getRebootSDKSubject$apptentive_feedback_release() {
        return rebootSDKSubject;
    }

    public final synchronized boolean getRegistered() {
        return !Intrinsics.areEqual(client, ApptentiveClient.INSTANCE.getNULL());
    }

    public final boolean isApptentiveActivityInfoCallbackRegistered() {
        return activityInfoCallback != null;
    }

    public final boolean isRegistered() {
        return getRegistered();
    }

    public final void setAuthenticationFailedListener(@NotNull AuthenticationFailedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        try {
            client.setAuthenticationFailedListener(listener);
        } catch (Exception e) {
            d.f(g.a.c(), e, "Error in Apptentive.setUnreadMessagesListener()", new Object[0]);
        }
    }

    public final boolean setLocalManifest(@Nullable final String json) {
        if (json != null) {
            try {
                if (!StringsKt.isBlank(json)) {
                    e eVar = stateExecutor;
                    if (eVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stateExecutor");
                        eVar = null;
                    }
                    eVar.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive.setLocalManifest.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m26invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m26invoke() {
                            Apptentive.client.setLocalManifest(json);
                        }
                    });
                    return true;
                }
            } catch (Exception e) {
                d.e(g.a.c(), "Exception while setting local manifest as string", e);
                return false;
            }
        }
        d.b(g.a.c(), "json String was null or blank. URI: " + json);
        return false;
    }

    @JvmStatic
    @JvmOverloads
    public static final void engage(@NotNull String str, @Nullable Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(str, "eventName");
        engage$default(str, map, null, 4, null);
    }

    @JvmStatic
    @JvmOverloads
    @JvmName(name = "register")
    public static final synchronized void register(@NotNull Application application, @NotNull ApptentiveConfiguration configuration, @Nullable RegisterCallback callback) {
        try {
            Intrinsics.checkNotNullParameter(application, "application");
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            INSTANCE.register(application, configuration, callback != null ? new Apptentive$_register$callbackFunc$1(callback) : null);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void register$default(Apptentive apptentive2, Application application, ApptentiveConfiguration apptentiveConfiguration, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        apptentive2.register(application, apptentiveConfiguration, (Function1<? super RegisterResult, Unit>) function1);
    }

    @JvmStatic
    @JvmOverloads
    public static final void showMessageCenter(@Nullable Map<String, ? extends Object> map) {
        showMessageCenter$default(map, null, 2, null);
    }

    @JvmStatic
    public static final void addCustomDeviceData(@Nullable final String key, @Nullable final Number value) {
        try {
            e eVar = stateExecutor;
            if (eVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateExecutor");
                eVar = null;
            }
            eVar.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive.addCustomDeviceData.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m2invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m2invoke() {
                    if (key == null || value == null) {
                        return;
                    }
                    ApptentiveClient.DefaultImpls.updateDevice$default(Apptentive.client, new Pair(key, Double.valueOf(Double.parseDouble(value.toString()))), null, 2, null);
                }
            });
        } catch (Exception e) {
            d.e(g.a.g(), "Exception when adding Number Device data with the key " + key, e);
        }
    }

    @JvmStatic
    public static final void addCustomPersonData(@Nullable final String key, @Nullable final Number value) {
        try {
            e eVar = stateExecutor;
            if (eVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateExecutor");
                eVar = null;
            }
            eVar.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive.addCustomPersonData.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m5invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m5invoke() {
                    if (key == null || value == null) {
                        return;
                    }
                    ApptentiveClient.DefaultImpls.updatePerson$default(Apptentive.client, null, null, new Pair(key, Double.valueOf(Double.parseDouble(value.toString()))), null, 11, null);
                }
            });
        } catch (Exception e) {
            d.e(g.a.t(), "Exception while adding Number custom person data with the key " + key, e);
        }
    }

    @JvmStatic
    public static final boolean canShowMessageCenter() {
        return client.canShowMessageCenter();
    }

    @JvmStatic
    @JvmOverloads
    public static final void engage(@NotNull String eventName, @Nullable Map<String, ? extends Object> customData, @Nullable EngagementCallback callback) {
        Apptentive$engage$callbackFunc$1 apptentive$engage$callbackFunc$1;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (callback != null) {
            try {
                apptentive$engage$callbackFunc$1 = new Apptentive$engage$callbackFunc$1(callback);
            } catch (Exception e) {
                d.e(g.a.k(), "Exception when engage the event " + eventName, e);
                if (callback != null) {
                    callback.onComplete(new EngagementResult.Error("There was an exception when engaging the event " + eventName));
                    return;
                }
                return;
            }
        } else {
            apptentive$engage$callbackFunc$1 = null;
        }
        INSTANCE.engage(eventName, customData, apptentive$engage$callbackFunc$1);
    }

    @JvmStatic
    @JvmOverloads
    public static final void showMessageCenter(@Nullable final Map<String, ? extends Object> customData, @Nullable final EngagementCallback callback) {
        e eVar = null;
        final Function1<EngagementResult, Unit> function1 = callback != null ? new Function1<EngagementResult, Unit>() { // from class: apptentive.com.android.feedback.Apptentive$showMessageCenter$callbackWrapper$1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((EngagementResult) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull final EngagementResult engagementResult) {
                Intrinsics.checkNotNullParameter(engagementResult, "it");
                e eVar2 = Apptentive.mainExecutor;
                if (eVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mainExecutor");
                    eVar2 = null;
                }
                final EngagementCallback engagementCallback = callback;
                eVar2.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive$showMessageCenter$callbackWrapper$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m32invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m32invoke() {
                        engagementCallback.onComplete(engagementResult);
                    }
                });
            }
        } : null;
        DefaultStateMachine defaultStateMachine = DefaultStateMachine.INSTANCE;
        if (defaultStateMachine.getState() == SDKState.LOGGED_OUT) {
            d.n(g.a.k(), "SDK is in logged out state. Please login to show message center");
            if (function1 != null) {
                function1.invoke(new EngagementResult.Error("SDK is in logged out state. Please login to show message center"));
                return;
            }
            return;
        }
        if (INSTANCE.getRegistered() && defaultStateMachine.getState() != SDKState.ERROR) {
            e eVar2 = stateExecutor;
            if (eVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateExecutor");
            } else {
                eVar = eVar2;
            }
            eVar.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive.showMessageCenter.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m31invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m31invoke() {
                    try {
                        EngagementResult engagementResultShowMessageCenter = Apptentive.client.showMessageCenter(customData);
                        Function1<EngagementResult, Unit> function2 = function1;
                        if (function2 != null) {
                            function2.invoke(engagementResultShowMessageCenter);
                        }
                    } catch (Exception e) {
                        Function1<EngagementResult, Unit> function3 = function1;
                        if (function3 != null) {
                            function3.invoke(new EngagementResult.Exception(e));
                        }
                        d.e(g.a.p(), "Exception showing the message center", e);
                    }
                }
            });
            return;
        }
        d.n(g.a.k(), "SDK is not registered or have reached an error state");
        if (function1 != null) {
            function1.invoke(new EngagementResult.Error("SDK is not registered or have reached an error state"));
        }
    }

    @JvmStatic
    @Nullable
    public static final String getBodyFromApptentivePush(@Nullable Bundle bundle) {
        try {
            if (INSTANCE.getRegistered() && bundle != null) {
                if (bundle.containsKey(NotificationUtils.BODY_DEFAULT)) {
                    return bundle.getString(NotificationUtils.BODY_DEFAULT);
                }
                if (bundle.containsKey(NotificationUtils.PUSH_EXTRA_KEY_PARSE)) {
                    String string = bundle.getString(NotificationUtils.PUSH_EXTRA_KEY_PARSE);
                    if (string != null) {
                        try {
                            return new JSONObject(string).optString(NotificationUtils.BODY_PARSE);
                        } catch (JSONException e) {
                            d.e(g.a.x(), "Exception while parsing Push Notification", e);
                            return null;
                        }
                    }
                } else {
                    if (bundle.containsKey(NotificationUtils.PUSH_EXTRA_KEY_UA)) {
                        Bundle bundle2 = bundle.getBundle(NotificationUtils.PUSH_EXTRA_KEY_UA);
                        if (bundle2 == null) {
                            return null;
                        }
                        return bundle2.getString(NotificationUtils.BODY_UA);
                    }
                    if (bundle.containsKey(NotificationUtils.BODY_UA)) {
                        return bundle.getString(NotificationUtils.BODY_UA);
                    }
                }
                return null;
            }
            return null;
        } catch (Exception e2) {
            d.e(g.a.x(), "Exception while getting body from Apptentive push", e2);
        }
    }

    @JvmStatic
    @Nullable
    public static final String getTitleFromApptentivePush(@Nullable Bundle bundle) {
        Bundle bundle2;
        try {
            if (INSTANCE.getRegistered() && bundle != null) {
                if (bundle.containsKey(NotificationUtils.TITLE_DEFAULT)) {
                    return bundle.getString(NotificationUtils.TITLE_DEFAULT);
                }
                if (bundle.containsKey(NotificationUtils.PUSH_EXTRA_KEY_PARSE)) {
                    String string = bundle.getString(NotificationUtils.PUSH_EXTRA_KEY_PARSE);
                    if (string != null) {
                        try {
                            return new JSONObject(string).optString(NotificationUtils.TITLE_DEFAULT);
                        } catch (JSONException e) {
                            d.e(g.a.x(), "Error parsing intent data", e);
                            return null;
                        }
                    }
                } else {
                    if (!bundle.containsKey(NotificationUtils.PUSH_EXTRA_KEY_UA) || (bundle2 = bundle.getBundle(NotificationUtils.PUSH_EXTRA_KEY_UA)) == null) {
                        return null;
                    }
                    return bundle2.getString(NotificationUtils.TITLE_DEFAULT);
                }
                return null;
            }
            return null;
        } catch (Exception e2) {
            d.e(g.a.x(), "Exception while getting title from Apptentive push", e2);
        }
    }

    @JvmStatic
    public static final void addCustomDeviceData(@Nullable final String key, @Nullable final Boolean value) {
        try {
            e eVar = stateExecutor;
            if (eVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateExecutor");
                eVar = null;
            }
            eVar.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive.addCustomDeviceData.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m3invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m3invoke() {
                    if (key == null || value == null) {
                        return;
                    }
                    ApptentiveClient.DefaultImpls.updateDevice$default(Apptentive.client, new Pair(key, value), null, 2, null);
                }
            });
        } catch (Exception e) {
            d.e(g.a.g(), "Exception when adding Boolean Device data with the key " + key, e);
        }
    }

    @JvmStatic
    public static final void addCustomPersonData(@Nullable final String key, @Nullable final Boolean value) {
        try {
            e eVar = stateExecutor;
            if (eVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateExecutor");
                eVar = null;
            }
            eVar.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive.addCustomPersonData.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m6invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m6invoke() {
                    if (key == null || value == null) {
                        return;
                    }
                    ApptentiveClient.DefaultImpls.updatePerson$default(Apptentive.client, null, null, new Pair(key, value), null, 11, null);
                }
            });
        } catch (Exception e) {
            d.e(g.a.t(), "Exception while adding Boolean custom person data with the key " + key, e);
        }
    }

    @JvmStatic
    public static final void buildPendingIntentFromPushNotification(@NotNull final Context context, @NotNull final PendingIntentCallback callback, @NotNull final Map<String, String> data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            if (INSTANCE.getRegistered()) {
                e eVar = stateExecutor;
                if (eVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stateExecutor");
                    eVar = null;
                }
                eVar.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive.buildPendingIntentFromPushNotification.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m9invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m9invoke() {
                        NotificationUtils notificationUtils = NotificationUtils.INSTANCE;
                        String apptentivePushNotificationData = notificationUtils.getApptentivePushNotificationData(data);
                        Context context2 = context;
                        ApptentiveClient apptentiveClient = Apptentive.client;
                        Intrinsics.checkNotNull(apptentiveClient, "null cannot be cast to non-null type apptentive.com.android.feedback.ApptentiveDefaultClient");
                        final PendingIntent pendingIntentGeneratePendingIntentFromApptentivePushData = notificationUtils.generatePendingIntentFromApptentivePushData(context2, (ApptentiveDefaultClient) apptentiveClient, apptentivePushNotificationData);
                        e eVar2 = Apptentive.mainExecutor;
                        if (eVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mainExecutor");
                            eVar2 = null;
                        }
                        final PendingIntentCallback pendingIntentCallback = callback;
                        eVar2.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive.buildPendingIntentFromPushNotification.2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m10invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m10invoke() {
                                pendingIntentCallback.onPendingIntent(pendingIntentGeneratePendingIntentFromApptentivePushData);
                            }
                        });
                    }
                });
                return;
            }
            d.n(g.a.x(), "Apptentive is not registered. Cannot build Push Intent.");
        } catch (Exception e) {
            d.e(g.a.x(), "Exception while building pending intent from push notification", e);
        }
    }

    @JvmStatic
    public static final boolean isApptentivePushNotification(@Nullable Map<String, String> data) {
        try {
            return INSTANCE.getRegistered() && NotificationUtils.INSTANCE.getApptentivePushNotificationData(data) != null;
        } catch (Exception e) {
            d.e(g.a.x(), "Exception while checking for Apptentive push notification data", e);
            return false;
        }
    }

    @JvmStatic
    public static final void sendAttachmentFile(@Nullable final byte[] content, @Nullable final String mimeType) {
        try {
            if (content != null && mimeType != null) {
                e eVar = stateExecutor;
                if (eVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stateExecutor");
                    eVar = null;
                }
                eVar.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive.sendAttachmentFile.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m23invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m23invoke() {
                        if (DefaultStateMachine.INSTANCE.getState() == SDKState.LOGGED_OUT) {
                            d.n(g.a.k(), "SDK is in logged out state. Please login to send attachment file");
                        } else {
                            Apptentive.client.sendHiddenAttachmentFileBytes(content, mimeType);
                        }
                    }
                });
                return;
            }
            d.b(g.a.p(), "Content and Mime Type cannot be null. Content: " + content + ", mimeType: " + mimeType);
        } catch (Exception e) {
            d.e(g.a.p(), "Exception while trying to send attachment file", e);
        }
    }

    public final synchronized void register(@NotNull final Application application, @NotNull ApptentiveConfiguration configuration, @Nullable final Function1<? super RegisterResult, Unit> callback) {
        try {
            Intrinsics.checkNotNullParameter(application, "application");
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            if (getRegistered()) {
                d.n(g.a.C(), "Apptentive SDK already registered");
                if (callback != null) {
                    callback.invoke(new RegisterResult.Failure("Apptentive SDK already registered", -1));
                }
            } else {
                DefaultStateMachine.INSTANCE.onEvent(SDKEvent.RegisterSDK.INSTANCE);
                try {
                    ApptentiveKitSDKState apptentiveKitSDKState = ApptentiveKitSDKState.INSTANCE;
                    Context applicationContext = application.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "application.applicationContext");
                    apptentiveKitSDKState.initialize(applicationContext, configuration);
                    checkSavedKeyAndSignature(configuration);
                    apptentiveKitSDKState.getSharedPrefDataStore().d("com.apptentive.sdk.hostapptheme", "host_app_theme_key", configuration.getShouldInheritAppTheme());
                    apptentiveKitSDKState.getSharedPrefDataStore().i("com.apptentive.sdk.customstoreurl", "custom_store_url_key", configuration.getCustomAppStoreURL());
                    d.a.k(configuration.getLogLevel());
                    SensitiveDataUtils.INSTANCE.setShouldSanitizeLogMessages$apptentive_feedback_release(configuration.getShouldSanitizeLogMessages());
                    ThrottleUtils throttleUtils = ThrottleUtils.INSTANCE;
                    throttleUtils.setRatingThrottleLength$apptentive_feedback_release(Long.valueOf(configuration.getRatingInteractionThrottleLength()));
                    throttleUtils.setInteractionCountLimit$apptentive_feedback_release(configuration.getPerSessionInteractionLimit());
                    g gVar = g.a;
                    d.h(gVar.C(), "Registering Apptentive Android SDK 7.0.0");
                    d.l(gVar.C(), "ApptentiveKey: " + SensitiveDataUtils.hideIfSanitized(configuration.getApptentiveKey()) + " ApptentiveSignature: " + SensitiveDataUtils.hideIfSanitized(configuration.getApptentiveSignature()));
                    ab.f.a aVar = ab.f.b;
                    stateExecutor = aVar.d("SDK Queue");
                    mainExecutor = aVar.f();
                    e eVar = null;
                    final Function1<RegisterResult, Unit> function1 = callback != null ? new Function1<RegisterResult, Unit>() { // from class: apptentive.com.android.feedback.Apptentive$register$callbackWrapper$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((RegisterResult) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(@NotNull final RegisterResult registerResult) {
                            Intrinsics.checkNotNullParameter(registerResult, "it");
                            e eVar2 = Apptentive.mainExecutor;
                            if (eVar2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mainExecutor");
                                eVar2 = null;
                            }
                            final Function1<RegisterResult, Unit> function2 = callback;
                            eVar2.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive$register$callbackWrapper$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m19invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m19invoke() {
                                    function2.invoke(registerResult);
                                }
                            });
                        }
                    } : null;
                    Context applicationContext2 = application.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext2, "application.applicationContext");
                    bb.g gVarCreateHttpClient = createHttpClient(applicationContext2);
                    e eVar2 = stateExecutor;
                    if (eVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stateExecutor");
                        eVar2 = null;
                    }
                    e eVar3 = mainExecutor;
                    if (eVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mainExecutor");
                        eVar3 = null;
                    }
                    final ApptentiveDefaultClient apptentiveDefaultClient = new ApptentiveDefaultClient(configuration, gVarCreateHttpClient, new ab.g(eVar2, eVar3));
                    e eVar4 = stateExecutor;
                    if (eVar4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stateExecutor");
                    } else {
                        eVar = eVar4;
                    }
                    eVar.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive$register$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
                        public /* bridge */ /* synthetic */ Object invoke() throws p {
                            m18invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m18invoke() throws p {
                            ApptentiveDefaultClient apptentiveDefaultClient2 = apptentiveDefaultClient;
                            Context applicationContext3 = application.getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext3, "application.applicationContext");
                            apptentiveDefaultClient2.initialize$apptentive_feedback_release(applicationContext3);
                            ApptentiveDefaultClient apptentiveDefaultClient3 = apptentiveDefaultClient;
                            Context applicationContext4 = application.getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext4, "application.applicationContext");
                            apptentiveDefaultClient3.start$apptentive_feedback_release(applicationContext4, function1);
                        }
                    });
                    client = apptentiveDefaultClient;
                } catch (Exception e) {
                    d.e(g.a.k(), "Exception thrown in the SDK registration", e);
                    DefaultStateMachine.INSTANCE.onEvent(SDKEvent.Error.INSTANCE);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void engage(final String eventName, final Map<String, ? extends Object> customData, final Function1<? super EngagementResult, Unit> callback) {
        e eVar = null;
        final Function1<EngagementResult, Unit> function1 = callback != null ? new Function1<EngagementResult, Unit>() { // from class: apptentive.com.android.feedback.Apptentive$engage$callbackWrapper$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((EngagementResult) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull final EngagementResult engagementResult) {
                Intrinsics.checkNotNullParameter(engagementResult, "it");
                e eVar2 = Apptentive.mainExecutor;
                if (eVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mainExecutor");
                    eVar2 = null;
                }
                final Function1<EngagementResult, Unit> function2 = callback;
                eVar2.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive$engage$callbackWrapper$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m13invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m13invoke() {
                        function2.invoke(engagementResult);
                    }
                });
            }
        } : null;
        if (DefaultStateMachine.INSTANCE.getState() == SDKState.LOGGED_OUT) {
            d.n(g.a.k(), "SDK is in logged out state. Please login to engage an event");
            if (function1 != null) {
                function1.invoke(new EngagementResult.Error("SDK is in logged out state. Please login to engage an event"));
                return;
            }
            return;
        }
        e eVar2 = stateExecutor;
        if (eVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateExecutor");
        } else {
            eVar = eVar2;
        }
        eVar.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive.engage.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m12invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m12invoke() {
                try {
                    EngagementResult engagementResultEngage = Apptentive.client.engage(Event.INSTANCE.local(eventName), customData);
                    Function1<EngagementResult, Unit> function2 = function1;
                    if (function2 != null) {
                        function2.invoke(engagementResultEngage);
                    }
                } catch (Exception e) {
                    Function1<EngagementResult, Unit> function3 = function1;
                    if (function3 != null) {
                        function3.invoke(new EngagementResult.Exception(e));
                    }
                }
            }
        });
    }

    @JvmStatic
    public static final void sendAttachmentFile(@Nullable final InputStream inputStream, @Nullable final String mimeType) {
        try {
            if (inputStream != null && mimeType != null) {
                e eVar = stateExecutor;
                if (eVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stateExecutor");
                    eVar = null;
                }
                eVar.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.Apptentive.sendAttachmentFile.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m24invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m24invoke() {
                        if (DefaultStateMachine.INSTANCE.getState() == SDKState.LOGGED_OUT) {
                            d.n(g.a.k(), "SDK is in logged out state. Please login to send attachment file");
                        } else {
                            Apptentive.client.sendHiddenAttachmentFileStream(inputStream, mimeType);
                        }
                    }
                });
                return;
            }
            d.b(g.a.p(), "InputStream and Mime Type cannot be null\ninputStream: " + inputStream + ", mimeType: " + mimeType);
        } catch (Exception e) {
            d.e(g.a.p(), "Exception while trying to send attachment file", e);
        }
    }

    @JvmStatic
    @Nullable
    public static final String getTitleFromApptentivePush(@Nullable Map<String, String> data) {
        try {
            if (INSTANCE.getRegistered() && data != null) {
                return data.get(NotificationUtils.TITLE_DEFAULT);
            }
            return null;
        } catch (Exception e) {
            d.e(g.a.x(), "Exception while getting title from Apptentive push", e);
            return null;
        }
    }

    @JvmStatic
    @Nullable
    public static final String getBodyFromApptentivePush(@Nullable Map<String, String> data) {
        try {
            if (INSTANCE.getRegistered() && data != null) {
                return data.get(NotificationUtils.BODY_DEFAULT);
            }
            return null;
        } catch (Exception e) {
            d.e(g.a.x(), "Exception while getting body from Apptentive push", e);
            return null;
        }
    }
}

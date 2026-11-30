package com.disney.wdpro.dine.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.telephony.PhoneNumberUtils;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.dine.mvvm.common.model.StringExtensionsKt;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.support.input.DisneyEditText;
import com.disney.wdpro.support.util.e0;
import com.disney.wdpro.support.util.u;
import com.google.common.base.y;
import h70.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.Regex;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\r\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\bG\b\u0016\u0018\u0000 í\u00012\u00020\u0001:\u0006î\u0001ï\u0001í\u0001B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0011J\u000f\u0010\u0019\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\u001cJ\u0017\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u000fH\u0002¢\u0006\u0004\b)\u0010\u0011J\u000f\u0010*\u001a\u00020\fH\u0002¢\u0006\u0004\b*\u0010\u001cJ\u0013\u0010,\u001a\u00020\f*\u00020+H\u0002¢\u0006\u0004\b,\u0010-J\u0013\u0010.\u001a\u00020\f*\u00020+H\u0002¢\u0006\u0004\b.\u0010-J\u0013\u0010/\u001a\u00020\f*\u00020+H\u0002¢\u0006\u0004\b/\u0010-J\u0013\u00100\u001a\u00020\f*\u00020+H\u0002¢\u0006\u0004\b0\u0010-J\u001b\u00103\u001a\u00020\f*\u00020+2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J\u0013\u00105\u001a\u00020\f*\u00020+H\u0002¢\u0006\u0004\b5\u0010-J\u0013\u00106\u001a\u00020\f*\u00020+H\u0002¢\u0006\u0004\b6\u0010-J\u000f\u00107\u001a\u00020\fH\u0014¢\u0006\u0004\b7\u0010\u001cJ\u000f\u00108\u001a\u00020\fH\u0014¢\u0006\u0004\b8\u0010\u001cJ\u0017\u0010;\u001a\u00020\f2\u0006\u0010:\u001a\u000209H\u0004¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\f¢\u0006\u0004\b=\u0010\u001cJ\r\u0010>\u001a\u000209¢\u0006\u0004\b>\u0010?J\u0015\u0010B\u001a\u00020\f2\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bB\u0010CJ\u0019\u0010G\u001a\u00020\f2\n\u0010F\u001a\u00020D\"\u00020E¢\u0006\u0004\bG\u0010HJ\u0017\u0010G\u001a\u00020\f2\b\u0010J\u001a\u0004\u0018\u00010I¢\u0006\u0004\bG\u0010KJ\r\u0010L\u001a\u00020\f¢\u0006\u0004\bL\u0010\u001cJ\r\u0010M\u001a\u00020\f¢\u0006\u0004\bM\u0010\u001cJ\u0015\u0010O\u001a\u00020\f2\u0006\u0010N\u001a\u000209¢\u0006\u0004\bO\u0010<J\r\u0010P\u001a\u00020\f¢\u0006\u0004\bP\u0010\u001cJ\u000f\u0010Q\u001a\u00020\fH\u0016¢\u0006\u0004\bQ\u0010\u001cJ\r\u0010R\u001a\u00020\f¢\u0006\u0004\bR\u0010\u001cJ\r\u0010S\u001a\u00020\f¢\u0006\u0004\bS\u0010\u001cJ\r\u0010T\u001a\u00020\f¢\u0006\u0004\bT\u0010\u001cJ\r\u0010U\u001a\u00020\f¢\u0006\u0004\bU\u0010\u001cJ\u0017\u0010W\u001a\u00020\f2\u0006\u0010V\u001a\u000209H\u0004¢\u0006\u0004\bW\u0010<J\r\u0010X\u001a\u000209¢\u0006\u0004\bX\u0010?J\r\u0010Y\u001a\u000209¢\u0006\u0004\bY\u0010?J\u0015\u0010Z\u001a\u00020\f2\u0006\u0010Y\u001a\u000209¢\u0006\u0004\bZ\u0010<J\u0013\u0010\\\u001a\b\u0012\u0004\u0012\u00020@0[¢\u0006\u0004\b\\\u0010]J\u001b\u0010`\u001a\u00020\f2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020@0^¢\u0006\u0004\b`\u0010aJ\u000f\u0010b\u001a\u0004\u0018\u000101¢\u0006\u0004\bb\u0010cJ\u0017\u0010e\u001a\u00020\f2\b\u0010d\u001a\u0004\u0018\u000101¢\u0006\u0004\be\u0010fJ\r\u0010g\u001a\u00020\f¢\u0006\u0004\bg\u0010\u001cJ\u0017\u0010i\u001a\u00020\f2\b\u0010h\u001a\u0004\u0018\u000101¢\u0006\u0004\bi\u0010fJ\u0017\u0010k\u001a\u00020\f2\u0006\u0010j\u001a\u000209H\u0016¢\u0006\u0004\bk\u0010<J\r\u0010l\u001a\u00020\f¢\u0006\u0004\bl\u0010\u001cJ\u000f\u0010m\u001a\u000209H\u0016¢\u0006\u0004\bm\u0010?J\u0017\u0010o\u001a\u00020\f2\b\u0010n\u001a\u0004\u0018\u000101¢\u0006\u0004\bo\u0010fJ\r\u0010p\u001a\u000201¢\u0006\u0004\bp\u0010cJ\u0019\u0010r\u001a\u00020\f2\b\u0010q\u001a\u0004\u0018\u00010+H\u0014¢\u0006\u0004\br\u0010-J\u0019\u0010s\u001a\u00020\f2\b\u0010q\u001a\u0004\u0018\u00010+H\u0014¢\u0006\u0004\bs\u0010-J\u0019\u0010t\u001a\u00020\f2\b\u0010q\u001a\u0004\u0018\u00010+H\u0014¢\u0006\u0004\bt\u0010-J\u0019\u0010u\u001a\u00020\f2\b\u0010q\u001a\u0004\u0018\u00010+H\u0014¢\u0006\u0004\bu\u0010-J\u0015\u0010w\u001a\u00020\f2\u0006\u0010v\u001a\u000209¢\u0006\u0004\bw\u0010<J\r\u0010x\u001a\u000209¢\u0006\u0004\bx\u0010?J\u0015\u0010{\u001a\u00020\f2\u0006\u0010z\u001a\u00020y¢\u0006\u0004\b{\u0010|J\r\u0010}\u001a\u00020\f¢\u0006\u0004\b}\u0010\u001cJ\u0017\u0010\u007f\u001a\u00020\f2\u0006\u0010~\u001a\u000209H\u0016¢\u0006\u0004\b\u007f\u0010<J\u001a\u0010\u0081\u0001\u001a\u00020\f2\t\u0010\u0080\u0001\u001a\u0004\u0018\u000101¢\u0006\u0005\b\u0081\u0001\u0010fJ\u0018\u0010\u0083\u0001\u001a\u00020\f2\u0007\u0010\u0082\u0001\u001a\u00020\t¢\u0006\u0005\b\u0083\u0001\u0010 J\u001c\u0010\u0083\u0001\u001a\u00020\f2\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u0001¢\u0006\u0006\b\u0083\u0001\u0010\u0086\u0001J\u0017\u0010\u0087\u0001\u001a\u00020\f2\u0006\u0010j\u001a\u000209¢\u0006\u0005\b\u0087\u0001\u0010<J\u0017\u0010\u0088\u0001\u001a\u00020\f2\u0006\u0010j\u001a\u000209¢\u0006\u0005\b\u0088\u0001\u0010<J\u0018\u0010\u008a\u0001\u001a\u00020\f2\u0007\u0010\u0089\u0001\u001a\u00020\t¢\u0006\u0005\b\u008a\u0001\u0010 J\u0018\u0010\u008b\u0001\u001a\u00020\f2\u0007\u0010\u0089\u0001\u001a\u00020\t¢\u0006\u0005\b\u008b\u0001\u0010 J\u0018\u0010\u008d\u0001\u001a\u00020\f2\u0007\u0010\u008c\u0001\u001a\u00020\t¢\u0006\u0005\b\u008d\u0001\u0010 J&\u0010\u008d\u0001\u001a\u00020\f2\t\b\u0001\u0010\u008c\u0001\u001a\u00020\t2\t\b\u0001\u0010\u008e\u0001\u001a\u00020\t¢\u0006\u0006\b\u008d\u0001\u0010\u008f\u0001J\u0018\u0010\u0090\u0001\u001a\u00020\f2\u0007\u0010\u008c\u0001\u001a\u00020\t¢\u0006\u0005\b\u0090\u0001\u0010 J&\u0010\u0090\u0001\u001a\u00020\f2\t\b\u0001\u0010\u008c\u0001\u001a\u00020\t2\t\b\u0001\u0010\u008e\u0001\u001a\u00020\t¢\u0006\u0006\b\u0090\u0001\u0010\u008f\u0001J\u001c\u0010\u0093\u0001\u001a\u00020\f2\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0091\u0001¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u0018\u0010\u0096\u0001\u001a\u00020\f2\u0007\u0010\u0095\u0001\u001a\u00020\t¢\u0006\u0005\b\u0096\u0001\u0010 J\u000f\u0010\u0097\u0001\u001a\u000201¢\u0006\u0005\b\u0097\u0001\u0010cJ\u0012\u0010\u0098\u0001\u001a\u00020\tH\u0014¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u0011\u0010\u009a\u0001\u001a\u000201H\u0014¢\u0006\u0005\b\u009a\u0001\u0010cR(\u0010\u009b\u0001\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u0099\u0001\"\u0005\b\u009e\u0001\u0010 R(\u0010\u009f\u0001\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u009f\u0001\u0010\u009c\u0001\u001a\u0006\b \u0001\u0010\u0099\u0001\"\u0005\b¡\u0001\u0010 R)\u0010¢\u0001\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0005\b¤\u0001\u0010c\"\u0005\b¥\u0001\u0010fR'\u0010¦\u0001\u001a\u0002098\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0005\b¦\u0001\u0010?\"\u0005\b¨\u0001\u0010<R,\u0010ª\u0001\u001a\u0005\u0018\u00010©\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bª\u0001\u0010«\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\"\u0006\b®\u0001\u0010¯\u0001R(\u0010°\u0001\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b°\u0001\u0010\u009c\u0001\u001a\u0006\b±\u0001\u0010\u0099\u0001\"\u0005\b²\u0001\u0010 R'\u0010³\u0001\u001a\u0002098\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b³\u0001\u0010§\u0001\u001a\u0005\b³\u0001\u0010?\"\u0005\b´\u0001\u0010<R'\u0010µ\u0001\u001a\u0002098\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bµ\u0001\u0010§\u0001\u001a\u0005\bµ\u0001\u0010?\"\u0005\b¶\u0001\u0010<R'\u0010·\u0001\u001a\u0002098\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b·\u0001\u0010§\u0001\u001a\u0005\b·\u0001\u0010?\"\u0005\b¸\u0001\u0010<R\u001c\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010¹\u0001R\u0019\u0010d\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bd\u0010£\u0001R,\u0010º\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bº\u0001\u0010»\u0001\u001a\u0006\b¼\u0001\u0010½\u0001\"\u0006\b¾\u0001\u0010\u0086\u0001R\u0019\u0010n\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bn\u0010£\u0001R\u0019\u0010¿\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010\u009c\u0001R\u0019\u0010À\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010\u009c\u0001R\u0019\u0010Á\u0001\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010§\u0001R\u0019\u0010Â\u0001\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010§\u0001R\u0019\u0010Ã\u0001\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010§\u0001R\u0019\u0010Ä\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010\u009c\u0001R\u0017\u0010Y\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bY\u0010§\u0001R\u0017\u0010j\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bj\u0010§\u0001R'\u0010Å\u0001\u001a\u0002098\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÅ\u0001\u0010§\u0001\u001a\u0005\bÅ\u0001\u0010?\"\u0005\bÆ\u0001\u0010<R\u0017\u0010v\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bv\u0010§\u0001R\u0019\u0010Ç\u0001\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010§\u0001R\u0019\u0010È\u0001\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010§\u0001R\u0019\u0010É\u0001\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010§\u0001R\u001b\u0010Ê\u0001\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010£\u0001R\u001d\u0010_\u001a\b\u0012\u0004\u0012\u00020@0^8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b_\u0010Ë\u0001R*\u0010Ì\u0001\u001a\u0004\u0018\u00010@8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÌ\u0001\u0010Í\u0001\u001a\u0006\bÎ\u0001\u0010Ï\u0001\"\u0005\bÐ\u0001\u0010CR\u001f\u0010Ñ\u0001\u001a\b\u0012\u0004\u0012\u00020y0^8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010Ë\u0001R\u0017\u0010Ò\u0001\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÒ\u0001\u0010\u009c\u0001R\u0019\u0010h\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bh\u0010£\u0001R\u0019\u0010Ó\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010\u009c\u0001R\u0017\u0010Ô\u0001\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÔ\u0001\u0010\u009c\u0001R\u0017\u0010Õ\u0001\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÕ\u0001\u0010\u009c\u0001R-\u0010×\u0001\u001a\u0004\u0018\u0001012\t\u0010Ö\u0001\u001a\u0004\u0018\u0001018\u0002@BX\u0082\u000e¢\u0006\u000f\n\u0006\b×\u0001\u0010£\u0001\"\u0005\bØ\u0001\u0010fR(\u0010Ù\u0001\u001a\u00020\u00128\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0006\bÙ\u0001\u0010Ú\u0001\u001a\u0005\bÛ\u0001\u0010\u0014\"\u0006\bÜ\u0001\u0010Ý\u0001R\u0019\u0010Þ\u0001\u001a\u00020\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÞ\u0001\u0010ß\u0001R\u0019\u0010à\u0001\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bà\u0001\u0010á\u0001R\u0019\u0010â\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bâ\u0001\u0010ã\u0001R\u0019\u0010ä\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bä\u0001\u0010ã\u0001R\u0019\u0010å\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bå\u0001\u0010æ\u0001R\u0019\u0010ç\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bç\u0001\u0010ã\u0001R\u0013\u0010é\u0001\u001a\u0002018F¢\u0006\u0007\u001a\u0005\bè\u0001\u0010cR,\u0010ê\u0001\u001a\u0004\u0018\u0001012\t\u0010ê\u0001\u001a\u0004\u0018\u0001018F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bë\u0001\u0010c\"\u0005\bì\u0001\u0010f¨\u0006ð\u0001"}, d2 = {"Lcom/disney/wdpro/dine/view/HyperionAbstractFloatLabelTextField;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "getAttributes", "(Landroid/util/AttributeSet;)V", "Landroid/widget/TextView;", "buildLabel", "()Landroid/widget/TextView;", "Landroid/widget/EditText;", "buildEditText", "()Landroid/widget/EditText;", "Landroid/widget/ImageView;", "buildClearButton", "()Landroid/widget/ImageView;", "buildHelperText", "buildInputAreaLinerLayout", "()Landroid/widget/LinearLayout;", "initializeLabel", "()V", "initializeEditText", "drawable", "setInputAreaBackground", "(I)V", "attachListeners", "Landroid/text/Editable;", "textEditable", "updateAccessibilityConfig", "(Landroid/text/Editable;)V", "Landroid/widget/RelativeLayout;", "buildInputAreaRootLayout", "()Landroid/widget/RelativeLayout;", "buildErrorTextView", "setEditTextAppearance", "Lcom/disney/wdpro/support/accessibility/d;", "appendHintContentDescription", "(Lcom/disney/wdpro/support/accessibility/d;)V", "appendLabelContentDescription", "appendRequiredContentDescription", "appendErrorContentDescription", "", "error", "appendErrorMessage", "(Lcom/disney/wdpro/support/accessibility/d;Ljava/lang/String;)V", "appendValueContentDescription", "appendEnableStatusContentDescription", "initialize", "initializeAccessibility", "", "enable", "enableInnerElementsAccessibility", "(Z)V", "displayValidationStatus", "shouldDisplayErrorWhenHasNoFocus", "()Z", "Lcom/disney/wdpro/support/input/validation/e;", "newValidator", "addValidator", "(Lcom/disney/wdpro/support/input/validation/e;)V", "", "", "filters", "addFilter", "([C)V", "Landroid/text/InputFilter;", "filter", "(Landroid/text/InputFilter;)V", "clearFilters", "clearValidators", "animationEnabled", "showNotValid", "clearWithoutAnnouncingAccessibilityError", "clear", "showLabel", "showLabelWithAnimationOff", "showLabelOnClearButton", "hideLabel", "show", "showClearButton", "validate", "isClearButtonEnable", "setClearButtonEnable", "", "getValidators", "()Ljava/util/List;", "", "validators", "setValidators", "(Ljava/util/List;)V", "getLabel", "()Ljava/lang/String;", "label", "setLabel", "(Ljava/lang/String;)V", "refreshFloatingLabel", "contentDescriptionPrefix", "setContentDescriptionPrefix", "enabled", "setEnabled", "updateBackground", "isEnabled", "helperText", "setHelperText", "getContentDescriptionForInputField", "builder", "appendAccessibilityTextAtTheBeginning", "appendAccessibilityTextBeforeRequired", "appendAccessibilityTextBeforeValue", "appendAccessibilityTextAtTheEnd", "isNotValidShownOnFocus", "setIsNotValidShownOnFocus", "getEnableAnnounceForAccessibilityOnError", "Landroid/view/View$OnFocusChangeListener;", "onFocusChangeListener", "addOnFocusChangeListener", "(Landroid/view/View$OnFocusChangeListener;)V", "clearOnFocusChangeListeners", "clickable", "setClickable", "temporalErrorMsg", "showOneTimeError", "resource", "setLabelAnnounceForAccessibilityOnErrorPrefix", "", "charSequence", "(Ljava/lang/CharSequence;)V", "setEnableAnnounceForAccessibilityOnError", "setReplaceAsteriskEnabled", "mode", "setLabelImportantForAccessibility", "setEditTextImportantForAccessibility", "style", "setEditTextStyle", "font", "(II)V", "setLabelStyle", "Lcom/disney/wdpro/dine/view/HyperionAbstractFloatLabelTextField$ValidationFieldListener;", "validationFieldListener", "setValidationFieldListener", "(Lcom/disney/wdpro/dine/view/HyperionAbstractFloatLabelTextField$ValidationFieldListener;)V", "id", "setEditTextIdForAutomation", "labelWithoutEndAsterisk", "getEditTextImportantForAccessibilityOnFocus", "()I", "getContentDescriptionForEditText", "validationColor", "I", "getValidationColor", "setValidationColor", "labelFocusColor", "getLabelFocusColor", "setLabelFocusColor", "errorMessage", "Ljava/lang/String;", "getErrorMessage", "setErrorMessage", "isEmptyAllowed", "Z", "setEmptyAllowed", "Lcom/disney/wdpro/dine/view/HyperionAbstractFloatLabelTextField$DataType;", "dataType", "Lcom/disney/wdpro/dine/view/HyperionAbstractFloatLabelTextField$DataType;", "getDataType", "()Lcom/disney/wdpro/dine/view/HyperionAbstractFloatLabelTextField$DataType;", "setDataType", "(Lcom/disney/wdpro/dine/view/HyperionAbstractFloatLabelTextField$DataType;)V", "errorBackgroundId", "getErrorBackgroundId", "setErrorBackgroundId", "isFloatingLabelEnable", "setFloatingLabelEnable", "isPreventAddingLabelOnAccessibility", "setPreventAddingLabelOnAccessibility", "isValid", "setValid", "Lcom/disney/wdpro/dine/view/HyperionAbstractFloatLabelTextField$ValidationFieldListener;", "announceForAccessibilityErrorPrefix", "Ljava/lang/CharSequence;", "getAnnounceForAccessibilityErrorPrefix", "()Ljava/lang/CharSequence;", "setAnnounceForAccessibilityErrorPrefix", "defaultLeftPadding", "editTextImportantForAccessibility", "enableAnnounceForAccessibilityOnError", "replaceAsteriskEnabled", "preventAddingEditTextOnAccessibility", "editTextId", "isNotValidShown", "setNotValidShown", "isLabelShown", "addRequiredToAccessibility", "isInnerElementA11yEnabled", "textForAccessibility", "Ljava/util/List;", "activatedValidator", "Lcom/disney/wdpro/support/input/validation/e;", "getActivatedValidator", "()Lcom/disney/wdpro/support/input/validation/e;", "setActivatedValidator", "onFocusChangeListeners", "hintColor", "defaultBackgroundId", "activeBackgroundId", "sixDp", "value", "errorLabelValue", "setErrorLabelValue", "editText", "Landroid/widget/EditText;", "getEditText", "setEditText", "(Landroid/widget/EditText;)V", "inputAreaLinerLayout", "Landroid/widget/LinearLayout;", "inputAreaRootLayout", "Landroid/widget/RelativeLayout;", "editTextLabel", "Landroid/widget/TextView;", "helperTextView", "clearButtonView", "Landroid/widget/ImageView;", "errorTextView", "getLastFiredErrorMessage", "lastFiredErrorMessage", "text", "getText", "setText", "Companion", "ValidationFieldListener", "DataType", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHyperionAbstractFloatLabelTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HyperionAbstractFloatLabelTextField.kt\ncom/disney/wdpro/dine/view/HyperionAbstractFloatLabelTextField\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1168:1\n1#2:1169\n*E\n"})
public class HyperionAbstractFloatLabelTextField extends LinearLayout {

    @NotNull
    public static final String ASTERISK = "*";

    @NotNull
    private static final InputFilter[] EMPTY_ARRAY_FILTERS = new InputFilter[0];

    @NotNull
    private static final String EMPTY_STRING = "";

    @NotNull
    private static final String REGEX_FOR_END_ASTERISK = "\\*$";

    @Nullable
    private com.disney.wdpro.support.input.validation.e activatedValidator;
    private final int activeBackgroundId;
    private boolean addRequiredToAccessibility;

    @Nullable
    private CharSequence announceForAccessibilityErrorPrefix;
    private ImageView clearButtonView;

    @Nullable
    private String contentDescriptionPrefix;

    @Nullable
    private DataType dataType;
    private int defaultBackgroundId;
    private int defaultLeftPadding;
    public EditText editText;
    private int editTextId;
    private int editTextImportantForAccessibility;
    private TextView editTextLabel;
    private boolean enableAnnounceForAccessibilityOnError;
    private boolean enabled;
    private int errorBackgroundId;

    @Nullable
    private String errorLabelValue;

    @Nullable
    private String errorMessage;
    private TextView errorTextView;

    @Nullable
    private String helperText;
    private TextView helperTextView;
    private final int hintColor;
    private LinearLayout inputAreaLinerLayout;
    private RelativeLayout inputAreaRootLayout;
    private boolean isClearButtonEnable;
    private boolean isEmptyAllowed;
    private boolean isFloatingLabelEnable;
    private boolean isInnerElementA11yEnabled;
    private boolean isLabelShown;
    private boolean isNotValidShown;
    private boolean isNotValidShownOnFocus;
    private boolean isPreventAddingLabelOnAccessibility;
    private boolean isValid;

    @Nullable
    private String label;
    private int labelFocusColor;

    @NotNull
    private List<View.OnFocusChangeListener> onFocusChangeListeners;
    private boolean preventAddingEditTextOnAccessibility;
    private boolean replaceAsteriskEnabled;
    private final int sixDp;

    @Nullable
    private String textForAccessibility;
    private int validationColor;

    @Nullable
    private ValidationFieldListener validationFieldListener;

    @NotNull
    private List<com.disney.wdpro.support.input.validation.e> validators;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/view/HyperionAbstractFloatLabelTextField$DataType;", "", "<init>", "(Ljava/lang/String;I)V", "TEXT", "ALPHANUMERIC", "NUMERIC", "NAME", "PASSWORD", "PHONE", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum DataType {
        TEXT,
        ALPHANUMERIC,
        NUMERIC,
        NAME,
        PASSWORD,
        PHONE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<DataType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/view/HyperionAbstractFloatLabelTextField$ValidationFieldListener;", "", "onValidationErrorFired", "", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ValidationFieldListener {
        void onValidationErrorFired();
    }

    public HyperionAbstractFloatLabelTextField(@Nullable Context context) {
        super(context);
        this.errorBackgroundId = com.disney.wdpro.d.dpay_hyperion_input_box_error;
        this.isValid = true;
        this.defaultLeftPadding = 14;
        this.validators = new ArrayList();
        this.onFocusChangeListeners = new ArrayList();
        this.hintColor = androidx.core.content.a.getColor(getContext(), com.disney.wdpro.b.text_hint);
        this.defaultBackgroundId = com.disney.wdpro.d.dpay_hyperion_input_box_default;
        this.activeBackgroundId = com.disney.wdpro.d.dpay_hyperion_input_box_active;
        this.sixDp = e0.d(6.0f, getContext());
        initialize();
        attachListeners();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence addFilter$lambda$0(char c, CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        if (!(charSequence instanceof SpannableStringBuilder)) {
            StringBuilder sb = new StringBuilder();
            while (i < i2) {
                char cCharAt = charSequence.charAt(i);
                if (charSequence.charAt(i) != c) {
                    sb.append(cCharAt);
                }
                i++;
            }
            return sb.toString();
        }
        int i5 = i2 - 1;
        if (i <= i5) {
            while (true) {
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
                if (spannableStringBuilder.charAt(i5) == c) {
                    spannableStringBuilder.delete(i5, i5 + 1);
                }
                if (i5 == i) {
                    break;
                }
                i5--;
            }
        }
        return charSequence;
    }

    private final void appendEnableStatusContentDescription(com.disney.wdpro.support.accessibility.d dVar) {
        if (!this.enabled) {
            dVar.k(com.disney.wdpro.j.accessibility_disabled_suffix);
        } else {
            if (this.isInnerElementA11yEnabled) {
                return;
            }
            dVar.k(com.disney.wdpro.j.accessibility_double_tap_to_activate);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    private final void appendErrorContentDescription(com.disney.wdpro.support.accessibility.d dVar) {
        boolean z;
        String errorMessage;
        String accessibilityErrorMessage;
        if (this.enableAnnounceForAccessibilityOnError && this.isNotValidShown) {
            com.disney.wdpro.support.input.validation.a aVar = this.activatedValidator;
            if (aVar == null || !(aVar instanceof com.disney.wdpro.support.input.validation.a)) {
                z = false;
            } else {
                Intrinsics.checkNotNull(aVar, "null cannot be cast to non-null type com.disney.wdpro.support.input.validation.AbstractValidator");
                if (y.b(aVar.getErrorMessage())) {
                    z = false;
                } else {
                    z = true;
                }
            }
            if (z) {
                com.disney.wdpro.support.input.validation.a aVar2 = this.activatedValidator;
                errorMessage = aVar2 != null ? aVar2.getErrorMessage() : null;
            } else {
                errorMessage = this.errorMessage;
            }
            if (z) {
                com.disney.wdpro.support.input.validation.a aVar3 = this.activatedValidator;
                if (!y.b(aVar3 != null ? aVar3.getAccessibilityErrorMessage() : null)) {
                    com.disney.wdpro.support.input.validation.a aVar4 = this.activatedValidator;
                    if (aVar4 == null || (accessibilityErrorMessage = aVar4.getAccessibilityErrorMessage()) == null) {
                        return;
                    }
                    appendErrorMessage(dVar, accessibilityErrorMessage);
                    return;
                }
            }
            if (!TextUtils.isEmpty(this.announceForAccessibilityErrorPrefix)) {
                appendErrorMessage(dVar, String.valueOf(this.announceForAccessibilityErrorPrefix));
            } else if (errorMessage != null) {
                appendErrorMessage(dVar, errorMessage);
            }
        }
    }

    private final void appendErrorMessage(com.disney.wdpro.support.accessibility.d dVar, String str) {
        dVar.k(R.string.dine_accessibility_alert);
        dVar.k(R.string.dine_accessibility_invalid_input);
        dVar.m(str);
    }

    private final void appendHintContentDescription(com.disney.wdpro.support.accessibility.d dVar) {
        TextView textView = this.editTextLabel;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editTextLabel");
            textView = null;
        }
        if (textView.getVisibility() == 0 || getEditText().getText().toString().length() != 0) {
            return;
        }
        dVar.m(labelWithoutEndAsterisk());
    }

    private final void appendLabelContentDescription(com.disney.wdpro.support.accessibility.d dVar) {
        TextView textView = this.editTextLabel;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editTextLabel");
            textView = null;
        }
        if (textView.getVisibility() == 0) {
            dVar.m(!this.isPreventAddingLabelOnAccessibility ? labelWithoutEndAsterisk() : "");
        }
    }

    private final void appendRequiredContentDescription(com.disney.wdpro.support.accessibility.d dVar) {
        String str = this.label;
        boolean z = false;
        if ((str != null ? StringsKt.contains$default((CharSequence) str, (CharSequence) ASTERISK, false, 2, (Object) null) : false) && this.replaceAsteriskEnabled) {
            z = true;
        }
        if (this.addRequiredToAccessibility || z) {
            dVar.k(com.disney.wdpro.j.accessibility_required_for_asterisk);
        }
    }

    private final void appendValueContentDescription(com.disney.wdpro.support.accessibility.d dVar) {
        boolean z = this.preventAddingEditTextOnAccessibility;
        if (!z && this.dataType != DataType.PASSWORD) {
            dVar.m(getContentDescriptionForEditText());
        } else {
            if (!z || y.b(this.textForAccessibility) || y.b(getContentDescriptionForEditText())) {
                return;
            }
            dVar.f(this.textForAccessibility);
        }
    }

    private final void attachListeners() {
        getEditText().addTextChangedListener(new TextWatcher() { // from class: com.disney.wdpro.dine.view.HyperionAbstractFloatLabelTextField.attachListeners.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable textEditable) {
                Intrinsics.checkNotNullParameter(textEditable, "textEditable");
                HyperionAbstractFloatLabelTextField.this.setEditTextAppearance();
                HyperionAbstractFloatLabelTextField hyperionAbstractFloatLabelTextField = HyperionAbstractFloatLabelTextField.this;
                hyperionAbstractFloatLabelTextField.showClearButton(hyperionAbstractFloatLabelTextField.getEditText().hasFocus());
                HyperionAbstractFloatLabelTextField.this.updateAccessibilityConfig(textEditable);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                Intrinsics.checkNotNullParameter(s, "s");
                HyperionAbstractFloatLabelTextField hyperionAbstractFloatLabelTextField = HyperionAbstractFloatLabelTextField.this;
                hyperionAbstractFloatLabelTextField.showClearButton(hyperionAbstractFloatLabelTextField.getEditText().getText().toString().length() > 0);
                HyperionAbstractFloatLabelTextField.this.displayValidationStatus();
                HyperionAbstractFloatLabelTextField.this.setErrorLabelValue(null);
            }
        });
        getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.dine.view.e
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                HyperionAbstractFloatLabelTextField.attachListeners$lambda$0(this.a, view, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attachListeners$lambda$0(HyperionAbstractFloatLabelTextField hyperionAbstractFloatLabelTextField, View view, boolean z) {
        if (z) {
            if (!hyperionAbstractFloatLabelTextField.isNotValidShown) {
                hyperionAbstractFloatLabelTextField.setInputAreaBackground(hyperionAbstractFloatLabelTextField.activeBackgroundId);
                hyperionAbstractFloatLabelTextField.showLabel();
            }
            if (hyperionAbstractFloatLabelTextField.getEditText().getText().toString().length() > 0) {
                hyperionAbstractFloatLabelTextField.showClearButton(true);
            }
            if (com.disney.wdpro.support.util.b.r(hyperionAbstractFloatLabelTextField.getContext()).t()) {
                hyperionAbstractFloatLabelTextField.getEditText().setSelection(hyperionAbstractFloatLabelTextField.getEditText().getText().length());
            }
            u.i(hyperionAbstractFloatLabelTextField.getEditText());
        }
        if (!z) {
            hyperionAbstractFloatLabelTextField.getEditText().setImportantForAccessibility(hyperionAbstractFloatLabelTextField.editTextImportantForAccessibility);
            if (hyperionAbstractFloatLabelTextField.validate()) {
                hyperionAbstractFloatLabelTextField.setInputAreaBackground(hyperionAbstractFloatLabelTextField.defaultBackgroundId);
                if (hyperionAbstractFloatLabelTextField.isEmptyAllowed && hyperionAbstractFloatLabelTextField.getEditText().getText().toString().length() == 0) {
                    hyperionAbstractFloatLabelTextField.hideLabel();
                }
            } else {
                hyperionAbstractFloatLabelTextField.showNotValid(true ^ hyperionAbstractFloatLabelTextField.isNotValidShown);
            }
            hyperionAbstractFloatLabelTextField.showClearButton(false);
        }
        Iterator<View.OnFocusChangeListener> it = hyperionAbstractFloatLabelTextField.onFocusChangeListeners.iterator();
        while (it.hasNext()) {
            it.next().onFocusChange(view, z);
        }
    }

    private final ImageView buildClearButton() {
        Drawable drawable = androidx.core.content.a.getDrawable(getContext(), getResources().getIdentifier("ic_close_grey", "drawable", getContext().getPackageName()));
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        } else {
            drawable = null;
        }
        ImageView imageView = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(imageView.getResources().getDimensionPixelSize(com.disney.wdpro.c.full_screen_close_button_height), imageView.getResources().getDimensionPixelSize(com.disney.wdpro.c.full_screen_close_button_height));
        layoutParams.addRule(11);
        layoutParams.addRule(15);
        layoutParams.setMargins(0, 0, 24, 0);
        imageView.setLayoutParams(layoutParams);
        imageView.setContentDescription(imageView.getContext().getString(com.disney.wdpro.j.accessibility_clear_button, labelWithoutEndAsterisk()));
        imageView.setId(View.generateViewId());
        imageView.setImportantForAccessibility(1);
        imageView.setImageDrawable(drawable);
        imageView.setBackgroundResource(android.R.color.transparent);
        imageView.setClickable(true);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.view.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HyperionAbstractFloatLabelTextField.buildClearButton$lambda$1$0(this.a, view);
            }
        });
        return imageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildClearButton$lambda$1$0(HyperionAbstractFloatLabelTextField hyperionAbstractFloatLabelTextField, View view) {
        if (hyperionAbstractFloatLabelTextField.isClearButtonEnable) {
            hyperionAbstractFloatLabelTextField.clear();
            hyperionAbstractFloatLabelTextField.hideLabel();
            hyperionAbstractFloatLabelTextField.showClearButton(false);
        }
    }

    private final EditText buildEditText() {
        DisneyEditText disneyEditText = new DisneyEditText(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, 0, this.defaultLeftPadding, 0);
        disneyEditText.setLayoutParams(layoutParams);
        disneyEditText.setBackgroundResource(com.disney.wdpro.d.dpay_hyperion_edit_text_transparent);
        disneyEditText.setId(this.editTextId);
        return disneyEditText;
    }

    private final TextView buildErrorTextView() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int i = this.sixDp;
        layoutParams.setMargins(0, i, 0, i);
        TextView textView = new TextView(getContext());
        textView.setLayoutParams(layoutParams);
        textView.setCompoundDrawablesWithIntrinsicBounds(com.disney.wdpro.d.warning_icon_red_sd, 0, 0, 0);
        textView.setCompoundDrawablePadding(this.sixDp);
        textView.setTextSize(0, textView.getResources().getDimension(com.disney.wdpro.c.font_size_12));
        textView.setTypeface(com.disney.wdpro.support.font.a.g(textView.getContext()));
        textView.setTextColor(androidx.core.content.a.getColor(textView.getContext(), com.disney.wdpro.b.hyperion_orange_700));
        textView.setVisibility(4);
        textView.setImportantForAccessibility(2);
        return textView;
    }

    private final TextView buildHelperText() {
        TextView textView = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(textView.getResources().getDimensionPixelSize(com.disney.wdpro.c.margin_large), 0, 0, 0);
        textView.setLayoutParams(layoutParams);
        textView.setImportantForAccessibility(2);
        textView.setText(this.helperText);
        textView.setVisibility(y.b(this.helperText) ? 8 : 0);
        return textView;
    }

    private final LinearLayout buildInputAreaLinerLayout() {
        this.editTextLabel = buildLabel();
        setEditText(buildEditText());
        this.helperTextView = buildHelperText();
        initializeLabel();
        initializeEditText();
        LinearLayout linearLayout = new LinearLayout(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        int i = this.defaultLeftPadding;
        int i2 = this.sixDp;
        layoutParams.setMargins(i, i2, 0, i2);
        ImageView imageView = this.clearButtonView;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clearButtonView");
            imageView = null;
        }
        layoutParams.addRule(0, imageView.getId());
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        TextView textView2 = this.editTextLabel;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editTextLabel");
            textView2 = null;
        }
        linearLayout.addView(textView2);
        linearLayout.addView(getEditText());
        TextView textView3 = this.helperTextView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("helperTextView");
        } else {
            textView = textView3;
        }
        linearLayout.addView(textView);
        linearLayout.setGravity(16);
        linearLayout.setMinimumHeight(linearLayout.getResources().getDimensionPixelSize(R.dimen.hyperion_edit_text_height) - (this.sixDp * 2));
        linearLayout.setId(View.generateViewId());
        return linearLayout;
    }

    private final RelativeLayout buildInputAreaRootLayout() {
        this.clearButtonView = buildClearButton();
        this.inputAreaLinerLayout = buildInputAreaLinerLayout();
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setClipChildren(false);
        LinearLayout linearLayout = this.inputAreaLinerLayout;
        ImageView imageView = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputAreaLinerLayout");
            linearLayout = null;
        }
        relativeLayout.addView(linearLayout);
        ImageView imageView2 = this.clearButtonView;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clearButtonView");
        } else {
            imageView = imageView2;
        }
        relativeLayout.addView(imageView);
        return relativeLayout;
    }

    private final TextView buildLabel() {
        TextView textView = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, 0, 0, this.defaultLeftPadding);
        textView.setLayoutParams(layoutParams);
        textView.setTypeface(com.disney.wdpro.support.font.a.g(textView.getContext()));
        textView.setId(View.generateViewId());
        textView.setGravity(8388611);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(14, 0, 5, 0);
        textView.setTextSize(0, textView.getResources().getDimension(com.disney.wdpro.c.font_size_12));
        textView.setImportantForAccessibility(2);
        return textView;
    }

    @SuppressLint({"CustomViewStyleable"})
    private final void getAttributes(AttributeSet attrs) {
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, com.disney.wdpro.l.FloatingLabelTextField);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            try {
                this.isFloatingLabelEnable = typedArrayObtainStyledAttributes.getBoolean(com.disney.wdpro.l.FloatingLabelTextField_isFloatingLabel, true);
                this.isClearButtonEnable = typedArrayObtainStyledAttributes.getBoolean(com.disney.wdpro.l.FloatingLabelTextField_isClearButton, true);
                this.isEmptyAllowed = typedArrayObtainStyledAttributes.getBoolean(com.disney.wdpro.l.FloatingLabelTextField_isEmptyAllowed, false);
                this.enabled = typedArrayObtainStyledAttributes.getBoolean(com.disney.wdpro.l.FloatingLabelTextField_isEnabled, true);
                this.validationColor = typedArrayObtainStyledAttributes.getColor(com.disney.wdpro.l.FloatingLabelTextField_validationColor, -65536);
                this.labelFocusColor = typedArrayObtainStyledAttributes.getColor(com.disney.wdpro.l.FloatingLabelTextField_labelFocusColor, this.hintColor);
                this.dataType = DataType.values()[typedArrayObtainStyledAttributes.getInt(R.styleable.FloatingLabelTextField_inputDataType, DataType.TEXT.ordinal())];
                this.isNotValidShownOnFocus = typedArrayObtainStyledAttributes.getBoolean(com.disney.wdpro.l.FloatingLabelTextField_isNotValidShownOnFocus, false);
                String string = typedArrayObtainStyledAttributes.getString(com.disney.wdpro.l.FloatingLabelTextField_floatingLabel);
                this.label = string;
                if (string == null) {
                    this.label = getContext().getString(com.disney.wdpro.j.default_label);
                }
                String string2 = typedArrayObtainStyledAttributes.getString(com.disney.wdpro.l.FloatingLabelTextField_validationMessage);
                this.errorMessage = string2;
                if (string2 == null) {
                    Context context = getContext();
                    int i = com.disney.wdpro.j.default_validation_error_message;
                    String str = this.label;
                    Intrinsics.checkNotNull(str);
                    Locale locale = Locale.US;
                    Intrinsics.checkNotNullExpressionValue(locale, DineConstants.DEFAULT_COUNTRY_CODE);
                    String lowerCase = str.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    this.errorMessage = context.getString(i, lowerCase);
                }
                this.enableAnnounceForAccessibilityOnError = typedArrayObtainStyledAttributes.getBoolean(com.disney.wdpro.l.FloatingLabelTextField_isAccessibilityOnErrorEnabled, false);
                this.replaceAsteriskEnabled = typedArrayObtainStyledAttributes.getBoolean(com.disney.wdpro.l.FloatingLabelTextField_enableReplacingFinalLabelAsteriskWithRequired, false);
                this.preventAddingEditTextOnAccessibility = typedArrayObtainStyledAttributes.getBoolean(com.disney.wdpro.l.FloatingLabelTextField_preventAddingEditTextOnAccessibility, false);
                this.isPreventAddingLabelOnAccessibility = typedArrayObtainStyledAttributes.getBoolean(com.disney.wdpro.l.FloatingLabelTextField_preventAddingLabelOnAccessibility, false);
                this.announceForAccessibilityErrorPrefix = typedArrayObtainStyledAttributes.getString(com.disney.wdpro.l.FloatingLabelTextField_announceForAccessibilityErrorPrefix);
                this.helperText = typedArrayObtainStyledAttributes.getString(com.disney.wdpro.l.FloatingLabelTextField_helperText);
                this.addRequiredToAccessibility = typedArrayObtainStyledAttributes.getBoolean(com.disney.wdpro.l.FloatingLabelTextField_addRequiredToAccessibility, false);
                this.textForAccessibility = typedArrayObtainStyledAttributes.getString(com.disney.wdpro.l.FloatingLabelTextField_textForAccessibility);
                this.editTextId = typedArrayObtainStyledAttributes.getResourceId(com.disney.wdpro.l.FloatingLabelTextField_editTextId, -1);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    private final void initializeEditText() {
        getEditText().setHint(this.label);
    }

    private final void initializeLabel() {
        TextView textView = this.editTextLabel;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editTextLabel");
            textView = null;
        }
        textView.setText(this.label);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setEditTextAppearance() {
        int i;
        if (this.enabled) {
            i = y.b(getEditText().getText().toString()) ? m.TWDCFont_Light_B2_L : m.TWDCFont_Light_B2_D;
        } else {
            i = m.TWDCFont_Light_B2_I;
        }
        getEditText().setTextAppearance(i);
        getEditText().setTypeface(com.disney.wdpro.support.font.a.e(getContext()));
        getEditText().setHintTextColor(androidx.core.content.a.getColor(getContext(), this.enabled ? com.disney.wdpro.b.text_light_gray : com.disney.wdpro.b.text_disabled));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setErrorLabelValue(String str) {
        int i;
        this.errorLabelValue = str;
        TextView textView = this.errorTextView;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorTextView");
            textView = null;
        }
        if (str == null || str.length() == 0) {
            i = 4;
        } else {
            TextView textView3 = this.errorTextView;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorTextView");
            } else {
                textView2 = textView3;
            }
            textView2.setText(str);
            i = 0;
        }
        textView.setVisibility(i);
    }

    private final void setInputAreaBackground(int drawable) {
        RelativeLayout relativeLayout = this.inputAreaRootLayout;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputAreaRootLayout");
            relativeLayout = null;
        }
        relativeLayout.setBackgroundResource(drawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLabelOnClearButton$lambda$0(HyperionAbstractFloatLabelTextField hyperionAbstractFloatLabelTextField, View view) {
        if (hyperionAbstractFloatLabelTextField.isClearButtonEnable) {
            hyperionAbstractFloatLabelTextField.clear();
            hyperionAbstractFloatLabelTextField.showClearButton(false);
            hyperionAbstractFloatLabelTextField.showLabelWithAnimationOff();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateAccessibilityConfig(Editable textEditable) {
        if (textEditable.toString().length() <= 0 || !this.enabled) {
            enableInnerElementsAccessibility(false);
        } else {
            getEditText().setHint((CharSequence) null);
            enableInnerElementsAccessibility(true);
        }
    }

    public final void addFilter(@NotNull char... filters) {
        Intrinsics.checkNotNullParameter(filters, "filters");
        for (final char c : filters) {
            addFilter(new InputFilter() { // from class: com.disney.wdpro.dine.view.f
                @Override // android.text.InputFilter
                public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                    return HyperionAbstractFloatLabelTextField.addFilter$lambda$0(c, charSequence, i, i2, spanned, i3, i4);
                }
            });
        }
    }

    public final void addOnFocusChangeListener(@NotNull View.OnFocusChangeListener onFocusChangeListener) {
        Intrinsics.checkNotNullParameter(onFocusChangeListener, "onFocusChangeListener");
        this.onFocusChangeListeners.add(onFocusChangeListener);
    }

    public final void addValidator(@NotNull com.disney.wdpro.support.input.validation.e newValidator) {
        Intrinsics.checkNotNullParameter(newValidator, "newValidator");
        this.validators.add(newValidator);
    }

    protected void appendAccessibilityTextAtTheBeginning(@Nullable com.disney.wdpro.support.accessibility.d builder) {
    }

    protected void appendAccessibilityTextAtTheEnd(@Nullable com.disney.wdpro.support.accessibility.d builder) {
    }

    protected void appendAccessibilityTextBeforeRequired(@Nullable com.disney.wdpro.support.accessibility.d builder) {
    }

    protected void appendAccessibilityTextBeforeValue(@Nullable com.disney.wdpro.support.accessibility.d builder) {
    }

    public void clear() {
        getEditText().setText("");
        hideLabel();
    }

    public final void clearFilters() {
        getEditText().setFilters(EMPTY_ARRAY_FILTERS);
    }

    public final void clearOnFocusChangeListeners() {
        this.onFocusChangeListeners.clear();
    }

    public final void clearValidators() {
        this.validators.clear();
    }

    public final void clearWithoutAnnouncingAccessibilityError() {
        boolean z = this.enableAnnounceForAccessibilityOnError;
        setEnableAnnounceForAccessibilityOnError(false);
        clear();
        setEnableAnnounceForAccessibilityOnError(z);
    }

    public final void displayValidationStatus() {
        if (validate()) {
            showLabel();
            return;
        }
        if (!getEditText().hasFocus()) {
            if (getEditText().getText().toString().length() == 0) {
                showNotValid(!this.isNotValidShown);
            }
        } else if (this.isNotValidShownOnFocus) {
            showNotValid(!this.isNotValidShown);
        } else {
            showLabel();
        }
    }

    protected final void enableInnerElementsAccessibility(boolean enable) {
        this.isInnerElementA11yEnabled = enable;
        setEditTextImportantForAccessibility(enable ? 1 : 2);
        ImageView imageView = this.clearButtonView;
        RelativeLayout relativeLayout = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clearButtonView");
            imageView = null;
        }
        imageView.setImportantForAccessibility(enable ? 1 : 2);
        RelativeLayout relativeLayout2 = this.inputAreaRootLayout;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputAreaRootLayout");
            relativeLayout2 = null;
        }
        relativeLayout2.setImportantForAccessibility(enable ? 2 : 1);
        RelativeLayout relativeLayout3 = this.inputAreaRootLayout;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputAreaRootLayout");
        } else {
            relativeLayout = relativeLayout3;
        }
        relativeLayout.setContentDescription(getContentDescriptionForInputField());
    }

    @Nullable
    public final com.disney.wdpro.support.input.validation.e getActivatedValidator() {
        return this.activatedValidator;
    }

    @Nullable
    public final CharSequence getAnnounceForAccessibilityErrorPrefix() {
        return this.announceForAccessibilityErrorPrefix;
    }

    @NotNull
    protected String getContentDescriptionForEditText() {
        if (this.dataType != DataType.PHONE) {
            return getEditText().getText().toString();
        }
        String strStripSeparators = PhoneNumberUtils.stripSeparators(getEditText().getText().toString());
        Intrinsics.checkNotNullExpressionValue(strStripSeparators, "stripSeparators(...)");
        return StringExtensionsKt.addWhiteSpaceBetweenChar(strStripSeparators);
    }

    @NotNull
    public final String getContentDescriptionForInputField() {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        appendAccessibilityTextAtTheBeginning(dVar);
        String str = this.contentDescriptionPrefix;
        if (str != null) {
            dVar.m(str);
        }
        String str2 = this.helperText;
        if (str2 != null && str2.length() != 0) {
            dVar.m(this.helperText);
        }
        appendLabelContentDescription(dVar);
        appendRequiredContentDescription(dVar);
        appendErrorContentDescription(dVar);
        appendAccessibilityTextBeforeValue(dVar);
        appendValueContentDescription(dVar);
        appendHintContentDescription(dVar);
        appendEnableStatusContentDescription(dVar);
        appendAccessibilityTextAtTheEnd(dVar);
        String string = dVar.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Nullable
    public final DataType getDataType() {
        return this.dataType;
    }

    @NotNull
    public final EditText getEditText() {
        EditText editText = this.editText;
        if (editText != null) {
            return editText;
        }
        Intrinsics.throwUninitializedPropertyAccessException("editText");
        return null;
    }

    protected int getEditTextImportantForAccessibilityOnFocus() {
        return 1;
    }

    public final boolean getEnableAnnounceForAccessibilityOnError() {
        return this.enableAnnounceForAccessibilityOnError;
    }

    public final int getErrorBackgroundId() {
        return this.errorBackgroundId;
    }

    @Nullable
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @Nullable
    public final String getLabel() {
        return this.label;
    }

    public final int getLabelFocusColor() {
        return this.labelFocusColor;
    }

    @NotNull
    public final String getLastFiredErrorMessage() {
        com.disney.wdpro.support.input.validation.a aVar = this.activatedValidator;
        if (aVar == null || !(aVar instanceof com.disney.wdpro.support.input.validation.a)) {
            String str = this.errorMessage;
            return str == null ? "" : str;
        }
        Intrinsics.checkNotNull(aVar, "null cannot be cast to non-null type com.disney.wdpro.support.input.validation.AbstractValidator");
        String errorMessage = aVar.getErrorMessage();
        Intrinsics.checkNotNull(errorMessage);
        return errorMessage;
    }

    @Nullable
    public final String getText() {
        return getEditText().getText() != null ? getEditText().getText().toString() : "";
    }

    public final int getValidationColor() {
        return this.validationColor;
    }

    @NotNull
    public final List<com.disney.wdpro.support.input.validation.e> getValidators() {
        return this.validators;
    }

    public final void hideLabel() {
        TextView textView = this.editTextLabel;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editTextLabel");
            textView = null;
        }
        if (textView.getVisibility() == 4) {
            TextView textView3 = this.editTextLabel;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editTextLabel");
                textView3 = null;
            }
            if (textView3.getVisibility() == 8) {
                return;
            }
        }
        TextView textView4 = this.editTextLabel;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editTextLabel");
            textView4 = null;
        }
        textView4.setText(this.label);
        getEditText().setHint(this.label);
        TextView textView5 = this.editTextLabel;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editTextLabel");
            textView5 = null;
        }
        textView5.setVisibility(8);
        TextView textView6 = this.editTextLabel;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editTextLabel");
        } else {
            textView2 = textView6;
        }
        textView2.startAnimation(AnimationUtils.loadAnimation(getContext(), com.disney.wdpro.a.txt_go_down));
        updateBackground();
        this.isLabelShown = false;
        this.isNotValidShown = false;
    }

    protected void initialize() {
        setOrientation(1);
        this.inputAreaRootLayout = buildInputAreaRootLayout();
        this.errorTextView = buildErrorTextView();
        RelativeLayout relativeLayout = this.inputAreaRootLayout;
        TextView textView = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputAreaRootLayout");
            relativeLayout = null;
        }
        addView(relativeLayout);
        TextView textView2 = this.errorTextView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorTextView");
        } else {
            textView = textView2;
        }
        addView(textView);
        setEnabled(this.enabled);
        setInputAreaBackground(this.defaultBackgroundId);
        showClearButton(getEditText().getText().toString().length() > 0);
        hideLabel();
        initializeAccessibility();
    }

    protected void initializeAccessibility() {
        setImportantForAccessibility(2);
        getEditText().setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.dine.view.HyperionAbstractFloatLabelTextField.initializeAccessibility.1
            @Override // android.view.View.AccessibilityDelegate
            public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(event, "event");
                super.onPopulateAccessibilityEvent(host, event);
                host.setContentDescription(new com.disney.wdpro.support.accessibility.d(HyperionAbstractFloatLabelTextField.this.getContext()).f(HyperionAbstractFloatLabelTextField.this.getContentDescriptionForInputField()).toString());
            }
        });
        enableInnerElementsAccessibility(false);
    }

    /* JADX INFO: renamed from: isClearButtonEnable, reason: from getter */
    public final boolean getIsClearButtonEnable() {
        return this.isClearButtonEnable;
    }

    /* JADX INFO: renamed from: isEmptyAllowed, reason: from getter */
    public final boolean getIsEmptyAllowed() {
        return this.isEmptyAllowed;
    }

    @Override // android.view.View
    public boolean isEnabled() {
        return getEditText().isEnabled();
    }

    /* JADX INFO: renamed from: isFloatingLabelEnable, reason: from getter */
    public final boolean getIsFloatingLabelEnable() {
        return this.isFloatingLabelEnable;
    }

    /* JADX INFO: renamed from: isNotValidShown, reason: from getter */
    public final boolean getIsNotValidShown() {
        return this.isNotValidShown;
    }

    /* JADX INFO: renamed from: isPreventAddingLabelOnAccessibility, reason: from getter */
    public final boolean getIsPreventAddingLabelOnAccessibility() {
        return this.isPreventAddingLabelOnAccessibility;
    }

    /* JADX INFO: renamed from: isValid, reason: from getter */
    public final boolean getIsValid() {
        return this.isValid;
    }

    @NotNull
    public final String labelWithoutEndAsterisk() {
        String strReplace;
        String str = this.label;
        return (str == null || (strReplace = new Regex(REGEX_FOR_END_ASTERISK).replace(str, "")) == null) ? "" : strReplace;
    }

    public final void refreshFloatingLabel() {
        TextView textView = null;
        if (this.isLabelShown) {
            TextView textView2 = this.editTextLabel;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editTextLabel");
            } else {
                textView = textView2;
            }
            textView.setText(this.label);
            return;
        }
        if (this.isNotValidShown) {
            TextView textView3 = this.editTextLabel;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editTextLabel");
            } else {
                textView = textView3;
            }
            textView.setText(this.errorMessage);
            showNotValid(false);
        }
    }

    public final void setActivatedValidator(@Nullable com.disney.wdpro.support.input.validation.e eVar) {
        this.activatedValidator = eVar;
    }

    public final void setAnnounceForAccessibilityErrorPrefix(@Nullable CharSequence charSequence) {
        this.announceForAccessibilityErrorPrefix = charSequence;
    }

    public final void setClearButtonEnable(boolean isClearButtonEnable) {
        this.isClearButtonEnable = isClearButtonEnable;
        showClearButton(getEditText().getText().toString().length() > 0);
    }

    @Override // android.view.View
    public void setClickable(boolean clickable) {
        super.setClickable(clickable);
        showClearButton(clickable);
        getEditText().setClickable(clickable);
    }

    public final void setContentDescriptionPrefix(@Nullable String contentDescriptionPrefix) {
        this.contentDescriptionPrefix = contentDescriptionPrefix;
    }

    public final void setDataType(@Nullable DataType dataType) {
        this.dataType = dataType;
    }

    public final void setEditText(@NotNull EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "<set-?>");
        this.editText = editText;
    }

    public final void setEditTextIdForAutomation(int id) {
        getEditText().setId(id);
    }

    public final void setEditTextImportantForAccessibility(int mode) {
        this.editTextImportantForAccessibility = mode;
        getEditText().setImportantForAccessibility(mode);
    }

    public final void setEditTextStyle(int style) {
        setEditTextStyle(style, h70.f.twdc_font_roman);
    }

    public final void setEmptyAllowed(boolean z) {
        this.isEmptyAllowed = z;
    }

    public final void setEnableAnnounceForAccessibilityOnError(boolean enabled) {
        this.enableAnnounceForAccessibilityOnError = enabled;
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
        TextView textView = this.helperTextView;
        RelativeLayout relativeLayout = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("helperTextView");
            textView = null;
        }
        textView.setEnabled(enabled);
        int i = m.TWDCFont_Light_C2_I;
        if (enabled) {
            i = m.TWDCFont_Light_C2_D;
        }
        TextView textView2 = this.helperTextView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("helperTextView");
            textView2 = null;
        }
        textView2.setTextAppearance(i);
        TextView textView3 = this.helperTextView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("helperTextView");
            textView3 = null;
        }
        textView3.setTypeface(com.disney.wdpro.support.font.a.e(getContext()));
        getEditText().setEnabled(enabled);
        setEditTextAppearance();
        showClearButton(enabled && !TextUtils.isEmpty(getEditText().getText()));
        if (enabled) {
            getEditText().setPadding(this.defaultLeftPadding, 0, 0, 0);
            updateBackground();
            return;
        }
        RelativeLayout relativeLayout2 = this.inputAreaRootLayout;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputAreaRootLayout");
        } else {
            relativeLayout = relativeLayout2;
        }
        relativeLayout.setBackgroundColor(0);
        getEditText().setPadding(0, 0, 0, 0);
    }

    public final void setErrorBackgroundId(int i) {
        this.errorBackgroundId = i;
    }

    public final void setErrorMessage(@Nullable String str) {
        this.errorMessage = str;
    }

    public final void setFloatingLabelEnable(boolean z) {
        this.isFloatingLabelEnable = z;
    }

    public final void setHelperText(@Nullable String helperText) {
        if (y.b(helperText)) {
            return;
        }
        this.helperText = helperText;
        TextView textView = this.helperTextView;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("helperTextView");
            textView = null;
        }
        textView.setText(helperText);
        TextView textView3 = this.helperTextView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("helperTextView");
            textView3 = null;
        }
        textView3.setEnabled(this.enabled);
        TextView textView4 = this.helperTextView;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("helperTextView");
            textView4 = null;
        }
        textView4.setVisibility(0);
        int i = m.TWDCFont_Light_C2_I;
        if (this.enabled) {
            i = m.TWDCFont_Light_C2_D;
        }
        TextView textView5 = this.helperTextView;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("helperTextView");
            textView5 = null;
        }
        textView5.setTextAppearance(i);
        TextView textView6 = this.helperTextView;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("helperTextView");
        } else {
            textView2 = textView6;
        }
        textView2.setTypeface(com.disney.wdpro.support.font.a.e(getContext()));
    }

    public final void setIsNotValidShownOnFocus(boolean isNotValidShownOnFocus) {
        this.isNotValidShownOnFocus = isNotValidShownOnFocus;
    }

    public final void setLabel(@Nullable String label) {
        this.label = label;
        getEditText().setHint(label);
        refreshFloatingLabel();
    }

    public final void setLabelAnnounceForAccessibilityOnErrorPrefix(int resource) {
        setLabelAnnounceForAccessibilityOnErrorPrefix(getContext().getString(resource));
    }

    public final void setLabelFocusColor(int i) {
        this.labelFocusColor = i;
    }

    public final void setLabelImportantForAccessibility(int mode) {
        TextView textView = this.editTextLabel;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editTextLabel");
            textView = null;
        }
        textView.setImportantForAccessibility(mode);
    }

    public final void setLabelStyle(int style) {
        setLabelStyle(style, h70.f.twdc_font_roman);
    }

    public final void setNotValidShown(boolean z) {
        this.isNotValidShown = z;
    }

    public final void setPreventAddingLabelOnAccessibility(boolean z) {
        this.isPreventAddingLabelOnAccessibility = z;
    }

    public final void setReplaceAsteriskEnabled(boolean enabled) {
        this.replaceAsteriskEnabled = enabled;
    }

    public final void setText(@Nullable String str) {
        getEditText().setText(str);
        getEditText().setVisibility(0);
    }

    public final void setValid(boolean z) {
        this.isValid = z;
    }

    public final void setValidationColor(int i) {
        this.validationColor = i;
    }

    public final void setValidationFieldListener(@Nullable ValidationFieldListener validationFieldListener) {
        this.validationFieldListener = validationFieldListener;
    }

    public final void setValidators(@NotNull List<com.disney.wdpro.support.input.validation.e> validators) {
        Intrinsics.checkNotNullParameter(validators, "validators");
        this.validators = validators;
    }

    public final boolean shouldDisplayErrorWhenHasNoFocus() {
        return getEditText().getText().toString().length() > 0;
    }

    protected final void showClearButton(boolean show) {
        ImageView imageView = this.clearButtonView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clearButtonView");
            imageView = null;
        }
        imageView.setVisibility((this.isClearButtonEnable && show) ? 0 : 8);
    }

    public final void showLabel() {
        if (this.isLabelShown) {
            return;
        }
        getEditText().setHint("");
        TextView textView = this.editTextLabel;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editTextLabel");
            textView = null;
        }
        textView.setText(this.label);
        TextView textView3 = this.editTextLabel;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editTextLabel");
            textView3 = null;
        }
        textView3.setTextColor(this.hintColor);
        TextView textView4 = this.editTextLabel;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editTextLabel");
            textView4 = null;
        }
        textView4.setVisibility(0);
        TextView textView5 = this.editTextLabel;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editTextLabel");
        } else {
            textView2 = textView5;
        }
        textView2.startAnimation(AnimationUtils.loadAnimation(getContext(), com.disney.wdpro.a.txt_go_up));
        updateBackground();
        this.isLabelShown = true;
        this.isNotValidShown = false;
    }

    public final void showLabelOnClearButton() {
        ImageView imageView = this.clearButtonView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clearButtonView");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.view.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HyperionAbstractFloatLabelTextField.showLabelOnClearButton$lambda$0(this.a, view);
            }
        });
    }

    public final void showLabelWithAnimationOff() {
        if (this.isLabelShown) {
            return;
        }
        TextView textView = this.editTextLabel;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editTextLabel");
            textView = null;
        }
        textView.setText(this.label);
        TextView textView3 = this.editTextLabel;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editTextLabel");
            textView3 = null;
        }
        textView3.setTextColor(this.hintColor);
        TextView textView4 = this.editTextLabel;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editTextLabel");
            textView4 = null;
        }
        textView4.setVisibility(0);
        TextView textView5 = this.editTextLabel;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editTextLabel");
        } else {
            textView2 = textView5;
        }
        textView2.clearAnimation();
        updateBackground();
        this.isLabelShown = true;
        this.isNotValidShown = false;
    }

    public final void showNotValid(boolean animationEnabled) {
        if (getEditText().getText().toString().length() == 0) {
            getEditText().setHintTextColor(this.validationColor);
            hideLabel();
        } else {
            TextView textView = this.editTextLabel;
            TextView textView2 = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editTextLabel");
                textView = null;
            }
            textView.setText(this.label);
            TextView textView3 = this.editTextLabel;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editTextLabel");
                textView3 = null;
            }
            textView3.setTextColor(this.validationColor);
            TextView textView4 = this.editTextLabel;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editTextLabel");
                textView4 = null;
            }
            textView4.setVisibility(0);
            if (animationEnabled && !this.isNotValidShown) {
                TextView textView5 = this.editTextLabel;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editTextLabel");
                } else {
                    textView2 = textView5;
                }
                textView2.startAnimation(AnimationUtils.loadAnimation(getContext(), com.disney.wdpro.a.txt_go_up));
            }
        }
        setInputAreaBackground(this.errorBackgroundId);
        setErrorLabelValue(this.errorMessage);
        this.isNotValidShown = true;
        this.isLabelShown = false;
        this.isValid = false;
        enableInnerElementsAccessibility(getEditText().getText().toString().length() > 0);
        ValidationFieldListener validationFieldListener = this.validationFieldListener;
        if (validationFieldListener == null || validationFieldListener == null) {
            return;
        }
        validationFieldListener.onValidationErrorFired();
    }

    public final void showOneTimeError(@Nullable String temporalErrorMsg) {
        displayValidationStatus();
        String str = this.errorMessage;
        if (temporalErrorMsg == null) {
            temporalErrorMsg = "";
        }
        this.errorMessage = temporalErrorMsg;
        showNotValid(true);
        this.errorMessage = str;
    }

    public final void updateBackground() {
        if (getEditText().hasFocus()) {
            setInputAreaBackground(this.activeBackgroundId);
        } else {
            setInputAreaBackground(this.defaultBackgroundId);
        }
    }

    public final boolean validate() {
        this.activatedValidator = null;
        String string = getEditText().getText().toString();
        if (string.length() == 0) {
            this.isValid = this.isEmptyAllowed;
        } else {
            boolean zIsEmpty = this.validators.isEmpty();
            this.isValid = zIsEmpty;
            if (!zIsEmpty) {
                for (com.disney.wdpro.support.input.validation.e eVar : this.validators) {
                    boolean zValidate = eVar.validate(string);
                    this.isValid = zValidate;
                    if (!zValidate) {
                        this.activatedValidator = eVar;
                        return false;
                    }
                }
            }
        }
        return this.isValid;
    }

    public final void setEditTextStyle(int style, int font) {
        getEditText().setTextAppearance(style);
        getEditText().setTypeface(com.disney.wdpro.support.font.a.h(getContext(), font));
    }

    public final void setLabelAnnounceForAccessibilityOnErrorPrefix(@Nullable CharSequence charSequence) {
        this.announceForAccessibilityErrorPrefix = charSequence;
    }

    public final void setLabelStyle(int style, int font) {
        TextView textView = this.editTextLabel;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editTextLabel");
            textView = null;
        }
        textView.setTextAppearance(style);
        TextView textView3 = this.editTextLabel;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editTextLabel");
        } else {
            textView2 = textView3;
        }
        textView2.setTypeface(com.disney.wdpro.support.font.a.h(getContext(), font));
    }

    public final void addFilter(@Nullable InputFilter filter) {
        InputFilter[] inputFilterArr = new InputFilter[getEditText().getFilters().length + 1];
        InputFilter[] filters = getEditText().getFilters();
        Intrinsics.checkNotNullExpressionValue(filters, "getFilters(...)");
        int i = 0;
        if (!(filters.length == 0)) {
            InputFilter[] filters2 = getEditText().getFilters();
            Intrinsics.checkNotNullExpressionValue(filters2, "getFilters(...)");
            int length = filters2.length;
            int i2 = 0;
            while (i < length) {
                inputFilterArr[i2] = filters2[i];
                i++;
                i2++;
            }
            i = i2;
        }
        inputFilterArr[i] = filter;
        getEditText().setFilters(inputFilterArr);
    }

    public HyperionAbstractFloatLabelTextField(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.errorBackgroundId = com.disney.wdpro.d.dpay_hyperion_input_box_error;
        this.isValid = true;
        this.defaultLeftPadding = 14;
        this.validators = new ArrayList();
        this.onFocusChangeListeners = new ArrayList();
        this.hintColor = androidx.core.content.a.getColor(getContext(), com.disney.wdpro.b.text_hint);
        this.defaultBackgroundId = com.disney.wdpro.d.dpay_hyperion_input_box_default;
        this.activeBackgroundId = com.disney.wdpro.d.dpay_hyperion_input_box_active;
        this.sixDp = e0.d(6.0f, getContext());
        getAttributes(attributeSet);
        if (isInEditMode()) {
            return;
        }
        initialize();
        attachListeners();
    }

    public HyperionAbstractFloatLabelTextField(@Nullable Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.errorBackgroundId = com.disney.wdpro.d.dpay_hyperion_input_box_error;
        this.isValid = true;
        this.defaultLeftPadding = 14;
        this.validators = new ArrayList();
        this.onFocusChangeListeners = new ArrayList();
        this.hintColor = androidx.core.content.a.getColor(getContext(), com.disney.wdpro.b.text_hint);
        this.defaultBackgroundId = com.disney.wdpro.d.dpay_hyperion_input_box_default;
        this.activeBackgroundId = com.disney.wdpro.d.dpay_hyperion_input_box_active;
        this.sixDp = e0.d(6.0f, getContext());
        getAttributes(attributeSet);
        if (isInEditMode()) {
            return;
        }
        attachListeners();
    }
}

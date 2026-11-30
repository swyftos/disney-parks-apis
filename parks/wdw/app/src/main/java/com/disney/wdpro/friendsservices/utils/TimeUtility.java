package com.disney.wdpro.friendsservices.utils;

import com.disney.wdpro.family_and_friends_ui.util.RecyclerViewConstantsForSection;
import com.google.common.base.o;
import com.google.common.base.s;
import com.google.common.collect.g2;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b{\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\t\u0010\nJ+\u0010\r\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\r\u001a\n \u0011*\u0004\u0018\u00010\u00040\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\r\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001d\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001e\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\bH\u0007¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\n \u0011*\u0004\u0018\u00010\u000f0\u000f2\u0006\u0010!\u001a\u00020\bH\u0007¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u0018H\u0007¢\u0006\u0004\b&\u0010'J!\u0010)\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b)\u0010*J\u001b\u0010)\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b)\u0010+J!\u0010,\u001a\n \u0011*\u0004\u0018\u00010\u00040\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\bH\u0007¢\u0006\u0004\b.\u0010 J!\u0010/\u001a\n \u0011*\u0004\u0018\u00010\u00040\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b/\u0010-J#\u00103\u001a\u0002022\b\u00100\u001a\u0004\u0018\u00010\u000f2\b\u00101\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b3\u00104J\u001f\u00103\u001a\u0002022\u0006\u00105\u001a\u00020\b2\u0006\u00106\u001a\u00020\bH\u0007¢\u0006\u0004\b3\u00107J'\u0010:\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u00108\u001a\u00020\u00182\u0006\u00109\u001a\u00020\u0018H\u0007¢\u0006\u0004\b:\u0010;J\u001f\u0010<\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u0018H\u0007¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b>\u0010?J!\u0010@\u001a\n \u0011*\u0004\u0018\u00010\u000f0\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b@\u0010?J#\u0010C\u001a\u00020\u00182\b\u0010A\u001a\u0004\u0018\u00010\u000f2\b\u0010B\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\bC\u0010DJ\u001f\u0010C\u001a\u00020\u00182\u0006\u0010A\u001a\u00020E2\u0006\u0010B\u001a\u00020EH\u0002¢\u0006\u0004\bC\u0010FJ'\u0010H\u001a\u0002022\u0006\u0010G\u001a\u0002022\u0006\u0010A\u001a\u00020E2\u0006\u0010B\u001a\u00020EH\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020\u00182\u0006\u0010J\u001a\u00020\u0018H\u0002¢\u0006\u0004\bK\u0010LJ\u001f\u0010N\u001a\n \u0011*\u0004\u0018\u00010E0E2\u0006\u0010M\u001a\u00020EH\u0007¢\u0006\u0004\bN\u0010OJ\u001f\u0010P\u001a\n \u0011*\u0004\u0018\u00010E0E2\u0006\u0010M\u001a\u00020EH\u0007¢\u0006\u0004\bP\u0010OJ\u0019\u0010Q\u001a\u00020\u00182\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\bQ\u0010RJ\u0017\u0010T\u001a\u0002022\u0006\u0010S\u001a\u00020\bH\u0007¢\u0006\u0004\bT\u0010UJ\u0017\u0010V\u001a\u0002022\u0006\u0010S\u001a\u00020\bH\u0007¢\u0006\u0004\bV\u0010UJ\u0017\u0010W\u001a\u0002022\u0006\u0010S\u001a\u00020\bH\u0007¢\u0006\u0004\bW\u0010UJ\u001f\u0010X\u001a\u00020\b2\u0006\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u000fH\u0007¢\u0006\u0004\bX\u0010YJ\u001f\u0010Z\u001a\n \u0011*\u0004\u0018\u00010\u00040\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\bZ\u0010-J\u0019\u0010[\u001a\u0002022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b[\u0010\\R\u0014\u0010]\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010_\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b_\u0010^R\u0014\u0010`\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b`\u0010^R\u0014\u0010a\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\ba\u0010^R\u0014\u0010b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bb\u0010^R\u0014\u0010c\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bc\u0010^R\u0014\u0010d\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bd\u0010^R\u0014\u0010e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\be\u0010^R\u0014\u0010f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bf\u0010^R\u0014\u0010g\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bg\u0010^R\u0014\u0010h\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bh\u0010^R\u0014\u0010i\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bi\u0010^R\u0014\u0010j\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bj\u0010^R\u0014\u0010k\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bk\u0010^R\u001f\u0010m\u001a\n \u0011*\u0004\u0018\u00010l0l8\u0006¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR\u001f\u0010q\u001a\n \u0011*\u0004\u0018\u00010l0l8\u0006¢\u0006\f\n\u0004\bq\u0010n\u001a\u0004\br\u0010pR\u0014\u0010s\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bs\u0010^R\u0014\u0010t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bt\u0010^R\u0014\u0010u\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bu\u0010^R\u0014\u0010v\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bv\u0010^R\u0014\u0010w\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bw\u0010^R\u0014\u0010x\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bx\u0010^R\u0014\u0010y\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\by\u0010^R\u0014\u0010z\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bz\u0010^R\u0014\u0010{\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b{\u0010^R\u0014\u0010|\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b|\u0010^R\u0014\u0010}\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b}\u0010^R\u0014\u0010~\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b~\u0010^R\u0014\u0010\u007f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u007f\u0010^R\u0016\u0010\u0080\u0001\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010^R\u0016\u0010\u0081\u0001\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010^R\u0016\u0010\u0082\u0001\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010^R\u0017\u0010\u0083\u0001\u001a\u00020\b8\u0006X\u0086T¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001e\u0010\u0088\u0001\u001a\u00020\u00148FX\u0087\u0004¢\u0006\u000f\u0012\u0005\b\u0087\u0001\u0010\u0003\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001e\u0010\u008b\u0001\u001a\u00020\u00148FX\u0087\u0004¢\u0006\u000f\u0012\u0005\b\u008a\u0001\u0010\u0003\u001a\u0006\b\u0089\u0001\u0010\u0086\u0001R\u001e\u0010\u008e\u0001\u001a\u00020\u00148FX\u0087\u0004¢\u0006\u000f\u0012\u0005\b\u008d\u0001\u0010\u0003\u001a\u0006\b\u008c\u0001\u0010\u0086\u0001R\u001e\u0010\u0091\u0001\u001a\u00020\u00148FX\u0087\u0004¢\u0006\u000f\u0012\u0005\b\u0090\u0001\u0010\u0003\u001a\u0006\b\u008f\u0001\u0010\u0086\u0001R\u001e\u0010\u0094\u0001\u001a\u00020\u00148FX\u0087\u0004¢\u0006\u000f\u0012\u0005\b\u0093\u0001\u0010\u0003\u001a\u0006\b\u0092\u0001\u0010\u0086\u0001R\u001e\u0010\u0097\u0001\u001a\u00020\u00148FX\u0087\u0004¢\u0006\u000f\u0012\u0005\b\u0096\u0001\u0010\u0003\u001a\u0006\b\u0095\u0001\u0010\u0086\u0001R\u001e\u0010\u009a\u0001\u001a\u00020\u00148FX\u0087\u0004¢\u0006\u000f\u0012\u0005\b\u0099\u0001\u0010\u0003\u001a\u0006\b\u0098\u0001\u0010\u0086\u0001R\u001e\u0010\u009d\u0001\u001a\u00020\u00148FX\u0087\u0004¢\u0006\u000f\u0012\u0005\b\u009c\u0001\u0010\u0003\u001a\u0006\b\u009b\u0001\u0010\u0086\u0001R\u001e\u0010 \u0001\u001a\u00020\u00148FX\u0087\u0004¢\u0006\u000f\u0012\u0005\b\u009f\u0001\u0010\u0003\u001a\u0006\b\u009e\u0001\u0010\u0086\u0001R\u001e\u0010£\u0001\u001a\u00020\u00148FX\u0087\u0004¢\u0006\u000f\u0012\u0005\b¢\u0001\u0010\u0003\u001a\u0006\b¡\u0001\u0010\u0086\u0001R\u001e\u0010¦\u0001\u001a\u00020\u00148FX\u0087\u0004¢\u0006\u000f\u0012\u0005\b¥\u0001\u0010\u0003\u001a\u0006\b¤\u0001\u0010\u0086\u0001R\u001e\u0010©\u0001\u001a\u00020\u00148FX\u0087\u0004¢\u0006\u000f\u0012\u0005\b¨\u0001\u0010\u0003\u001a\u0006\b§\u0001\u0010\u0086\u0001R\u001e\u0010¬\u0001\u001a\u00020\u00148FX\u0087\u0004¢\u0006\u000f\u0012\u0005\b«\u0001\u0010\u0003\u001a\u0006\bª\u0001\u0010\u0086\u0001R\u001e\u0010¯\u0001\u001a\u00020\u00148FX\u0087\u0004¢\u0006\u000f\u0012\u0005\b®\u0001\u0010\u0003\u001a\u0006\b\u00ad\u0001\u0010\u0086\u0001R\u001e\u0010²\u0001\u001a\u00020\u00148FX\u0087\u0004¢\u0006\u000f\u0012\u0005\b±\u0001\u0010\u0003\u001a\u0006\b°\u0001\u0010\u0086\u0001R\u001e\u0010µ\u0001\u001a\u00020\u00148FX\u0087\u0004¢\u0006\u000f\u0012\u0005\b´\u0001\u0010\u0003\u001a\u0006\b³\u0001\u0010\u0086\u0001R\u001e\u0010¸\u0001\u001a\u00020\u00148FX\u0087\u0004¢\u0006\u000f\u0012\u0005\b·\u0001\u0010\u0003\u001a\u0006\b¶\u0001\u0010\u0086\u0001R\u001e\u0010»\u0001\u001a\u00020\u00148FX\u0087\u0004¢\u0006\u000f\u0012\u0005\bº\u0001\u0010\u0003\u001a\u0006\b¹\u0001\u0010\u0086\u0001R\u001e\u0010¾\u0001\u001a\u00020\u00148FX\u0087\u0004¢\u0006\u000f\u0012\u0005\b½\u0001\u0010\u0003\u001a\u0006\b¼\u0001\u0010\u0086\u0001R\u001e\u0010Á\u0001\u001a\u00020\u00148FX\u0087\u0004¢\u0006\u000f\u0012\u0005\bÀ\u0001\u0010\u0003\u001a\u0006\b¿\u0001\u0010\u0086\u0001R\u001e\u0010Ä\u0001\u001a\u00020\u00148FX\u0087\u0004¢\u0006\u000f\u0012\u0005\bÃ\u0001\u0010\u0003\u001a\u0006\bÂ\u0001\u0010\u0086\u0001R\u001e\u0010Ç\u0001\u001a\u00020\u00148FX\u0087\u0004¢\u0006\u000f\u0012\u0005\bÆ\u0001\u0010\u0003\u001a\u0006\bÅ\u0001\u0010\u0086\u0001R\u001e\u0010Ê\u0001\u001a\u00020\u00148FX\u0087\u0004¢\u0006\u000f\u0012\u0005\bÉ\u0001\u0010\u0003\u001a\u0006\bÈ\u0001\u0010\u0086\u0001R\u001e\u0010Í\u0001\u001a\u00020\u00148FX\u0087\u0004¢\u0006\u000f\u0012\u0005\bÌ\u0001\u0010\u0003\u001a\u0006\bË\u0001\u0010\u0086\u0001R\u001e\u0010Ð\u0001\u001a\u00020\u00148FX\u0087\u0004¢\u0006\u000f\u0012\u0005\bÏ\u0001\u0010\u0003\u001a\u0006\bÎ\u0001\u0010\u0086\u0001R\u001e\u0010Ó\u0001\u001a\u00020\u00148FX\u0087\u0004¢\u0006\u000f\u0012\u0005\bÒ\u0001\u0010\u0003\u001a\u0006\bÑ\u0001\u0010\u0086\u0001R\u001e\u0010Ö\u0001\u001a\u00020\u00148FX\u0087\u0004¢\u0006\u000f\u0012\u0005\bÕ\u0001\u0010\u0003\u001a\u0006\bÔ\u0001\u0010\u0086\u0001R\u001e\u0010Ù\u0001\u001a\u00020\u00148FX\u0087\u0004¢\u0006\u000f\u0012\u0005\bØ\u0001\u0010\u0003\u001a\u0006\b×\u0001\u0010\u0086\u0001R\u001e\u0010Ü\u0001\u001a\u00020\u00148FX\u0087\u0004¢\u0006\u000f\u0012\u0005\bÛ\u0001\u0010\u0003\u001a\u0006\bÚ\u0001\u0010\u0086\u0001R\u001e\u0010à\u0001\u001a\u00020\u000f8FX\u0087\u0004¢\u0006\u000f\u0012\u0005\bß\u0001\u0010\u0003\u001a\u0006\bÝ\u0001\u0010Þ\u0001R\u001e\u0010ã\u0001\u001a\u00020\u000f8FX\u0087\u0004¢\u0006\u000f\u0012\u0005\bâ\u0001\u0010\u0003\u001a\u0006\bá\u0001\u0010Þ\u0001R\u001e\u0010ç\u0001\u001a\u00020E8FX\u0087\u0004¢\u0006\u000f\u0012\u0005\bæ\u0001\u0010\u0003\u001a\u0006\bä\u0001\u0010å\u0001R%\u0010ì\u0001\u001a\t\u0012\u0004\u0012\u00020\u000f0è\u00018FX\u0087\u0004¢\u0006\u000f\u0012\u0005\bë\u0001\u0010\u0003\u001a\u0006\bé\u0001\u0010ê\u0001¨\u0006í\u0001"}, d2 = {"Lcom/disney/wdpro/friendsservices/utils/TimeUtility;", "", "<init>", "()V", "", "time", "dateFormat", "timezone", "", "convertToUnixTimestamp", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)J", "dateString", "outFormat", "formatDate", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/Date;", "date", "kotlin.jvm.PlatformType", "(Ljava/util/Date;Ljava/lang/String;)Ljava/lang/String;", "pattern", "Ljava/text/SimpleDateFormat;", "createOrlandoFormatter", "(Ljava/lang/String;)Ljava/text/SimpleDateFormat;", "timeInMillis", "", "getMinuteOfDay", "(J)I", "days", "(I)J", "hours", "minutes", "seconds", "(J)J", "miliseconds", "getOrlandoDate", "(J)Ljava/util/Date;", "unroundedDate", "roundUnit", "roundToMinutes", "(JI)Ljava/util/Date;", "formatter", "parse", "(Ljava/text/SimpleDateFormat;Ljava/lang/String;)Ljava/util/Date;", "(Ljava/lang/String;)Ljava/util/Date;", "format", "(Ljava/util/Date;)Ljava/lang/String;", "getCloserHour", "getShortDateInOrlando", "date1", "date2", "", "isSameDay", "(Ljava/util/Date;Ljava/util/Date;)Z", "time1", "time2", "(JJ)Z", "unit", "value", "addToDate", "(Ljava/util/Date;II)Ljava/util/Date;", "addDaystoDate", "(Ljava/util/Date;I)Ljava/util/Date;", "trimTime", "(Ljava/util/Date;)Ljava/util/Date;", "trimToHourAndMinute", "startDate", "endDate", "daysBetween", "(Ljava/util/Date;Ljava/util/Date;)I", "Ljava/util/Calendar;", "(Ljava/util/Calendar;Ljava/util/Calendar;)I", "forward", "hasDaysBetween", "(ZLjava/util/Calendar;Ljava/util/Calendar;)Z", "fieldAccuracy", "getFieldIndex", "(I)I", "calendar", "getFirstDayOfWeek", "(Ljava/util/Calendar;)Ljava/util/Calendar;", "getLastDayOfWeek", "getDayOfTheWeek", "(Ljava/util/Date;)I", "checkThisDate", "isTodayInOrlandoTime", "(J)Z", "isToday", "isYesterday", "getDateDiffInMinutes", "(Ljava/util/Date;Ljava/util/Date;)J", "getPresentationDayName", "isTomorrow", "(Ljava/util/Date;)Z", "CHARACTER_SERVICE_TIME_FORMAT", "Ljava/lang/String;", "DISPLAY_DATE_PATTERN", "DISPLAY_SHORT_DATE_PATTERN", "SF_TIMESTAMP", "CHANGE_FP_TIME_FORMATTER", "MONTH_DAY_YEAR", "SHORT_MONTH_DAY_YEAR", "MONTH_DAY", "SHORT_TIME", "SHORT_TIME_2_HOUR_DIGIT", "SHORT_DATE_PATTERN", "SERVICE_YEAR_MONTH_DAY", "SERVICE_TIME", "TWENTY_FOUR_HOURS_FORMAT", "Ljava/util/TimeZone;", "ORLANDO_TIME_ZONE", "Ljava/util/TimeZone;", "getORLANDO_TIME_ZONE", "()Ljava/util/TimeZone;", "GMT_TIME_ZONE", "getGMT_TIME_ZONE", "DEFAULT_TIME_FORMAT", "LONG_DATE_FORMAT", "MED_DATE_FORMAT", "LONG_DATE_TIME_FORMAT", "LAST_UPDATED_FORMAT_DATE", "LAST_UPDATED_FORMAT_TIME", "FULL_LONG_TIME_FORMAT", "FULL_LONG_DATE_TIME_FORMAT", "FULL_LONG_DATE_TIME_TITLE_FORMAT", "TICKET_DISPLAY_TARGET_FORMAT", "SCHEDULE_LONG_DATE_TIME_FORMAT", "RESERVATION_DINING_TIME_FORMAT", "ITINERARY_SERVICE_TIME_FORMAT", "SHORT_DAY_NAME", "TODAY", "TOMORROW", "NO_EXPIRE", "J", "getDefaultFormatter", "()Ljava/text/SimpleDateFormat;", "getDefaultFormatter$annotations", "defaultFormatter", "getDateFormatter", "getDateFormatter$annotations", "dateFormatter", "getShortMonthDateFormatter", "getShortMonthDateFormatter$annotations", "shortMonthDateFormatter", "getDateFormatterFromService", "getDateFormatterFromService$annotations", "dateFormatterFromService", "getFullDateFormatter", "getFullDateFormatter$annotations", "fullDateFormatter", "getShortTimeFormatter", "getShortTimeFormatter$annotations", "shortTimeFormatter", "getTwentyFourHoursTimeFormatter", "getTwentyFourHoursTimeFormatter$annotations", "twentyFourHoursTimeFormatter", "getShortTimeWith2HourDigitFormatter", "getShortTimeWith2HourDigitFormatter$annotations", "shortTimeWith2HourDigitFormatter", "getCharacterServiceTimeFormatter", "getCharacterServiceTimeFormatter$annotations", "characterServiceTimeFormatter", "getShortDateFormatter", "getShortDateFormatter$annotations", "shortDateFormatter", "getMedDateFormatter", "getMedDateFormatter$annotations", "medDateFormatter", "getServiceDateFormatter", "getServiceDateFormatter$annotations", "serviceDateFormatter", "getServiceTimeFormatter", "getServiceTimeFormatter$annotations", "serviceTimeFormatter", "getDefaultTimeFormatter", "getDefaultTimeFormatter$annotations", "defaultTimeFormatter", "getLongTimeFormatter", "getLongTimeFormatter$annotations", "longTimeFormatter", "getFullLongTimeFormatter", "getFullLongTimeFormatter$annotations", "fullLongTimeFormatter", "getSFTimeStampFormatter", "getSFTimeStampFormatter$annotations", "sFTimeStampFormatter", "getChangeFpTimeStampFormatter", "getChangeFpTimeStampFormatter$annotations", "changeFpTimeStampFormatter", "getLongDateTimeFormatter", "getLongDateTimeFormatter$annotations", "longDateTimeFormatter", "getLastUpdatedDateFormatter", "getLastUpdatedDateFormatter$annotations", "lastUpdatedDateFormatter", "getLastUpdatedTimeFormatter", "getLastUpdatedTimeFormatter$annotations", "lastUpdatedTimeFormatter", "getFullLongDateTimeTitleFormatter", "getFullLongDateTimeTitleFormatter$annotations", "fullLongDateTimeTitleFormatter", "getDisplayDateFormatterUSLocale", "getDisplayDateFormatterUSLocale$annotations", "displayDateFormatterUSLocale", "getDisplayShortDateFormatterUSLocale", "getDisplayShortDateFormatterUSLocale$annotations", "displayShortDateFormatterUSLocale", "getTicketTargetFormatter", "getTicketTargetFormatter$annotations", "ticketTargetFormatter", "getFullLongDateTimeFormatter", "getFullLongDateTimeFormatter$annotations", "fullLongDateTimeFormatter", "getDiningReservationTimeFormatter", "getDiningReservationTimeFormatter$annotations", "diningReservationTimeFormatter", "getShortDayNameFormatter", "getShortDayNameFormatter$annotations", "shortDayNameFormatter", "getGMTServiceDateFormatter", "getGMTServiceDateFormatter$annotations", "gMTServiceDateFormatter", "getNowInOrlando", "()Ljava/util/Date;", "getNowInOrlando$annotations", "nowInOrlando", "getNowInOrlandoTrimmed", "getNowInOrlandoTrimmed$annotations", "nowInOrlandoTrimmed", "getOrlandoCalendar", "()Ljava/util/Calendar;", "getOrlandoCalendar$annotations", "orlandoCalendar", "Lcom/google/common/collect/g2;", "getNewDateOrderingInstance", "()Lcom/google/common/collect/g2;", "getNewDateOrderingInstance$annotations", "newDateOrderingInstance", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimeUtility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeUtility.kt\ncom/disney/wdpro/friendsservices/utils/TimeUtility\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,676:1\n1#2:677\n*E\n"})
public final class TimeUtility {

    @NotNull
    public static final String CHANGE_FP_TIME_FORMATTER = "yyyy-MM-dd'T'HH:mm:ssZ";

    @NotNull
    public static final String CHARACTER_SERVICE_TIME_FORMAT = "HH:mm:ss";

    @NotNull
    public static final String DEFAULT_TIME_FORMAT = "h:mm aaa";

    @NotNull
    public static final String DISPLAY_DATE_PATTERN = "EEEE, MMM d";

    @NotNull
    public static final String DISPLAY_SHORT_DATE_PATTERN = "EEE MMM dd";

    @NotNull
    public static final String FULL_LONG_DATE_TIME_FORMAT = "EEEE, MMMM dd, yyyy h:mm aa";

    @NotNull
    public static final String FULL_LONG_DATE_TIME_TITLE_FORMAT = "cccc, MMM dd, yyyy";

    @NotNull
    public static final String FULL_LONG_TIME_FORMAT = "EEEE, MMMM dd, yyyy";

    @NotNull
    public static final String ITINERARY_SERVICE_TIME_FORMAT = "yyyy-MM-dd'T'kk:mm:ss'Z'";

    @NotNull
    public static final String LAST_UPDATED_FORMAT_DATE = "MMM d";

    @NotNull
    public static final String LAST_UPDATED_FORMAT_TIME = "h:mm a";

    @NotNull
    public static final String LONG_DATE_FORMAT = "EEE, MMM d, yyyy";

    @NotNull
    public static final String LONG_DATE_TIME_FORMAT = "MM/dd/yyyy HH:mm:ss";

    @NotNull
    public static final String MED_DATE_FORMAT = "EEEE, MMMM d";

    @NotNull
    public static final String MONTH_DAY = "MMMM d";

    @NotNull
    public static final String MONTH_DAY_YEAR = "MMMM d, yyyy";
    public static final long NO_EXPIRE = 0;

    @NotNull
    public static final String RESERVATION_DINING_TIME_FORMAT = "yyyy-MM-dd'T'HH:mm:ss";

    @NotNull
    public static final String SCHEDULE_LONG_DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss";

    @NotNull
    public static final String SERVICE_TIME = "HH:mm:ss";

    @NotNull
    public static final String SERVICE_YEAR_MONTH_DAY = "yyyy-MM-dd";

    @NotNull
    public static final String SF_TIMESTAMP = "yyyy-MM-dd'T'HH:mm:ss'Z'";

    @NotNull
    public static final String SHORT_DATE_PATTERN = "MMM dd";

    @NotNull
    public static final String SHORT_DAY_NAME = "EEE";

    @NotNull
    public static final String SHORT_MONTH_DAY_YEAR = "MMM d, yyyy";

    @NotNull
    public static final String SHORT_TIME = "h:mm a";

    @NotNull
    public static final String SHORT_TIME_2_HOUR_DIGIT = "hh:mm a";

    @NotNull
    public static final String TICKET_DISPLAY_TARGET_FORMAT = "MMM dd, yyyy";

    @NotNull
    public static final String TODAY = "Today";

    @NotNull
    public static final String TOMORROW = "Tomorrow";

    @NotNull
    public static final String TWENTY_FOUR_HOURS_FORMAT = "HH:mm";

    @NotNull
    public static final TimeUtility INSTANCE = new TimeUtility();
    private static final TimeZone ORLANDO_TIME_ZONE = TimeZone.getTimeZone("America/New_York");
    private static final TimeZone GMT_TIME_ZONE = TimeZone.getTimeZone("GMT");

    private TimeUtility() {
    }

    @Deprecated(message = "")
    @JvmStatic
    @NotNull
    public static final Date addDaystoDate(@NotNull Date date, int days) {
        Intrinsics.checkNotNullParameter(date, "date");
        return addToDate(date, 5, days);
    }

    @JvmStatic
    @NotNull
    public static final Date addToDate(@NotNull Date date, int unit, int value) {
        Intrinsics.checkNotNullParameter(date, "date");
        Calendar orlandoCalendar = getOrlandoCalendar();
        orlandoCalendar.setTime(date);
        orlandoCalendar.add(unit, value);
        Date time = orlandoCalendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return time;
    }

    @JvmStatic
    public static final long convertToUnixTimestamp(@Nullable String time, @Nullable String dateFormat, @Nullable String timezone) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(dateFormat, Locale.US);
        simpleDateFormat.setTimeZone(TextUtils.isEmpty(timezone) ? TimeZone.getDefault() : TimeZone.getTimeZone(timezone));
        try {
            return simpleDateFormat.parse(time).getTime() / ((long) RecyclerViewConstantsForSection.BASE_RECEIVED_INVITATIONS_SECTION);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    private final SimpleDateFormat createOrlandoFormatter(String pattern) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, Locale.US);
        simpleDateFormat.setTimeZone(ORLANDO_TIME_ZONE);
        return simpleDateFormat;
    }

    @JvmStatic
    public static final long days(int days) {
        return hours(days * 24);
    }

    @JvmStatic
    public static final int daysBetween(@Nullable Date startDate, @Nullable Date endDate) {
        TimeUtility timeUtility = INSTANCE;
        Calendar orlandoCalendar = getOrlandoCalendar();
        orlandoCalendar.setTime(startDate);
        Calendar orlandoCalendar2 = getOrlandoCalendar();
        orlandoCalendar2.setTime(endDate);
        Unit unit = Unit.INSTANCE;
        return timeUtility.daysBetween(orlandoCalendar, orlandoCalendar2);
    }

    @JvmStatic
    public static final String format(@Nullable Date date) {
        return getServiceDateFormatter().format(date);
    }

    @JvmStatic
    @NotNull
    public static final String formatDate(@NotNull String dateString, @Nullable String dateFormat, @Nullable String outFormat) {
        Intrinsics.checkNotNullParameter(dateString, "dateString");
        s.s(dateString);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(dateFormat, locale);
        TimeZone timeZone = ORLANDO_TIME_ZONE;
        simpleDateFormat.setTimeZone(timeZone);
        try {
            Date date = simpleDateFormat.parse(dateString);
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(outFormat, locale);
            simpleDateFormat2.setTimeZone(timeZone);
            String str = simpleDateFormat2.format(date);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        } catch (ParseException unused) {
            return dateString;
        }
    }

    @NotNull
    public static final SimpleDateFormat getChangeFpTimeStampFormatter() {
        return INSTANCE.createOrlandoFormatter(CHANGE_FP_TIME_FORMATTER);
    }

    @JvmStatic
    public static /* synthetic */ void getChangeFpTimeStampFormatter$annotations() {
    }

    @NotNull
    public static final SimpleDateFormat getCharacterServiceTimeFormatter() {
        return INSTANCE.createOrlandoFormatter("HH:mm:ss");
    }

    @JvmStatic
    public static /* synthetic */ void getCharacterServiceTimeFormatter$annotations() {
    }

    @JvmStatic
    public static final long getCloserHour(long time) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(time);
        calendar.add(11, 1);
        calendar.set(12, 0);
        return calendar.getTimeInMillis();
    }

    @JvmStatic
    public static final long getDateDiffInMinutes(@NotNull Date date1, @NotNull Date date2) {
        Intrinsics.checkNotNullParameter(date1, "date1");
        Intrinsics.checkNotNullParameter(date2, "date2");
        return TimeUnit.MILLISECONDS.toMinutes(date1.getTime() - date2.getTime());
    }

    @NotNull
    public static final SimpleDateFormat getDateFormatter() {
        return new SimpleDateFormat(MONTH_DAY_YEAR, Locale.US);
    }

    @JvmStatic
    public static /* synthetic */ void getDateFormatter$annotations() {
    }

    @NotNull
    public static final SimpleDateFormat getDateFormatterFromService() {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.US);
    }

    @JvmStatic
    public static /* synthetic */ void getDateFormatterFromService$annotations() {
    }

    @JvmStatic
    public static final int getDayOfTheWeek(@Nullable Date date) {
        if (date == null) {
            return 0;
        }
        Calendar orlandoCalendar = getOrlandoCalendar();
        orlandoCalendar.setTime(date);
        return orlandoCalendar.get(7);
    }

    @NotNull
    public static final SimpleDateFormat getDefaultFormatter() {
        return getFullDateFormatter();
    }

    @JvmStatic
    public static /* synthetic */ void getDefaultFormatter$annotations() {
    }

    @NotNull
    public static final SimpleDateFormat getDefaultTimeFormatter() {
        return INSTANCE.createOrlandoFormatter(DEFAULT_TIME_FORMAT);
    }

    @JvmStatic
    public static /* synthetic */ void getDefaultTimeFormatter$annotations() {
    }

    @NotNull
    public static final SimpleDateFormat getDiningReservationTimeFormatter() {
        return INSTANCE.createOrlandoFormatter(RESERVATION_DINING_TIME_FORMAT);
    }

    @JvmStatic
    public static /* synthetic */ void getDiningReservationTimeFormatter$annotations() {
    }

    @NotNull
    public static final SimpleDateFormat getDisplayDateFormatterUSLocale() {
        return INSTANCE.createOrlandoFormatter(DISPLAY_DATE_PATTERN);
    }

    @JvmStatic
    public static /* synthetic */ void getDisplayDateFormatterUSLocale$annotations() {
    }

    @NotNull
    public static final SimpleDateFormat getDisplayShortDateFormatterUSLocale() {
        return INSTANCE.createOrlandoFormatter(DISPLAY_SHORT_DATE_PATTERN);
    }

    @JvmStatic
    public static /* synthetic */ void getDisplayShortDateFormatterUSLocale$annotations() {
    }

    private final int getFieldIndex(int fieldAccuracy) {
        if (fieldAccuracy == 0) {
            return 5;
        }
        if (fieldAccuracy == 1) {
            return 11;
        }
        if (fieldAccuracy == 2) {
            return 12;
        }
        if (fieldAccuracy != 3) {
            return fieldAccuracy != 4 ? 5 : 14;
        }
        return 13;
    }

    @JvmStatic
    public static final Calendar getFirstDayOfWeek(@NotNull Calendar calendar) {
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(calendar.getTime());
        calendar2.set(7, calendar.getFirstDayOfWeek());
        return calendar2;
    }

    @NotNull
    public static final SimpleDateFormat getFullDateFormatter() {
        return INSTANCE.createOrlandoFormatter(MONTH_DAY_YEAR);
    }

    @JvmStatic
    public static /* synthetic */ void getFullDateFormatter$annotations() {
    }

    @NotNull
    public static final SimpleDateFormat getFullLongDateTimeFormatter() {
        return INSTANCE.createOrlandoFormatter(FULL_LONG_DATE_TIME_FORMAT);
    }

    @JvmStatic
    public static /* synthetic */ void getFullLongDateTimeFormatter$annotations() {
    }

    @NotNull
    public static final SimpleDateFormat getFullLongDateTimeTitleFormatter() {
        return INSTANCE.createOrlandoFormatter(FULL_LONG_DATE_TIME_TITLE_FORMAT);
    }

    @JvmStatic
    public static /* synthetic */ void getFullLongDateTimeTitleFormatter$annotations() {
    }

    @NotNull
    public static final SimpleDateFormat getFullLongTimeFormatter() {
        return INSTANCE.createOrlandoFormatter(FULL_LONG_TIME_FORMAT);
    }

    @JvmStatic
    public static /* synthetic */ void getFullLongTimeFormatter$annotations() {
    }

    @NotNull
    public static final SimpleDateFormat getGMTServiceDateFormatter() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        simpleDateFormat.setTimeZone(GMT_TIME_ZONE);
        return simpleDateFormat;
    }

    @JvmStatic
    public static /* synthetic */ void getGMTServiceDateFormatter$annotations() {
    }

    @JvmStatic
    public static final Calendar getLastDayOfWeek(@NotNull Calendar calendar) {
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        Calendar firstDayOfWeek = getFirstDayOfWeek(calendar);
        firstDayOfWeek.add(5, 6);
        return firstDayOfWeek;
    }

    @NotNull
    public static final SimpleDateFormat getLastUpdatedDateFormatter() {
        return new SimpleDateFormat(LAST_UPDATED_FORMAT_DATE, Locale.US);
    }

    @JvmStatic
    public static /* synthetic */ void getLastUpdatedDateFormatter$annotations() {
    }

    @NotNull
    public static final SimpleDateFormat getLastUpdatedTimeFormatter() {
        return new SimpleDateFormat("h:mm a", Locale.US);
    }

    @JvmStatic
    public static /* synthetic */ void getLastUpdatedTimeFormatter$annotations() {
    }

    @NotNull
    public static final SimpleDateFormat getLongDateTimeFormatter() {
        return INSTANCE.createOrlandoFormatter(LONG_DATE_TIME_FORMAT);
    }

    @JvmStatic
    public static /* synthetic */ void getLongDateTimeFormatter$annotations() {
    }

    @NotNull
    public static final SimpleDateFormat getLongTimeFormatter() {
        return INSTANCE.createOrlandoFormatter(LONG_DATE_FORMAT);
    }

    @JvmStatic
    public static /* synthetic */ void getLongTimeFormatter$annotations() {
    }

    @NotNull
    public static final SimpleDateFormat getMedDateFormatter() {
        return INSTANCE.createOrlandoFormatter(MED_DATE_FORMAT);
    }

    @JvmStatic
    public static /* synthetic */ void getMedDateFormatter$annotations() {
    }

    @JvmStatic
    public static final int getMinuteOfDay(long timeInMillis) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(timeInMillis);
        return (calendar.get(11) * 60) + calendar.get(12);
    }

    @NotNull
    public static final g2<Date> getNewDateOrderingInstance() {
        return new g2<Date>() { // from class: com.disney.wdpro.friendsservices.utils.TimeUtility$newDateOrderingInstance$1
            public int compare(Date left, Date right) {
                if (left == null) {
                    return -1;
                }
                if (right == null) {
                    return 1;
                }
                return left.compareTo(right);
            }
        };
    }

    @JvmStatic
    public static /* synthetic */ void getNewDateOrderingInstance$annotations() {
    }

    @NotNull
    public static final Date getNowInOrlando() {
        Date time = Calendar.getInstance(ORLANDO_TIME_ZONE).getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return time;
    }

    @JvmStatic
    public static /* synthetic */ void getNowInOrlando$annotations() {
    }

    @NotNull
    public static final Date getNowInOrlandoTrimmed() {
        Calendar calendar = Calendar.getInstance(ORLANDO_TIME_ZONE);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Date time = calendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return time;
    }

    @JvmStatic
    public static /* synthetic */ void getNowInOrlandoTrimmed$annotations() {
    }

    @NotNull
    public static final Calendar getOrlandoCalendar() {
        Calendar calendar = Calendar.getInstance(ORLANDO_TIME_ZONE);
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        return calendar;
    }

    @JvmStatic
    public static /* synthetic */ void getOrlandoCalendar$annotations() {
    }

    @JvmStatic
    public static final Date getOrlandoDate(long miliseconds) {
        Calendar calendar = Calendar.getInstance(ORLANDO_TIME_ZONE);
        calendar.setTimeInMillis(miliseconds);
        return calendar.getTime();
    }

    @JvmStatic
    public static final String getPresentationDayName(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        if (isSameDay(date, getNowInOrlando())) {
            return TODAY;
        }
        return isTomorrow(date) ? TOMORROW : getShortDayNameFormatter().format(Long.valueOf(date.getTime()));
    }

    @NotNull
    public static final SimpleDateFormat getSFTimeStampFormatter() {
        return INSTANCE.createOrlandoFormatter(SF_TIMESTAMP);
    }

    @JvmStatic
    public static /* synthetic */ void getSFTimeStampFormatter$annotations() {
    }

    @NotNull
    public static final SimpleDateFormat getServiceDateFormatter() {
        return INSTANCE.createOrlandoFormatter("yyyy-MM-dd");
    }

    @JvmStatic
    public static /* synthetic */ void getServiceDateFormatter$annotations() {
    }

    @NotNull
    public static final SimpleDateFormat getServiceTimeFormatter() {
        return INSTANCE.createOrlandoFormatter("HH:mm:ss");
    }

    @JvmStatic
    public static /* synthetic */ void getServiceTimeFormatter$annotations() {
    }

    @NotNull
    public static final SimpleDateFormat getShortDateFormatter() {
        return INSTANCE.createOrlandoFormatter(MONTH_DAY);
    }

    @JvmStatic
    public static /* synthetic */ void getShortDateFormatter$annotations() {
    }

    @JvmStatic
    public static final String getShortDateInOrlando(@Nullable Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(SHORT_DATE_PATTERN, Locale.US);
        simpleDateFormat.setTimeZone(ORLANDO_TIME_ZONE);
        return simpleDateFormat.format(date);
    }

    @NotNull
    public static final SimpleDateFormat getShortDayNameFormatter() {
        return INSTANCE.createOrlandoFormatter(SHORT_DAY_NAME);
    }

    @JvmStatic
    public static /* synthetic */ void getShortDayNameFormatter$annotations() {
    }

    @NotNull
    public static final SimpleDateFormat getShortMonthDateFormatter() {
        return new SimpleDateFormat(SHORT_MONTH_DAY_YEAR, Locale.US);
    }

    @JvmStatic
    public static /* synthetic */ void getShortMonthDateFormatter$annotations() {
    }

    @NotNull
    public static final SimpleDateFormat getShortTimeFormatter() {
        return INSTANCE.createOrlandoFormatter("h:mm a");
    }

    @JvmStatic
    public static /* synthetic */ void getShortTimeFormatter$annotations() {
    }

    @NotNull
    public static final SimpleDateFormat getShortTimeWith2HourDigitFormatter() {
        return INSTANCE.createOrlandoFormatter(SHORT_TIME_2_HOUR_DIGIT);
    }

    @JvmStatic
    public static /* synthetic */ void getShortTimeWith2HourDigitFormatter$annotations() {
    }

    @NotNull
    public static final SimpleDateFormat getTicketTargetFormatter() {
        return INSTANCE.createOrlandoFormatter(TICKET_DISPLAY_TARGET_FORMAT);
    }

    @JvmStatic
    public static /* synthetic */ void getTicketTargetFormatter$annotations() {
    }

    @NotNull
    public static final SimpleDateFormat getTwentyFourHoursTimeFormatter() {
        return INSTANCE.createOrlandoFormatter(TWENTY_FOUR_HOURS_FORMAT);
    }

    @JvmStatic
    public static /* synthetic */ void getTwentyFourHoursTimeFormatter$annotations() {
    }

    private final boolean hasDaysBetween(boolean forward, Calendar startDate, Calendar endDate) {
        if (forward && startDate.before(endDate)) {
            return true;
        }
        return !forward && endDate.before(startDate);
    }

    @JvmStatic
    public static final long hours(int hours) {
        return minutes(hours * 60);
    }

    @JvmStatic
    public static final boolean isSameDay(@Nullable Date date1, @Nullable Date date2) {
        return (date1 == null || date2 == null) ? o.a(date1, date2) : isSameDay(date1.getTime(), date2.getTime());
    }

    @JvmStatic
    public static final boolean isToday(long checkThisDate) {
        return isSameDay(checkThisDate, Calendar.getInstance().getTime().getTime());
    }

    @JvmStatic
    public static final boolean isTodayInOrlandoTime(long checkThisDate) {
        return isSameDay(checkThisDate, getNowInOrlando().getTime());
    }

    @JvmStatic
    public static final boolean isTomorrow(@Nullable Date date) {
        if (date != null) {
            Calendar orlandoCalendar = getOrlandoCalendar();
            orlandoCalendar.setTime(date);
            Calendar orlandoCalendar2 = getOrlandoCalendar();
            orlandoCalendar2.add(5, 1);
            if (orlandoCalendar.get(1) == orlandoCalendar2.get(1) && orlandoCalendar.get(6) == orlandoCalendar2.get(6)) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean isYesterday(long checkThisDate) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, -1);
        return isSameDay(checkThisDate, calendar.getTime().getTime());
    }

    @JvmStatic
    public static final long minutes(int minutes) {
        return seconds(minutes * 60);
    }

    @JvmStatic
    @NotNull
    public static final Date parse(@NotNull SimpleDateFormat formatter, @Nullable String date) {
        Intrinsics.checkNotNullParameter(formatter, "formatter");
        try {
            Date date2 = formatter.parse(date);
            Intrinsics.checkNotNull(date2);
            return date2;
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    @JvmStatic
    @NotNull
    public static final Date roundToMinutes(long unroundedDate, int roundUnit) {
        Calendar orlandoCalendar = getOrlandoCalendar();
        orlandoCalendar.setTime(new Date(unroundedDate));
        int i = orlandoCalendar.get(12) % roundUnit;
        orlandoCalendar.add(12, i <= 10 ? roundUnit - i : roundUnit + (roundUnit - i));
        orlandoCalendar.set(13, 0);
        orlandoCalendar.set(14, 0);
        Date time = orlandoCalendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return time;
    }

    @JvmStatic
    public static final long seconds(long seconds) {
        return seconds * ((long) RecyclerViewConstantsForSection.BASE_RECEIVED_INVITATIONS_SECTION);
    }

    @JvmStatic
    @NotNull
    public static final Date trimTime(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar orlandoCalendar = getOrlandoCalendar();
        orlandoCalendar.set(1, calendar.get(1));
        orlandoCalendar.set(2, calendar.get(2));
        orlandoCalendar.set(5, calendar.get(5));
        orlandoCalendar.set(11, 0);
        orlandoCalendar.set(12, 0);
        orlandoCalendar.set(13, 0);
        orlandoCalendar.set(14, 0);
        Date time = orlandoCalendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return time;
    }

    @JvmStatic
    public static final Date trimToHourAndMinute(@Nullable Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(1, 0);
        calendar.set(2, 0);
        calendar.set(5, 1);
        return calendar.getTime();
    }

    public final TimeZone getGMT_TIME_ZONE() {
        return GMT_TIME_ZONE;
    }

    public final TimeZone getORLANDO_TIME_ZONE() {
        return ORLANDO_TIME_ZONE;
    }

    @JvmStatic
    public static final boolean isSameDay(long time1, long time2) {
        Calendar orlandoCalendar = getOrlandoCalendar();
        orlandoCalendar.setTimeInMillis(time1);
        Calendar orlandoCalendar2 = getOrlandoCalendar();
        orlandoCalendar2.setTimeInMillis(time2);
        return orlandoCalendar.get(1) == orlandoCalendar2.get(1) && orlandoCalendar.get(6) == orlandoCalendar2.get(6);
    }

    @JvmStatic
    @Nullable
    public static final Date parse(@Nullable String dateString) {
        try {
            return getServiceDateFormatter().parse(dateString);
        } catch (ParseException unused) {
            return null;
        }
    }

    private final int daysBetween(Calendar startDate, Calendar endDate) {
        boolean zBefore = startDate.before(endDate);
        int i = zBefore ? 1 : -1;
        Object objClone = startDate.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar = (Calendar) objClone;
        int i2 = 0;
        int i3 = 4;
        while (hasDaysBetween(zBefore, calendar, endDate)) {
            int fieldIndex = getFieldIndex(i3);
            int i4 = calendar.get(5);
            calendar.add(fieldIndex, i);
            if (i4 != calendar.get(5)) {
                i2 += i;
            } else if (calendar.get(fieldIndex) == endDate.get(fieldIndex)) {
                i3--;
            }
        }
        return i2;
    }

    @JvmStatic
    public static final String formatDate(@Nullable Date date, @Nullable String dateFormat) {
        return INSTANCE.createOrlandoFormatter(dateFormat).format(date);
    }
}

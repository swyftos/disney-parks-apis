package com.disney.wdpro.paymentsui.utils;

import android.content.Context;
import com.disney.wdpro.payments.models.Address;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.Content;
import com.disney.wdpro.payments.models.DescriptorType;
import com.disney.wdpro.payments.models.FraudParameter;
import com.disney.wdpro.payments.models.Session;
import com.disney.wdpro.payments.models.SubContent.AddressData;
import com.disney.wdpro.payments.models.SubContent.ContentCopyData;
import com.disney.wdpro.payments.models.SubContent.Country;
import com.disney.wdpro.payments.models.SubContent.ValidationItem;
import com.disney.wdpro.payments.models.SubContent.ValidationObj;
import com.disney.wdpro.payments.models.SubContent.ValidationRules;
import com.disney.wdpro.payments.models.SubContent.ValidationSet;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.photopass_plus.activities.PhotoPassPlusActivityWDW;
import com.microblink.blinkcard.MicroblinkSDK;
import com.microblink.blinkcard.entities.recognizers.blinkcard.BlinkCardRecognizer;
import com.microblink.blinkcard.hardware.camera.CameraType;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b \bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\fJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0003J\r\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0003J\u0015\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0013J\u0015\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b \u0010\u001fJ\u0015\u0010!\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b!\u0010\u001fJ\u0015\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b'\u0010\bJ\u0017\u0010(\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b(\u0010\bJ\u0017\u0010)\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b)\u0010\bJ\u0017\u0010*\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b*\u0010\bJ\u0017\u0010,\u001a\u00020\u00062\b\u0010+\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b,\u0010\bJ\u0017\u0010-\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b-\u0010.J!\u00102\u001a\u00020\u00062\b\u0010/\u001a\u0004\u0018\u00010\u00042\b\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\u00062\b\u00105\u001a\u0004\u0018\u000104¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\u00062\b\u0010/\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b8\u0010\bJ\u0015\u00109\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b9\u0010\bJ\u0015\u0010:\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b:\u0010\bJ\u0015\u0010<\u001a\u00020\u00062\u0006\u0010;\u001a\u000204¢\u0006\u0004\b<\u00107J#\u0010?\u001a\u00020\u00062\u0006\u0010;\u001a\u0002042\f\u0010>\u001a\b\u0012\u0004\u0012\u0002040=¢\u0006\u0004\b?\u0010@J\u0015\u0010A\u001a\u00020\u00062\u0006\u0010;\u001a\u000204¢\u0006\u0004\bA\u00107J\u0015\u0010B\u001a\u00020\u00062\u0006\u0010;\u001a\u000204¢\u0006\u0004\bB\u00107J\u0015\u0010C\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0004¢\u0006\u0004\bC\u0010\bJ\u0017\u0010C\u001a\u00020\u00062\b\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\u00062\b\u0010E\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bF\u0010\bJ\u001d\u0010I\u001a\u00020\u00062\u0006\u0010G\u001a\u00020\u00042\u0006\u0010H\u001a\u00020\u0004¢\u0006\u0004\bI\u0010JJ\u0017\u0010I\u001a\u00020\u00062\b\u0010K\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bI\u0010\bJ\u001f\u0010N\u001a\u00020\u00062\b\u0010L\u001a\u0004\u0018\u00010\u00042\u0006\u0010M\u001a\u00020\u0006¢\u0006\u0004\bN\u0010OJ!\u0010R\u001a\u00020\u00062\b\u0010P\u001a\u0004\u0018\u00010\u00042\b\u0010Q\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bR\u0010JJ\u0017\u0010T\u001a\u00020\u00062\b\u0010S\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bT\u0010\bJ\u0017\u0010U\u001a\u00020\u00062\b\u0010S\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bU\u0010\bJ\u0015\u0010W\u001a\u00020\u00062\u0006\u0010V\u001a\u00020\u0004¢\u0006\u0004\bW\u0010\bJ\u0015\u0010Y\u001a\u00020\u00042\u0006\u0010X\u001a\u00020\u0004¢\u0006\u0004\bY\u0010ZJ\u0017\u0010]\u001a\u00020\\2\b\u0010[\u001a\u0004\u0018\u000100¢\u0006\u0004\b]\u0010^J\u0015\u0010_\u001a\u00020\u00042\u0006\u0010X\u001a\u00020\u0004¢\u0006\u0004\b_\u0010ZJ\u0015\u0010`\u001a\u00020\u00042\u0006\u0010X\u001a\u00020\u0004¢\u0006\u0004\b`\u0010ZJ\u0015\u0010a\u001a\u00020\u00042\u0006\u0010X\u001a\u00020\u0004¢\u0006\u0004\ba\u0010ZJ\u001f\u0010d\u001a\u0004\u0018\u00010\u00042\u0006\u0010b\u001a\u00020\u00042\u0006\u0010c\u001a\u00020\u0004¢\u0006\u0004\bd\u0010eJ!\u0010g\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040f2\u0006\u0010c\u001a\u00020\u0004¢\u0006\u0004\bg\u0010hJ\r\u0010i\u001a\u00020\\¢\u0006\u0004\bi\u0010jJ\u001f\u0010m\u001a\u0004\u0018\u00010\u00042\u0006\u0010k\u001a\u00020\u00042\u0006\u0010l\u001a\u00020\u0004¢\u0006\u0004\bm\u0010eJ\u0015\u0010p\u001a\u00020\t2\u0006\u0010o\u001a\u00020n¢\u0006\u0004\bp\u0010qJ\r\u0010r\u001a\u00020n¢\u0006\u0004\br\u0010sJ\u001f\u0010x\u001a\u00020\u00062\u000e\u0010u\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010tH\u0000¢\u0006\u0004\bv\u0010wJ#\u0010|\u001a\u00020\u00062\b\u0010;\u001a\u0004\u0018\u0001042\b\b\u0002\u0010y\u001a\u00020\u0006H\u0000¢\u0006\u0004\bz\u0010{J!\u0010\u0081\u0001\u001a\u00020\u00062\u0006\u0010~\u001a\u00020}2\u0007\u0010\u0080\u0001\u001a\u00020\u007f¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001d\u0010\u0084\u0001\u001a\u00020\t*\u00020\u007f2\u0007\u0010\u0083\u0001\u001a\u00020\u0004¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001e\u0010\u0088\u0001\u001a\u00020\t*\u00020\u007f2\b\u0010\u0087\u0001\u001a\u00030\u0086\u0001¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001Jo\u0010\u0094\u0001\u001a\u00020\t2\b\u0010\u008b\u0001\u001a\u00030\u008a\u00012\u0007\u0010\u008c\u0001\u001a\u00020\u00042/\u0010\u0092\u0001\u001a*\u0012\u001f\u0012\u001d\u0012\u0007\b\u0001\u0012\u00030\u008f\u00010\u008e\u0001¢\u0006\u000e\b\u0090\u0001\u0012\t\b&\u0012\u0005\b\b(\u0091\u0001\u0012\u0004\u0012\u00020\t0\u008d\u00012\u0016\u0010\u0093\u0001\u001a\f\u0012\u0007\b\u0001\u0012\u00030\u008f\u00010\u008e\u0001\"\u00030\u008f\u0001H\u0086@¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u0017\u0010\u0097\u0001\u001a\t\u0012\u0005\u0012\u00030\u0096\u00010t¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001R)\u0010\u0099\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R)\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0005\b¡\u0001\u0010\f\"\u0005\b¢\u0001\u0010\u0013R\u001f\u0010£\u0001\u001a\u00020\u00068\u0006X\u0086D¢\u0006\u0010\n\u0006\b£\u0001\u0010\u009a\u0001\u001a\u0006\b¤\u0001\u0010\u009c\u0001R\u0019\u0010¥\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010\u009a\u0001R\u0019\u0010¦\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010\u009a\u0001R\u0019\u0010§\u0001\u001a\u00020n8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R(\u0010©\u0001\u001a\u00020\\8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0005\b«\u0001\u0010j\"\u0006\b¬\u0001\u0010\u00ad\u0001R,\u0010¯\u0001\u001a\u0005\u0018\u00010®\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R,\u0010¶\u0001\u001a\u0005\u0018\u00010µ\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001R,\u0010½\u0001\u001a\u0005\u0018\u00010¼\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001\"\u0006\bÁ\u0001\u0010Â\u0001R'\u0010Ã\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0019\u0010Å\u0001R\u001d\u0010Ç\u0001\u001a\u00030Æ\u00018\u0006¢\u0006\u0010\n\u0006\bÇ\u0001\u0010È\u0001\u001a\u0006\bÉ\u0001\u0010Ê\u0001R\u001d\u0010Ì\u0001\u001a\u00030Ë\u00018\u0006¢\u0006\u0010\n\u0006\bÌ\u0001\u0010Í\u0001\u001a\u0006\bÎ\u0001\u0010Ï\u0001R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0016\u0010 \u0001R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0011\u0010 \u0001R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0014\u0010 \u0001R*\u0010Ñ\u0001\u001a\u00030Ð\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÑ\u0001\u0010Ò\u0001\u001a\u0006\bÓ\u0001\u0010Ô\u0001\"\u0006\bÕ\u0001\u0010Ö\u0001R)\u0010×\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b×\u0001\u0010\u009a\u0001\u001a\u0006\bØ\u0001\u0010\u009c\u0001\"\u0006\bÙ\u0001\u0010\u009e\u0001R)\u0010Ú\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÚ\u0001\u0010\u009a\u0001\u001a\u0006\bÛ\u0001\u0010\u009c\u0001\"\u0006\bÜ\u0001\u0010\u009e\u0001R)\u0010Ý\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÝ\u0001\u0010\u009a\u0001\u001a\u0006\bÞ\u0001\u0010\u009c\u0001\"\u0006\bß\u0001\u0010\u009e\u0001R)\u0010à\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bà\u0001\u0010\u009a\u0001\u001a\u0006\bá\u0001\u0010\u009c\u0001\"\u0006\bâ\u0001\u0010\u009e\u0001R\u0017\u0010ã\u0001\u001a\u00020\u00048\u0006X\u0086T¢\u0006\b\n\u0006\bã\u0001\u0010 \u0001R\u0017\u0010ä\u0001\u001a\u00020\u00048\u0006X\u0086T¢\u0006\b\n\u0006\bä\u0001\u0010 \u0001R\u0017\u0010å\u0001\u001a\u00020\u00048\u0006X\u0086T¢\u0006\b\n\u0006\bå\u0001\u0010 \u0001R*\u0010ç\u0001\u001a\u00030æ\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\bç\u0001\u0010è\u0001\u001a\u0006\bé\u0001\u0010ê\u0001\"\u0006\bë\u0001\u0010ì\u0001R*\u0010î\u0001\u001a\u00030í\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bî\u0001\u0010ï\u0001\u001a\u0006\bð\u0001\u0010ñ\u0001\"\u0006\bò\u0001\u0010ó\u0001R*\u0010ô\u0001\u001a\u00030í\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bô\u0001\u0010ï\u0001\u001a\u0006\bõ\u0001\u0010ñ\u0001\"\u0006\bö\u0001\u0010ó\u0001R\u0014\u0010÷\u0001\u001a\u00020\u00068F¢\u0006\b\u001a\u0006\b÷\u0001\u0010\u009c\u0001R\u0014\u0010ø\u0001\u001a\u00020\u00068F¢\u0006\b\u001a\u0006\bø\u0001\u0010\u009c\u0001R\u0014\u0010ú\u0001\u001a\u00020\u00068F¢\u0006\b\u001a\u0006\bù\u0001\u0010\u009c\u0001R\u0015\u0010ü\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\bû\u0001\u0010\fR\u0015\u0010þ\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\bý\u0001\u0010\fR\u0015\u0010\u0080\u0002\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\bÿ\u0001\u0010\fR\u0015\u0010\u0082\u0002\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\b\u0081\u0002\u0010\fR\u0015\u0010\u0084\u0002\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\b\u0083\u0002\u0010\fR\u0015\u0010\u0086\u0002\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\b\u0085\u0002\u0010\fR\u0015\u0010\u0088\u0002\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\b\u0087\u0002\u0010\fR\u0015\u0010\u008a\u0002\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\b\u0089\u0002\u0010\fR\u0015\u0010\u008c\u0002\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\b\u008b\u0002\u0010\f¨\u0006\u008d\u0002"}, d2 = {"Lcom/disney/wdpro/paymentsui/utils/CardValidator;", "", "<init>", "()V", "", PaymentsConstants.CARD_NUMBER, "", "luhnCheckValidation", "(Ljava/lang/String;)Z", "", "waitForDeviceId", "getAuthzToken", "()Ljava/lang/String;", "getClientId", "getWalletJwt", "markNoLongerClean", "markOneClickReady", "authToken", "setAuthzToken", "(Ljava/lang/String;)V", "clientId", "setClientId", "walletJwt", "setWalletJwt", "Lcom/disney/wdpro/payments/models/SubContent/Country;", "selectedCountry", "setCountry", "(Lcom/disney/wdpro/payments/models/SubContent/Country;)V", "Lcom/disney/wdpro/payments/models/Session;", "activeSession", "setContentCopy", "(Lcom/disney/wdpro/payments/models/Session;)V", "setContentGlobals", "setContentAddressList", "Lcom/disney/wdpro/payments/models/Address;", "address", "findCountryName", "(Lcom/disney/wdpro/payments/models/Address;)Ljava/lang/String;", "name", "validateCardHolderName", "validateCardHolderNameMinLength", "validateCardHolderNameMaxLength", "validateCardHolderNameCharacters", PaymentsConstants.CARDHOLDER_STATE, "validateState", "validateAddress", "(Lcom/disney/wdpro/payments/models/Address;)Z", "securityCode", "Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "issuer", "validateSecurityCode", "(Ljava/lang/String;Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;)Z", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "displayCard", "validateStoredCardSecCode", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)Z", "validateGiftCardEan", "validateCreditCardNumber", "validateSvCardNumber", "card", "isBalanceExceeded", "", "cardList", "isDuplicateCard", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Ljava/util/List;)Z", "isOrderAmountExceeded", "isAppliedAmountZero", "validateIssuer", "(Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;)Z", "date", "validateMonth", "month", "year", "validateExpirationDate", "(Ljava/lang/String;Ljava/lang/String;)Z", "expiryDate", FinancialSettingsHelperKt.PHONE, "isUsOrCan", "validatePhone", "(Ljava/lang/String;Z)Z", "postalCode", "country", "validatePostalCode", "addressLine", "validateAddressLine", "validateOtherAddressLine", PaymentsConstants.CARDHOLDER_CITY, "validateCity", "number", "addSpacesToNumber", "(Ljava/lang/String;)Ljava/lang/String;", "issuerNameEnum", "", "getCvvLength", "(Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;)I", "addSlashToDate", "addSlashToFourDigitDate", "convertToFourDigitYear", "iconName", "sizeOfIcon", "getIconImageforDvic", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "getCardImages", "(Ljava/lang/String;)Ljava/util/Map;", "getMaxLengthCardholderName", "()I", "field", "violatedRule", "getErrorFromCopy", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel$CardCount;", "cardCountLimit", "setCardCountLimits", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel$CardCount;)V", "getCardCountLimits", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel$CardCount;", "", "cards", "isSvCardsValid$dpay_ui_release", "(Ljava/util/List;)Z", "isSvCardsValid", "zeroAmountExcepted", "isSvCardValid$dpay_ui_release", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Z)Z", "isSvCardValid", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/paymentsui/utils/DpayErrorLogger;", "logger", "checkMicroBlinkCompat", "(Landroid/content/Context;Lcom/disney/wdpro/paymentsui/utils/DpayErrorLogger;)Z", "error", "sendMicroBlinkErrorLogs", "(Lcom/disney/wdpro/paymentsui/utils/DpayErrorLogger;Ljava/lang/String;)V", "Lcom/microblink/blinkcard/entities/recognizers/blinkcard/BlinkCardRecognizer$Result;", "result", "sendMicroBlinkLogs", "(Lcom/disney/wdpro/paymentsui/utils/DpayErrorLogger;Lcom/microblink/blinkcard/entities/recognizers/blinkcard/BlinkCardRecognizer$Result;)V", "Lkotlinx/coroutines/p0;", "lifecycleScope", "sessionToken", "Lkotlin/Function1;", "", "Lcom/disney/wdpro/payments/models/FraudParameter;", "Lkotlin/ParameterName;", "newParameters", "callBackFunction", "additionalParameters", "provideDeviceInfo", "(Lkotlinx/coroutines/p0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;[Lcom/disney/wdpro/payments/models/FraudParameter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/payments/models/DescriptorType;", "getCurrentTermsObj", "()Ljava/util/List;", "authTimeout", "Z", "getAuthTimeout", "()Z", "setAuthTimeout", "(Z)V", "authTimeoutMessage", "Ljava/lang/String;", "getAuthTimeoutMessage", "setAuthTimeoutMessage", "displayOverride", "getDisplayOverride", "clean", "oneClickReady", PaymentsConstants.CARDS_ALLOWED, "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel$CardCount;", "yearLength", "I", "getYearLength", "setYearLength", "(I)V", "Lcom/disney/wdpro/payments/models/SubContent/ValidationRules;", "validatorRules", "Lcom/disney/wdpro/payments/models/SubContent/ValidationRules;", "getValidatorRules", "()Lcom/disney/wdpro/payments/models/SubContent/ValidationRules;", "setValidatorRules", "(Lcom/disney/wdpro/payments/models/SubContent/ValidationRules;)V", "Lcom/disney/wdpro/payments/models/SubContent/ContentCopyData;", "contentCopyData", "Lcom/disney/wdpro/payments/models/SubContent/ContentCopyData;", "getContentCopyData", "()Lcom/disney/wdpro/payments/models/SubContent/ContentCopyData;", "setContentCopyData", "(Lcom/disney/wdpro/payments/models/SubContent/ContentCopyData;)V", "Lcom/disney/wdpro/payments/models/SubContent/AddressData;", "addressData", "Lcom/disney/wdpro/payments/models/SubContent/AddressData;", "getAddressData", "()Lcom/disney/wdpro/payments/models/SubContent/AddressData;", "setAddressData", "(Lcom/disney/wdpro/payments/models/SubContent/AddressData;)V", "globalData", "Ljava/util/Map;", "Lcom/disney/wdpro/payments/models/SubContent/Country;", "Lcom/disney/wdpro/paymentsui/utils/ClientSettingsHelper;", "clientSettingsHelper", "Lcom/disney/wdpro/paymentsui/utils/ClientSettingsHelper;", "getClientSettingsHelper", "()Lcom/disney/wdpro/paymentsui/utils/ClientSettingsHelper;", "Lcom/disney/wdpro/paymentsui/utils/FinancialSettingsHelper;", "financialSettingsHelper", "Lcom/disney/wdpro/paymentsui/utils/FinancialSettingsHelper;", "getFinancialSettingsHelper", "()Lcom/disney/wdpro/paymentsui/utils/FinancialSettingsHelper;", "", "orderTotal", "D", "getOrderTotal", "()D", "setOrderTotal", "(D)V", "walletLookupError", "getWalletLookupError", "setWalletLookupError", "walletMergeFlowCompleted", "getWalletMergeFlowCompleted", "setWalletMergeFlowCompleted", "walletPartialError", "getWalletPartialError", "setWalletPartialError", "shouldShowWalletMerge", "getShouldShowWalletMerge", "setShouldShowWalletMerge", "packageName", "MICRO_BLINK_ERROR_TAG", "MICRO_BLINK_SUCCESS_TAG", "Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper;", "dIdHelper", "Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper;", "getDIdHelper", "()Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper;", "setDIdHelper", "(Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper;)V", "", "startTime", "J", "getStartTime", "()J", "setStartTime", "(J)V", "ttp", "getTtp", "setTtp", "isClean", "isOneClickReady", "getShouldShowDeleteConfirmation", "shouldShowDeleteConfirmation", "getDeleteConfirmationTitle", "deleteConfirmationTitle", "getDeleteConfirmationMessage", "deleteConfirmationMessage", "getSaveToProfileLabel", "saveToProfileLabel", "getSaveToProfileSubLabel", "saveToProfileSubLabel", "getSaveToProfileDisclaimer", "saveToProfileDisclaimer", "getSaveToProfileTnC", "saveToProfileTnC", "getSecurityCodeLabel", "securityCodeLabel", "getSvSecCodeLabel", "svSecCodeLabel", "getEanLabel", "eanLabel", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nCardValidator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardValidator.kt\ncom/disney/wdpro/paymentsui/utils/CardValidator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,547:1\n1#2:548\n456#3:549\n467#3:550\n1188#3,2:551\n468#3,2:553\n1190#3:555\n470#3:556\n2189#3,5:557\n456#3:562\n467#3:563\n1188#3,2:564\n468#3,2:566\n1190#3:568\n470#3:569\n975#3:570\n1046#3,3:571\n434#3:574\n507#3,5:575\n2746#4,3:580\n*S KotlinDebug\n*F\n+ 1 CardValidator.kt\ncom/disney/wdpro/paymentsui/utils/CardValidator\n*L\n240#1:549\n240#1:550\n240#1:551,2\n240#1:553,2\n240#1:555\n240#1:556\n240#1:557,5\n241#1:562\n241#1:563\n241#1:564,2\n241#1:566,2\n241#1:568\n241#1:569\n241#1:570\n241#1:571,3\n307#1:574\n307#1:575,5\n444#1:580,3\n*E\n"})
public final class CardValidator {

    @NotNull
    public static final String MICRO_BLINK_ERROR_TAG = "micro-blink-error";

    @NotNull
    public static final String MICRO_BLINK_SUCCESS_TAG = "micro-blink-success";

    @Nullable
    private static AddressData addressData = null;
    private static boolean authTimeout = false;

    @Nullable
    private static String authTimeoutMessage = null;

    @Nullable
    private static String authToken = null;
    private static PaymentViewModel.Companion cardCountLimits = null;

    @Nullable
    private static String clientId = null;

    @Nullable
    private static ContentCopyData contentCopyData = null;
    public static DpayDeviceIdHelper dIdHelper = null;
    private static boolean oneClickReady = false;
    private static double orderTotal = 0.0d;

    @NotNull
    public static final String packageName = "com.disney.wdpro";

    @Nullable
    private static Country selectedCountry;
    private static boolean shouldShowWalletMerge;
    private static long startTime;
    private static long ttp;

    @Nullable
    private static ValidationRules validatorRules;

    @Nullable
    private static String walletJwt;
    private static boolean walletLookupError;
    private static boolean walletMergeFlowCompleted;
    private static boolean walletPartialError;

    @NotNull
    public static final CardValidator INSTANCE = new CardValidator();
    private static final boolean displayOverride = true;
    private static boolean clean = true;
    private static int yearLength = 4;

    @Nullable
    private static Map<String, ? extends Object> globalData = MapsKt.emptyMap();

    @NotNull
    private static final ClientSettingsHelper clientSettingsHelper = new ClientSettingsHelper();

    @NotNull
    private static final FinancialSettingsHelper financialSettingsHelper = new FinancialSettingsHelper();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IssuerNameEnum.values().length];
            try {
                iArr[IssuerNameEnum.AMX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.utils.CardValidator$provideDeviceInfo$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.paymentsui.utils.CardValidator", f = "CardValidator.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {520, 521}, m = "provideDeviceInfo", n = {"lifecycleScope", "sessionToken", "callBackFunction", "additionalParameters", "lifecycleScope", "sessionToken", "callBackFunction", "additionalParameters"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CardValidator.this.provideDeviceInfo(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.utils.CardValidator$provideDeviceInfo$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.paymentsui.utils.CardValidator$provideDeviceInfo$2", f = "CardValidator.kt", i = {}, l = {511}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.utils.CardValidator$provideDeviceInfo$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.paymentsui.utils.CardValidator$provideDeviceInfo$2$1", f = "CardValidator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @Instrumented
        static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invokeSuspend(Object obj) throws InterruptedException {
                p0 p0Var = (p0) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (CardValidator.dIdHelper != null) {
                    CardValidator cardValidator = CardValidator.INSTANCE;
                    if (!cardValidator.getDIdHelper().get_sentLogs() && !cardValidator.getDIdHelper().get_failedToLoad()) {
                        LogInstrumentation.d(p0Var.getClass().getName(), "Thread sleeping waiting for up to " + cardValidator.getFinancialSettingsHelper().getFraudDeviceIdWaitTime() + " seconds");
                        cardValidator.waitForDeviceId();
                    }
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                l0 l0VarB = g1.b();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
                this.label = 1;
                if (i.g(l0VarB, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.utils.CardValidator$provideDeviceInfo$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.paymentsui.utils.CardValidator$provideDeviceInfo$3", f = "CardValidator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ FraudParameter[] $additionalParameters;
        final /* synthetic */ Function1<FraudParameter[], Unit> $callBackFunction;
        final /* synthetic */ String $sessionToken;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(Function1<? super FraudParameter[], Unit> function1, String str, FraudParameter[] fraudParameterArr, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$callBackFunction = function1;
            this.$sessionToken = str;
            this.$additionalParameters = fraudParameterArr;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$callBackFunction, this.$sessionToken, this.$additionalParameters, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0036  */
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (CardValidator.dIdHelper != null) {
                CardValidator cardValidator = CardValidator.INSTANCE;
                if (!cardValidator.getDIdHelper().get_sentLogs() || cardValidator.getDIdHelper().get_failedToLoad()) {
                    this.$callBackFunction.invoke(this.$additionalParameters);
                } else {
                    this.$callBackFunction.invoke(cardValidator.getDIdHelper().appendDeviceFraudParameter(this.$sessionToken, this.$additionalParameters));
                }
            } else {
                this.$callBackFunction.invoke(this.$additionalParameters);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private CardValidator() {
    }

    public static /* synthetic */ boolean isSvCardValid$dpay_ui_release$default(CardValidator cardValidator, DisplayCard displayCard, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return cardValidator.isSvCardValid$dpay_ui_release(displayCard, z);
    }

    private final boolean luhnCheckValidation(String cardNumber) throws IOException {
        String string = StringsKt.reversed(cardNumber).toString();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int i2 = 0;
        while (i < string.length()) {
            char cCharAt = string.charAt(i);
            int i3 = i2 + 1;
            if (i2 % 2 == 0) {
                sb.append(cCharAt);
            }
            i++;
            i2 = i3;
        }
        String string2 = sb.toString();
        int iCharAt = 0;
        for (int i4 = 0; i4 < string2.length(); i4++) {
            iCharAt += string2.charAt(i4) - '0';
        }
        StringBuilder sb2 = new StringBuilder();
        int i5 = 0;
        int i6 = 0;
        while (i5 < string.length()) {
            char cCharAt2 = string.charAt(i5);
            int i7 = i6 + 1;
            if (i6 % 2 == 1) {
                sb2.append(cCharAt2);
            }
            i5++;
            i6 = i7;
        }
        String string3 = sb2.toString();
        ArrayList arrayList = new ArrayList(string3.length());
        for (int i8 = 0; i8 < string3.length(); i8++) {
            arrayList.add(Integer.valueOf(luhnCheckValidation$sumDigits((string3.charAt(i8) - '0') * 2)));
        }
        return (iCharAt + CollectionsKt.sumOfInt(arrayList)) % 10 == 0;
    }

    private static final int luhnCheckValidation$sumDigits(int i) {
        return (i / 10) + (i % 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void waitForDeviceId() throws InterruptedException {
        for (long j = 0; Intrinsics.compare(j, financialSettingsHelper.getFraudDeviceIdWaitTime()) == -1 && !getDIdHelper().get_sentLogs(); j += (long) PhotoPassPlusActivityWDW.MEMORYMAKER_BOOKED_ORDER) {
            Thread.sleep(200L);
        }
    }

    @NotNull
    public final String addSlashToDate(@NotNull String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        if (StringsKt.contains$default(number, "/", false, 2, (Object) null)) {
            return number;
        }
        String strSubstring = number.substring(0, 2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = number.substring(2, number.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring + "/" + strSubstring2;
    }

    @NotNull
    public final String addSlashToFourDigitDate(@NotNull String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        if (!StringsKt.contains$default(number, "/", false, 2, (Object) null)) {
            int length = number.length();
            if (length == 3) {
                String strSubstring = number.substring(0, 2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strSubstring2 = number.substring(2, number.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                return strSubstring + "/" + strSubstring2;
            }
            if (length == 4) {
                return convertToFourDigitYear(number);
            }
        }
        return number;
    }

    @NotNull
    public final String addSpacesToNumber(@NotNull String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        if (StringsKt.contains$default(number, " ", false, 2, (Object) null)) {
            return number;
        }
        String strSubstring = number.substring(0, 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = number.substring(4, 8);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String strSubstring3 = number.substring(8, 12);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        String strSubstring4 = number.substring(12);
        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
        return strSubstring + " " + strSubstring2 + " " + strSubstring3 + " " + strSubstring4;
    }

    public final boolean checkMicroBlinkCompat(@NotNull Context context, @NotNull DpayErrorLogger logger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logger, "logger");
        try {
            fg0.e eVarB = fg0.d.b(context);
            Intrinsics.checkNotNullExpressionValue(eVarB, "getRecognizerCompatibilityStatus(...)");
            boolean z = true;
            if (eVarB == fg0.e.RECOGNIZER_SUPPORTED && fg0.d.a(CameraType.CAMERA_BACKFACE, context)) {
                FinancialSettingsHelper financialSettingsHelper2 = financialSettingsHelper;
                if (financialSettingsHelper2.getMircoBlinkKey().length() > 0) {
                    MicroblinkSDK.d(financialSettingsHelper2.getMircoBlinkKey(), packageName, context);
                    return true;
                }
            }
            String strName = eVarB.name();
            FinancialSettingsHelper financialSettingsHelper3 = financialSettingsHelper;
            LogInstrumentation.e("MicroBlink", "Not Supported: " + strName + ", Key Available: " + (financialSettingsHelper3.getMircoBlinkKey().length() > 0));
            String strName2 = eVarB.name();
            if (financialSettingsHelper3.getMircoBlinkKey().length() <= 0) {
                z = false;
            }
            sendMicroBlinkErrorLogs(logger, "MicroBlink Not Supported: " + strName2 + ", Key Available: " + z);
            return false;
        } catch (Exception e) {
            LogInstrumentation.e("MicroBlink", "Invalid License Key" + e.getMessage());
            sendMicroBlinkErrorLogs(logger, "MicroBlink Invalid License Key" + e.getMessage());
            return false;
        }
    }

    @NotNull
    public final String convertToFourDigitYear(@NotNull String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        if (number.length() < 4) {
            return number;
        }
        String strSubstring = number.substring(0, 2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = number.substring(2, number.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring + "/20" + strSubstring2;
    }

    @NotNull
    public final String findCountryName(@NotNull Address address) {
        List<Country> countries;
        Object next;
        String name;
        Country country;
        Intrinsics.checkNotNullParameter(address, "address");
        AddressData addressData2 = addressData;
        if (addressData2 != null && (countries = addressData2.getCountries()) != null) {
            Iterator<T> it = countries.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                country = (Country) next;
                if (Intrinsics.areEqual(country.getName(), address.getCountry())) {
                    break;
                }
            } while (!Intrinsics.areEqual(country.getIso2(), address.getCountry()));
            Country country2 = (Country) next;
            if (country2 != null && (name = country2.getName()) != null) {
                return name;
            }
        }
        String country3 = address.getCountry();
        Intrinsics.checkNotNullExpressionValue(country3, "getCountry(...)");
        return country3;
    }

    @Nullable
    public final AddressData getAddressData() {
        return addressData;
    }

    public final boolean getAuthTimeout() {
        return authTimeout;
    }

    @Nullable
    public final String getAuthTimeoutMessage() {
        return authTimeoutMessage;
    }

    @Nullable
    public final String getAuthzToken() {
        return authToken;
    }

    @NotNull
    public final PaymentViewModel.Companion getCardCountLimits() {
        PaymentViewModel.Companion companion = cardCountLimits;
        if (companion != null) {
            return companion;
        }
        Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.CARDS_ALLOWED);
        return null;
    }

    @NotNull
    public final Map<String, String> getCardImages(@NotNull String sizeOfIcon) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        Map<String, Map<String, String>> images;
        Map<String, String> map;
        String str10;
        Map<String, Map<String, String>> images2;
        Map<String, String> map2;
        Map<String, Map<String, String>> images3;
        Map<String, String> map3;
        Map<String, Map<String, String>> images4;
        Map<String, String> map4;
        Map<String, Map<String, String>> images5;
        Map<String, String> map5;
        Map<String, Map<String, String>> images6;
        Map<String, String> map6;
        Map<String, Map<String, String>> images7;
        Map<String, String> map7;
        Map<String, Map<String, String>> images8;
        Map<String, String> map8;
        Map<String, Map<String, String>> images9;
        Map<String, String> map9;
        Map<String, Map<String, String>> images10;
        Map<String, String> map10;
        Intrinsics.checkNotNullParameter(sizeOfIcon, "sizeOfIcon");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ContentCopyData contentCopyData2 = contentCopyData;
        String str11 = "";
        if (contentCopyData2 == null || (images10 = contentCopyData2.getImages()) == null || (map10 = images10.get(PaymentsConstants.AMX)) == null || (str = map10.get(sizeOfIcon)) == null) {
            str = "";
        }
        linkedHashMap.put(PaymentsConstants.AMX, str);
        ContentCopyData contentCopyData3 = contentCopyData;
        if (contentCopyData3 == null || (images9 = contentCopyData3.getImages()) == null || (map9 = images9.get(PaymentsConstants.CUP)) == null || (str2 = map9.get(sizeOfIcon)) == null) {
            str2 = "";
        }
        linkedHashMap.put(PaymentsConstants.CUP, str2);
        ContentCopyData contentCopyData4 = contentCopyData;
        if (contentCopyData4 == null || (images8 = contentCopyData4.getImages()) == null || (map8 = images8.get(PaymentsConstants.DIN)) == null || (str3 = map8.get(sizeOfIcon)) == null) {
            str3 = "";
        }
        linkedHashMap.put(PaymentsConstants.DIN, str3);
        ContentCopyData contentCopyData5 = contentCopyData;
        if (contentCopyData5 == null || (images7 = contentCopyData5.getImages()) == null || (map7 = images7.get(PaymentsConstants.DNN)) == null || (str4 = map7.get(sizeOfIcon)) == null) {
            str4 = "";
        }
        linkedHashMap.put(PaymentsConstants.DNN, str4);
        ContentCopyData contentCopyData6 = contentCopyData;
        if (contentCopyData6 == null || (images6 = contentCopyData6.getImages()) == null || (map6 = images6.get(PaymentsConstants.DVIS)) == null || (str5 = map6.get(sizeOfIcon)) == null) {
            str5 = "";
        }
        linkedHashMap.put(PaymentsConstants.DVIS, str5);
        ContentCopyData contentCopyData7 = contentCopyData;
        if (contentCopyData7 == null || (images5 = contentCopyData7.getImages()) == null || (map5 = images5.get(PaymentsConstants.JCB)) == null || (str6 = map5.get(sizeOfIcon)) == null) {
            str6 = "";
        }
        linkedHashMap.put(PaymentsConstants.JCB, str6);
        ContentCopyData contentCopyData8 = contentCopyData;
        if (contentCopyData8 == null || (images4 = contentCopyData8.getImages()) == null || (map4 = images4.get(PaymentsConstants.MAS)) == null || (str7 = map4.get(sizeOfIcon)) == null) {
            str7 = "";
        }
        linkedHashMap.put(PaymentsConstants.MAS, str7);
        ContentCopyData contentCopyData9 = contentCopyData;
        if (contentCopyData9 == null || (images3 = contentCopyData9.getImages()) == null || (map3 = images3.get(PaymentsConstants.VIS)) == null || (str8 = map3.get(sizeOfIcon)) == null) {
            str8 = "";
        }
        linkedHashMap.put(PaymentsConstants.VIS, str8);
        ContentCopyData contentCopyData10 = contentCopyData;
        if (contentCopyData10 == null || (images2 = contentCopyData10.getImages()) == null || (map2 = images2.get("gc")) == null || (str9 = map2.get(sizeOfIcon)) == null) {
            str9 = "";
        }
        linkedHashMap.put(PaymentsConstants.GC, str9);
        ContentCopyData contentCopyData11 = contentCopyData;
        if (contentCopyData11 != null && (images = contentCopyData11.getImages()) != null && (map = images.get("sv")) != null && (str10 = map.get(sizeOfIcon)) != null) {
            str11 = str10;
        }
        linkedHashMap.put("REWARDS_CARD", str11);
        return linkedHashMap;
    }

    @Nullable
    public final String getClientId() {
        return clientId;
    }

    @NotNull
    public final ClientSettingsHelper getClientSettingsHelper() {
        return clientSettingsHelper;
    }

    @Nullable
    public final ContentCopyData getContentCopyData() {
        return contentCopyData;
    }

    @NotNull
    public final List<DescriptorType> getCurrentTermsObj() {
        ContentCopyData contentCopyData2 = contentCopyData;
        String dvicSaveLabel = contentCopyData2 != null ? ContentCopyHelperKt.getDvicSaveLabel(contentCopyData2) : null;
        ContentCopyData contentCopyData3 = contentCopyData;
        String dvicSaveHint = contentCopyData3 != null ? ContentCopyHelperKt.getDvicSaveHint(contentCopyData3) : null;
        ContentCopyData contentCopyData4 = contentCopyData;
        return CollectionsKt.listOf(new DescriptorType[]{new DescriptorType(PaymentsConstants.STORE_CARD_CHKBX_LABEL_FULL_PATH, dvicSaveLabel), new DescriptorType(PaymentsConstants.STORE_CARD_CHKBX_EXPL_FULL_PATH, dvicSaveHint), new DescriptorType(PaymentsConstants.STORE_CARD_CHKBX_TERMS_FULL_PATH, contentCopyData4 != null ? ContentCopyHelperKt.getDvicSaveDisclaimer(contentCopyData4) : null)});
    }

    public final int getCvvLength(@Nullable IssuerNameEnum issuerNameEnum) {
        return issuerNameEnum == IssuerNameEnum.AMX ? 4 : 3;
    }

    @NotNull
    public final DpayDeviceIdHelper getDIdHelper() {
        DpayDeviceIdHelper dpayDeviceIdHelper = dIdHelper;
        if (dpayDeviceIdHelper != null) {
            return dpayDeviceIdHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dIdHelper");
        return null;
    }

    @Nullable
    public final String getDeleteConfirmationMessage() {
        Map<String, ?> credit_card;
        ContentCopyData contentCopyData2 = contentCopyData;
        Object obj = (contentCopyData2 == null || (credit_card = contentCopyData2.getCREDIT_CARD()) == null) ? null : credit_card.get(PaymentsConstants.CONFIRM_WALLET_DELETE_MESSAGE_KEY);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Nullable
    public final String getDeleteConfirmationTitle() {
        Map<String, ?> credit_card;
        ContentCopyData contentCopyData2 = contentCopyData;
        Object obj = (contentCopyData2 == null || (credit_card = contentCopyData2.getCREDIT_CARD()) == null) ? null : credit_card.get(PaymentsConstants.CONFIRM_WALLET_DELETE_TITLE_KEY);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final boolean getDisplayOverride() {
        return displayOverride;
    }

    @Nullable
    public final String getEanLabel() {
        Map<String, ?> gift_card;
        ContentCopyData contentCopyData2 = contentCopyData;
        Object obj = (contentCopyData2 == null || (gift_card = contentCopyData2.getGIFT_CARD()) == null) ? null : gift_card.get(PaymentsConstants.FORM_FIELD_LABELS);
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map != null) {
            return (String) map.get("securityCode");
        }
        return null;
    }

    @Nullable
    public final String getErrorFromCopy(@NotNull String field, @NotNull String violatedRule) {
        Map<String, ?> validationErrors;
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(violatedRule, "violatedRule");
        ContentCopyData contentCopyData2 = contentCopyData;
        Object obj = (contentCopyData2 == null || (validationErrors = contentCopyData2.getValidationErrors()) == null) ? null : validationErrors.get(field);
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map != null) {
            return (String) map.get(violatedRule);
        }
        return null;
    }

    @NotNull
    public final FinancialSettingsHelper getFinancialSettingsHelper() {
        return financialSettingsHelper;
    }

    @Nullable
    public final String getIconImageforDvic(@NotNull String iconName, @NotNull String sizeOfIcon) {
        Map<String, Map<String, String>> images;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(iconName, "iconName");
        Intrinsics.checkNotNullParameter(sizeOfIcon, "sizeOfIcon");
        ContentCopyData contentCopyData2 = contentCopyData;
        if (contentCopyData2 == null || (images = contentCopyData2.getImages()) == null || (map = images.get(iconName)) == null) {
            return null;
        }
        return map.get(sizeOfIcon);
    }

    public final int getMaxLengthCardholderName() {
        ValidationObj billingInfo;
        ValidationSet validations;
        ValidationItem cardholderName;
        ValidationRules validationRules = validatorRules;
        if (validationRules == null || (billingInfo = validationRules.getBillingInfo()) == null || (validations = billingInfo.getValidations()) == null || (cardholderName = validations.getCardholderName()) == null) {
            return 26;
        }
        return cardholderName.getMaxLen();
    }

    public final double getOrderTotal() {
        return orderTotal;
    }

    @Nullable
    public final String getSaveToProfileDisclaimer() {
        Map<String, ?> credit_card;
        ContentCopyData contentCopyData2 = contentCopyData;
        Object obj = (contentCopyData2 == null || (credit_card = contentCopyData2.getCREDIT_CARD()) == null) ? null : credit_card.get("storedCardTermsApp");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Nullable
    public final String getSaveToProfileLabel() {
        Map<String, ?> credit_card;
        ContentCopyData contentCopyData2 = contentCopyData;
        Object obj = (contentCopyData2 == null || (credit_card = contentCopyData2.getCREDIT_CARD()) == null) ? null : credit_card.get(PaymentsConstants.FORM_FIELD_LABELS);
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map != null) {
            return (String) map.get("storedCardCheckbox");
        }
        return null;
    }

    @Nullable
    public final String getSaveToProfileSubLabel() {
        Map<String, ?> credit_card;
        ContentCopyData contentCopyData2 = contentCopyData;
        Object obj = (contentCopyData2 == null || (credit_card = contentCopyData2.getCREDIT_CARD()) == null) ? null : credit_card.get("storeCardCheckboxExplanation");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Nullable
    public final String getSaveToProfileTnC() {
        Map<String, ?> walletMerge;
        ContentCopyData contentCopyData2 = contentCopyData;
        Object obj = (contentCopyData2 == null || (walletMerge = contentCopyData2.getWalletMerge()) == null) ? null : walletMerge.get(PaymentsConstants.STORED_CARD_CHECKBOX_TERMS_LINK);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Nullable
    public final String getSecurityCodeLabel() {
        Map<String, ?> credit_card;
        ContentCopyData contentCopyData2 = contentCopyData;
        Object obj = (contentCopyData2 == null || (credit_card = contentCopyData2.getCREDIT_CARD()) == null) ? null : credit_card.get(PaymentsConstants.FORM_FIELD_LABELS);
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map != null) {
            return (String) map.get("securityCode");
        }
        return null;
    }

    public final boolean getShouldShowDeleteConfirmation() {
        Map<String, ? extends Object> map = globalData;
        Object obj = map != null ? map.get(PaymentsConstants.CONFIRM_WALLET_DELETE) : null;
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final boolean getShouldShowWalletMerge() {
        return shouldShowWalletMerge;
    }

    public final long getStartTime() {
        return startTime;
    }

    @Nullable
    public final String getSvSecCodeLabel() {
        Map<String, ?> rewards_card;
        ContentCopyData contentCopyData2 = contentCopyData;
        Object obj = (contentCopyData2 == null || (rewards_card = contentCopyData2.getREWARDS_CARD()) == null) ? null : rewards_card.get(PaymentsConstants.FORM_FIELD_LABELS);
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map != null) {
            return (String) map.get("securityCode");
        }
        return null;
    }

    public final long getTtp() {
        return ttp;
    }

    @Nullable
    public final ValidationRules getValidatorRules() {
        return validatorRules;
    }

    @Nullable
    public final String getWalletJwt() {
        return walletJwt;
    }

    public final boolean getWalletLookupError() {
        return walletLookupError;
    }

    public final boolean getWalletMergeFlowCompleted() {
        return walletMergeFlowCompleted;
    }

    public final boolean getWalletPartialError() {
        return walletPartialError;
    }

    public final int getYearLength() {
        return yearLength;
    }

    public final boolean isAppliedAmountZero(@NotNull DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        return DoubleExtensionsKt.isNotPositive(Double.valueOf(card.getAppliedAmount()));
    }

    public final boolean isBalanceExceeded(@NotNull DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        return card.getAppliedAmount() > card.getBalance();
    }

    public final boolean isClean() {
        return clean;
    }

    public final boolean isDuplicateCard(@NotNull DisplayCard card, @NotNull List<DisplayCard> cardList) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        String cardToken = card.getDetails().getCardToken();
        Intrinsics.checkNotNullExpressionValue(cardToken, "getCardToken(...)");
        return CardHelperKt.isCardInList(cardList, cardToken);
    }

    public final boolean isOneClickReady() {
        return oneClickReady;
    }

    public final boolean isOrderAmountExceeded(@NotNull DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        return card.getAppliedAmount() > orderTotal;
    }

    public final boolean isSvCardValid$dpay_ui_release(@Nullable DisplayCard card, boolean zeroAmountExcepted) {
        if (card == null) {
            return true;
        }
        FinancialSettingsHelper financialSettingsHelper2 = financialSettingsHelper;
        boolean z = ((financialSettingsHelper2.getStoredGcEanRequired() || card.getDetails().isSaveToProfile()) && card.getIssuer() == IssuerNameEnum.GC) || (financialSettingsHelper2.getStoredSvCodeRequired() && card.getIssuer() == IssuerNameEnum.SV);
        return (isOrderAmountExceeded(card) || isBalanceExceeded(card) || (isAppliedAmountZero(card) && !zeroAmountExcepted) || ((!z || ((!card.isCardOnFile() && !card.getDetails().isSaveToProfile()) || !validateStoredCardSecCode(card))) && z && (card.isCardOnFile() || (card.getDetails().isSaveToProfile() && card.getIssuer() != IssuerNameEnum.SV)))) ? false : true;
    }

    public final boolean isSvCardsValid$dpay_ui_release(@Nullable List<DisplayCard> cards) {
        if (cards == null) {
            return true;
        }
        List<DisplayCard> list = cards;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!INSTANCE.isSvCardValid$dpay_ui_release((DisplayCard) it.next(), true)) {
                return false;
            }
        }
        return true;
    }

    public final void markNoLongerClean() {
        clean = false;
    }

    public final void markOneClickReady() {
        oneClickReady = true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b4, code lost:
    
        if (kotlinx.coroutines.i.g(r6, r8, r1) == r0) goto L22;
     */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object provideDeviceInfo(@NotNull p0 p0Var, @NotNull String str, @NotNull Function1<? super FraudParameter[], Unit> function1, @NotNull FraudParameter[] fraudParameterArr, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        String str2;
        Function1<? super FraudParameter[], Unit> function2;
        FraudParameter[] fraudParameterArr2;
        p0 p0Var2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            f2 f2VarD = i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass2(null), 3, (Object) null);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
            str2 = str;
            anonymousClass1.L$1 = str2;
            anonymousClass1.L$2 = function1;
            anonymousClass1.L$3 = fraudParameterArr;
            anonymousClass1.label = 1;
            if (f2VarD.join(anonymousClass1) != coroutine_suspended) {
                function2 = function1;
                fraudParameterArr2 = fraudParameterArr;
                p0Var2 = p0Var;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            FraudParameter[] fraudParameterArr3 = (FraudParameter[]) anonymousClass1.L$3;
            function2 = (Function1) anonymousClass1.L$2;
            String str3 = (String) anonymousClass1.L$1;
            p0Var2 = (p0) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            fraudParameterArr2 = fraudParameterArr3;
            str2 = str3;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        p2 p2VarC = g1.c();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(function2, str2, fraudParameterArr2, null);
        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var2);
        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(function2);
        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(fraudParameterArr2);
        anonymousClass1.label = 2;
    }

    public final void sendMicroBlinkErrorLogs(@NotNull DpayErrorLogger dpayErrorLogger, @NotNull String str) {
        Intrinsics.checkNotNullParameter(dpayErrorLogger, "<this>");
        Intrinsics.checkNotNullParameter(str, "error");
        dpayErrorLogger.sendDeviceErrorLogs(MICRO_BLINK_ERROR_TAG, 2, str);
    }

    public final void sendMicroBlinkLogs(@NotNull DpayErrorLogger dpayErrorLogger, @NotNull BlinkCardRecognizer.Result result) {
        Intrinsics.checkNotNullParameter(dpayErrorLogger, "<this>");
        Intrinsics.checkNotNullParameter(result, "result");
        ArrayList arrayList = new ArrayList();
        String strK = result.k();
        Intrinsics.checkNotNullExpressionValue(strK, "getCardNumber(...)");
        if (strK.length() > 0) {
            arrayList.add(PaymentsConstants.CARD_NUMBER);
        }
        String strB = result.m().b();
        Intrinsics.checkNotNullExpressionValue(strB, "getOriginalDateString(...)");
        if (strB.length() > 0) {
            arrayList.add("expiryDate");
        }
        String strL = result.l();
        Intrinsics.checkNotNullExpressionValue(strL, "getCvv(...)");
        if (strL.length() > 0) {
            arrayList.add("cvv");
        }
        String strO = result.o();
        Intrinsics.checkNotNullExpressionValue(strO, "getOwner(...)");
        if (strO.length() > 0) {
            arrayList.add("cardHolder");
        }
        dpayErrorLogger.sendDeviceLogs(MICRO_BLINK_SUCCESS_TAG, 4, new DpayDeviceIdHelper.DpayLogMessage(null, null, null, arrayList, 7, null));
    }

    public final void setAddressData(@Nullable AddressData addressData2) {
        addressData = addressData2;
    }

    public final void setAuthTimeout(boolean z) {
        authTimeout = z;
    }

    public final void setAuthTimeoutMessage(@Nullable String str) {
        authTimeoutMessage = str;
    }

    public final void setAuthzToken(@NotNull String authToken2) {
        Intrinsics.checkNotNullParameter(authToken2, "authToken");
        authToken = authToken2;
    }

    public final void setCardCountLimits(@NotNull PaymentViewModel.Companion cardCountLimit) {
        Intrinsics.checkNotNullParameter(cardCountLimit, "cardCountLimit");
        cardCountLimits = cardCountLimit;
    }

    public final void setClientId(@NotNull String clientId2) {
        Intrinsics.checkNotNullParameter(clientId2, "clientId");
        clientId = clientId2;
    }

    public final void setContentAddressList(@NotNull Session activeSession) {
        AddressData addressData2;
        Intrinsics.checkNotNullParameter(activeSession, "activeSession");
        Content content = activeSession.getContent();
        if (content == null || (addressData2 = content.getAddressData()) == null) {
            addressData2 = new AddressData(CollectionsKt.emptyList(), MapsKt.emptyMap());
        }
        addressData = addressData2;
    }

    public final void setContentCopy(@NotNull Session activeSession) {
        ContentCopyData contentCopyData2;
        Intrinsics.checkNotNullParameter(activeSession, "activeSession");
        Content content = activeSession.getContent();
        if (content == null || (contentCopyData2 = content.getCopyData()) == null) {
            contentCopyData2 = new ContentCopyData(MapsKt.emptyMap());
        }
        contentCopyData = contentCopyData2;
    }

    public final void setContentCopyData(@Nullable ContentCopyData contentCopyData2) {
        contentCopyData = contentCopyData2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setContentGlobals(@NotNull Session activeSession) {
        Intrinsics.checkNotNullParameter(activeSession, "activeSession");
        Content content = activeSession.getContent();
        Map globals = content != null ? content.getGlobals() : null;
        Map mapEmptyMap = globals instanceof Map ? globals : null;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        globalData = mapEmptyMap;
    }

    public final void setCountry(@NotNull Country selectedCountry2) {
        Intrinsics.checkNotNullParameter(selectedCountry2, "selectedCountry");
        selectedCountry = selectedCountry2;
    }

    public final void setDIdHelper(@NotNull DpayDeviceIdHelper dpayDeviceIdHelper) {
        Intrinsics.checkNotNullParameter(dpayDeviceIdHelper, "<set-?>");
        dIdHelper = dpayDeviceIdHelper;
    }

    public final void setOrderTotal(double d) {
        orderTotal = d;
    }

    public final void setShouldShowWalletMerge(boolean z) {
        shouldShowWalletMerge = z;
    }

    public final void setStartTime(long j) {
        startTime = j;
    }

    public final void setTtp(long j) {
        ttp = j;
    }

    public final void setValidatorRules(@Nullable ValidationRules validationRules) {
        validatorRules = validationRules;
    }

    public final void setWalletJwt(@NotNull String walletJwt2) {
        Intrinsics.checkNotNullParameter(walletJwt2, "walletJwt");
        walletJwt = walletJwt2;
    }

    public final void setWalletLookupError(boolean z) {
        walletLookupError = z;
    }

    public final void setWalletMergeFlowCompleted(boolean z) {
        walletMergeFlowCompleted = z;
    }

    public final void setWalletPartialError(boolean z) {
        walletPartialError = z;
    }

    public final void setYearLength(int i) {
        yearLength = i;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0046  */
    public final boolean validateAddress(@Nullable Address address) {
        boolean z;
        String stateProvince;
        String country;
        if (address != null) {
            CardValidator cardValidator = INSTANCE;
            if (cardValidator.validateAddressLine(address.getAddressLine1()) && cardValidator.validateOtherAddressLine(address.getAddressLine2())) {
                String city = address.getCity();
                Intrinsics.checkNotNullExpressionValue(city, "getCity(...)");
                if (!cardValidator.validateCity(city) || (country = address.getCountry()) == null || country.length() == 0 || !cardValidator.validatePostalCode(address.getPostalCode(), address.getCountry())) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
            if (!Intrinsics.areEqual(address.getCountry(), Locale.US.getCountry()) && !Intrinsics.areEqual(address.getCountry(), Locale.CANADA.getCountry())) {
                return z && cardValidator.validateState(address.getStateProvince());
            }
            if (z && (stateProvince = address.getStateProvince()) != null && stateProvince.length() != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean validateAddressLine(@Nullable String addressLine) {
        String regEx;
        ValidationObj address;
        ValidationSet validations;
        ValidationItem address1;
        ValidationObj address2;
        ValidationSet validations2;
        ValidationItem address3;
        ValidationObj address4;
        ValidationSet validations3;
        ValidationItem address5;
        if (addressLine != null) {
            ValidationRules validationRules = validatorRules;
            if (validationRules == null || (address4 = validationRules.getAddress()) == null || (validations3 = address4.getValidations()) == null || (address5 = validations3.getAddress1()) == null || (regEx = address5.getRegEx()) == null) {
                regEx = PaymentsConstants.ADDRESS_REGEX;
            }
            if (new Regex(regEx).matches(addressLine)) {
                ValidationRules validationRules2 = validatorRules;
                int minLen = (validationRules2 == null || (address2 = validationRules2.getAddress()) == null || (validations2 = address2.getValidations()) == null || (address3 = validations2.getAddress1()) == null) ? 1 : address3.getMinLen();
                ValidationRules validationRules3 = validatorRules;
                int maxLen = (validationRules3 == null || (address = validationRules3.getAddress()) == null || (validations = address.getValidations()) == null || (address1 = validations.getAddress1()) == null) ? 30 : address1.getMaxLen();
                int length = StringsKt.trim(addressLine).toString().length();
                if (minLen <= length && length <= maxLen) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean validateCardHolderName(@Nullable String name) {
        return validateCardHolderNameMinLength(name) && validateCardHolderNameMaxLength(name) && validateCardHolderNameCharacters(name);
    }

    public final boolean validateCardHolderNameCharacters(@Nullable String name) {
        ValidationObj billingInfo;
        ValidationSet validations;
        ValidationItem cardholderName;
        String regEx;
        if (name == null || name.length() == 0) {
            return false;
        }
        ValidationRules validationRules = validatorRules;
        return (validationRules == null || (billingInfo = validationRules.getBillingInfo()) == null || (validations = billingInfo.getValidations()) == null || (cardholderName = validations.getCardholderName()) == null || (regEx = cardholderName.getRegEx()) == null) ? new Regex(PaymentsConstants.CARDHOLDER_NAME_REGEX).matches(name) : new Regex(regEx).matches(name);
    }

    public final boolean validateCardHolderNameMaxLength(@Nullable String name) {
        ValidationObj billingInfo;
        ValidationSet validations;
        ValidationItem cardholderName;
        if (name == null || name.length() == 0) {
            return false;
        }
        int length = name.length();
        ValidationRules validationRules = validatorRules;
        return length <= ((validationRules == null || (billingInfo = validationRules.getBillingInfo()) == null || (validations = billingInfo.getValidations()) == null || (cardholderName = validations.getCardholderName()) == null) ? 50 : cardholderName.getMaxLen());
    }

    public final boolean validateCardHolderNameMinLength(@Nullable String name) {
        String strReplace$default;
        ValidationObj billingInfo;
        ValidationSet validations;
        ValidationItem cardholderName;
        if (name == null || name.length() == 0 || name == null || (strReplace$default = StringsKt.replace$default(name, " ", "", false, 4, (Object) null)) == null || !(!StringsKt.isBlank(strReplace$default))) {
            return false;
        }
        int length = name.length();
        ValidationRules validationRules = validatorRules;
        return length >= ((validationRules == null || (billingInfo = validationRules.getBillingInfo()) == null || (validations = billingInfo.getValidations()) == null || (cardholderName = validations.getCardholderName()) == null) ? 2 : cardholderName.getMinLen());
    }

    public final boolean validateCity(@NotNull String city) {
        String regEx;
        String strReplace$default;
        ValidationObj address;
        ValidationSet validations;
        ValidationItem city2;
        ValidationObj address2;
        ValidationSet validations2;
        ValidationItem city3;
        ValidationObj address3;
        ValidationSet validations3;
        ValidationItem city4;
        Intrinsics.checkNotNullParameter(city, PaymentsConstants.CARDHOLDER_CITY);
        ValidationRules validationRules = validatorRules;
        if (validationRules == null || (address3 = validationRules.getAddress()) == null || (validations3 = address3.getValidations()) == null || (city4 = validations3.getCity()) == null || (regEx = city4.getRegEx()) == null) {
            regEx = PaymentsConstants.CITY_REGEX;
        }
        if (!new Regex(regEx).matches(city) || city.length() == 0 || (strReplace$default = StringsKt.replace$default(city, " ", "", false, 4, (Object) null)) == null || !(!StringsKt.isBlank(strReplace$default))) {
            return false;
        }
        int length = city.length();
        ValidationRules validationRules2 = validatorRules;
        if (length < ((validationRules2 == null || (address2 = validationRules2.getAddress()) == null || (validations2 = address2.getValidations()) == null || (city3 = validations2.getCity()) == null) ? 2 : city3.getMinLen())) {
            return false;
        }
        int length2 = city.length();
        ValidationRules validationRules3 = validatorRules;
        return length2 <= ((validationRules3 == null || (address = validationRules3.getAddress()) == null || (validations = address.getValidations()) == null || (city2 = validations.getCity()) == null) ? 28 : city2.getMaxLen());
    }

    public final boolean validateCreditCardNumber(@NotNull String cardNumber) {
        Intrinsics.checkNotNullParameter(cardNumber, PaymentsConstants.CARD_NUMBER);
        return new Regex("^[0-9]{14,16}$").matches(StringsKt.replace$default(cardNumber, " ", "", false, 4, (Object) null)) && luhnCheckValidation(StringsKt.replace$default(cardNumber, " ", "", false, 4, (Object) null));
    }

    public final boolean validateExpirationDate(@NotNull String month, @NotNull String year) {
        Intrinsics.checkNotNullParameter(month, "month");
        Intrinsics.checkNotNullParameter(year, "year");
        if (year.length() == 2 || year.length() == 4) {
            int i = Calendar.getInstance().get(1);
            int i2 = Calendar.getInstance().get(2) + 1;
            Calendar calendar = Calendar.getInstance();
            calendar.set(1, i - 20);
            Locale locale = Locale.US;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yy", locale);
            simpleDateFormat.set2DigitYearStart(calendar.getTime());
            String str = new SimpleDateFormat("yyyy", locale).format(simpleDateFormat.parse(year));
            Intrinsics.checkNotNull(str);
            if (Integer.parseInt(str) > i) {
                return true;
            }
            if (Integer.parseInt(str) == i && Integer.parseInt(month) >= i2) {
                return true;
            }
        }
        return false;
    }

    public final boolean validateGiftCardEan(@Nullable String securityCode) {
        IntRange intRange = new IntRange(4, 8);
        Integer numValueOf = securityCode != null ? Integer.valueOf(securityCode.length()) : null;
        return numValueOf != null && intRange.contains(numValueOf.intValue());
    }

    public final boolean validateIssuer(@NotNull String issuer) {
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        return clientSettingsHelper.isIssuerAllowed(issuer);
    }

    public final boolean validateMonth(@Nullable String date) {
        if (date != null && date.length() != 0) {
            try {
                int i = Integer.parseInt(StringsKt.take(StringsKt.replace$default(date, "/", "", false, 4, (Object) null), 2));
                if (1 <= i && i < 13) {
                    return true;
                }
            } catch (NumberFormatException unused) {
            }
        }
        return false;
    }

    public final boolean validateOtherAddressLine(@Nullable String addressLine) {
        String regEx;
        ValidationObj address;
        ValidationSet validations;
        ValidationItem address2;
        ValidationObj address3;
        ValidationSet validations2;
        ValidationItem address4;
        ValidationObj address5;
        ValidationSet validations3;
        ValidationItem address6;
        if (addressLine == null) {
            return true;
        }
        ValidationRules validationRules = validatorRules;
        if (validationRules == null || (address5 = validationRules.getAddress()) == null || (validations3 = address5.getValidations()) == null || (address6 = validations3.getAddress2()) == null || (regEx = address6.getRegEx()) == null) {
            regEx = "";
        }
        if (new Regex(regEx).matches(addressLine)) {
            ValidationRules validationRules2 = validatorRules;
            int minLen = (validationRules2 == null || (address3 = validationRules2.getAddress()) == null || (validations2 = address3.getValidations()) == null || (address4 = validations2.getAddress2()) == null) ? 0 : address4.getMinLen();
            ValidationRules validationRules3 = validatorRules;
            int maxLen = (validationRules3 == null || (address = validationRules3.getAddress()) == null || (validations = address.getValidations()) == null || (address2 = validations.getAddress2()) == null) ? 30 : address2.getMaxLen();
            int length = StringsKt.trim(addressLine).toString().length();
            if (minLen <= length && length <= maxLen) {
                return true;
            }
        }
        return false;
    }

    public final boolean validatePhone(@Nullable String phone, boolean isUsOrCan) throws IOException {
        if (!financialSettingsHelper.getPhoneNumberRequired()) {
            return true;
        }
        if (phone != null) {
            StringBuilder sb = new StringBuilder();
            int length = phone.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = phone.charAt(i);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            String string = sb.toString();
            if (isUsOrCan) {
                return string.length() == 10;
            }
            int length2 = string.length();
            if (5 <= length2 && length2 < 16) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0129  */
    /* JADX WARN: Code duplicated, block: B:102:0x012d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0043  */
    /* JADX WARN: Code duplicated, block: B:47:0x008e  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d2  */
    public final boolean validatePostalCode(@Nullable String postalCode, @Nullable String country) {
        Country country2;
        ValidationObj address;
        ValidationSet validations;
        ValidationItem postal;
        String regExOther;
        Country country3;
        ValidationObj address2;
        ValidationSet validations2;
        ValidationItem postal2;
        String regExGB;
        Country country4;
        ValidationObj address3;
        ValidationSet validations3;
        ValidationItem postal3;
        String regExCA;
        Country country5;
        String regExOther2;
        ValidationObj address4;
        ValidationSet validations4;
        ValidationItem postal4;
        if (Intrinsics.areEqual(country, Locale.US.getCountry())) {
            if (postalCode == null) {
                country5 = selectedCountry;
                if (country5 != null || country5.isPostalRequired()) {
                    return false;
                }
            } else {
                ValidationRules validationRules = validatorRules;
                if (validationRules == null || (address4 = validationRules.getAddress()) == null || (validations4 = address4.getValidations()) == null || (postal4 = validations4.getPostal()) == null || (regExOther2 = postal4.getRegExOther()) == null) {
                    regExOther2 = PaymentsConstants.POSTAL_REGEX;
                }
                if (!new Regex(regExOther2).matches(postalCode) || postalCode == null || postalCode.length() != 5) {
                    country5 = selectedCountry;
                    if (country5 != null) {
                    }
                    return false;
                }
            }
            return true;
        }
        String str = "";
        if (Intrinsics.areEqual(country, Locale.CANADA.getCountry())) {
            if (postalCode == null) {
                country4 = selectedCountry;
                if (country4 != null || country4.isPostalRequired()) {
                    return false;
                }
            } else {
                ValidationRules validationRules2 = validatorRules;
                if (validationRules2 != null && (address3 = validationRules2.getAddress()) != null && (validations3 = address3.getValidations()) != null && (postal3 = validations3.getPostal()) != null && (regExCA = postal3.getRegExCA()) != null) {
                    str = regExCA;
                }
                if (!new Regex(str).matches(postalCode) || StringsKt.isBlank(postalCode)) {
                    country4 = selectedCountry;
                    if (country4 != null) {
                    }
                    return false;
                }
            }
            return true;
        }
        if (Intrinsics.areEqual(country, Locale.UK.getCountry())) {
            if (postalCode == null) {
                country3 = selectedCountry;
                if (country3 != null || country3.isPostalRequired()) {
                    return false;
                }
            } else {
                ValidationRules validationRules3 = validatorRules;
                if (validationRules3 != null && (address2 = validationRules3.getAddress()) != null && (validations2 = address2.getValidations()) != null && (postal2 = validations2.getPostal()) != null && (regExGB = postal2.getRegExGB()) != null) {
                    str = regExGB;
                }
                if (!new Regex(str).matches(postalCode)) {
                    country3 = selectedCountry;
                    if (country3 != null) {
                    }
                    return false;
                }
            }
            return true;
        }
        if (postalCode == null) {
            country2 = selectedCountry;
            if (country2 != null || country2.isPostalRequired()) {
                return false;
            }
        } else {
            ValidationRules validationRules4 = validatorRules;
            if (validationRules4 != null && (address = validationRules4.getAddress()) != null && (validations = address.getValidations()) != null && (postal = validations.getPostal()) != null && (regExOther = postal.getRegExOther()) != null) {
                str = regExOther;
            }
            if (!new Regex(str).matches(postalCode)) {
                country2 = selectedCountry;
                if (country2 != null) {
                }
                return false;
            }
            IntRange intRange = new IntRange(1, 10);
            Integer numValueOf = postalCode != null ? Integer.valueOf(postalCode.length()) : null;
            if (numValueOf == null || !intRange.contains(numValueOf.intValue())) {
                country2 = selectedCountry;
                if (country2 != null) {
                }
                return false;
            }
        }
        return true;
    }

    public final boolean validateSecurityCode(@Nullable String securityCode, @Nullable IssuerNameEnum issuer) {
        if (securityCode != null) {
            if (issuer == null) {
                return new Regex("^[0-9]{3,4}$").matches(securityCode);
            }
            if (WhenMappings.$EnumSwitchMapping$0[issuer.ordinal()] == 1) {
                return securityCode.length() == 4;
            }
            if (securityCode.length() == 3) {
                return true;
            }
        }
        return false;
    }

    public final boolean validateState(@Nullable String state) {
        String regEx;
        ValidationObj address;
        ValidationSet validations;
        ValidationItem state2;
        if (state == null) {
            return true;
        }
        ValidationRules validationRules = validatorRules;
        if (validationRules == null || (address = validationRules.getAddress()) == null || (validations = address.getValidations()) == null || (state2 = validations.getState()) == null || (regEx = state2.getRegEx()) == null) {
            regEx = "";
        }
        return new Regex(regEx).matches(state);
    }

    public final boolean validateStoredCardSecCode(@Nullable DisplayCard displayCard) {
        CardDetails details;
        if ((displayCard != null ? displayCard.getIssuer() : null) == IssuerNameEnum.GC) {
            return validateGiftCardEan(displayCard.getDetails().getSecurityCode());
        }
        return validateSecurityCode((displayCard == null || (details = displayCard.getDetails()) == null) ? null : details.getSecurityCode(), displayCard != null ? displayCard.getIssuer() : null);
    }

    public final boolean validateSvCardNumber(@NotNull String cardNumber) {
        Intrinsics.checkNotNullParameter(cardNumber, PaymentsConstants.CARD_NUMBER);
        return new Regex("^[0-9\\s]{16}$").matches(StringsKt.replace$default(cardNumber, " ", "", false, 4, (Object) null));
    }

    public final boolean validateIssuer(@Nullable IssuerNameEnum issuer) {
        return clientSettingsHelper.isIssuerAllowed(String.valueOf(issuer));
    }

    public final boolean validateExpirationDate(@Nullable String expiryDate) {
        Date date;
        if (expiryDate == null) {
            return false;
        }
        try {
            int length = expiryDate.length();
            if (length == 4) {
                date = new SimpleDateFormat("MMyy", Locale.getDefault()).parse(expiryDate);
            } else {
                if (length != 6) {
                    return false;
                }
                date = new SimpleDateFormat("MMyyyy", Locale.getDefault()).parse(expiryDate);
            }
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            Calendar calendar2 = Calendar.getInstance();
            return calendar.get(1) > calendar2.get(1) || (calendar.get(1) == calendar2.get(1) && calendar.get(2) >= calendar2.get(2));
        } catch (ParseException unused) {
            return false;
        }
    }
}

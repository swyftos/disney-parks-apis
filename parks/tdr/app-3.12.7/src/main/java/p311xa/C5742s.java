package p311xa;

import A8.a;
import A8.b;
import F7.VeriTransError;
import L7.APIError;
import Ua.s;
import android.content.Context;
import java.net.SocketTimeoutException;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ApiException;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.UnavailableException;
import jp.tokyodisneyresort.portalapp.domain.apis.veritrans.VeriTransApiException;
import jp.tokyodisneyresort.portalapp.exceptions.OfflineException;
import jp.tokyodisneyresort.portalapp.utils.O;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: xa.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ErrorExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000K\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0003\bÑ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0005\u001a9\u0010\r\u001a\u00020\u0003\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a/\u0010\u000f\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0019\u0010\u0012\u001a\u00020\u0003*\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0012\u0010\u0013\"\u0015\u0010\u0016\u001a\u00020\t*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\"\u001f\u0010\u0019\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\"\u001f\u0010\u001b\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018\"\u001f\u0010\u001d\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0018\"\u001f\u0010\u001f\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0018\"\u001f\u0010!\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b \u0010\u0018\"\u001f\u0010#\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0018\"\u001f\u0010%\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b$\u0010\u0018\"\u001f\u0010'\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b&\u0010\u0018\"\u001f\u0010)\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b(\u0010\u0018\"\u001f\u0010+\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b*\u0010\u0018\"\u001f\u0010-\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b,\u0010\u0018\"\u001f\u0010/\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b.\u0010\u0018\"\u001f\u00101\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b0\u0010\u0018\"\u001f\u00103\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b2\u0010\u0018\"\u001f\u00105\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b4\u0010\u0018\"\u001f\u00107\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b6\u0010\u0018\"\u001f\u00109\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b8\u0010\u0018\"\u001f\u0010:\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0018\"\u001f\u0010<\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b;\u0010\u0018\"\u001f\u0010>\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b=\u0010\u0018\"\u001f\u0010@\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b?\u0010\u0018\"\u001f\u0010B\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\bA\u0010\u0018\"\u001f\u0010D\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\bC\u0010\u0018\"\u001f\u0010F\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\bE\u0010\u0018\"\u001f\u0010H\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\bG\u0010\u0018\"\u001f\u0010J\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\bI\u0010\u0018\"\u001f\u0010L\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\bK\u0010\u0018\"\u001f\u0010N\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\bM\u0010\u0018\"\u001f\u0010P\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\bO\u0010\u0018\"\u001f\u0010R\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\bQ\u0010\u0018\"\u001f\u0010T\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\bS\u0010\u0018\"\u001f\u0010V\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\bU\u0010\u0018\"\u001f\u0010X\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\bW\u0010\u0018\"\u001f\u0010Z\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\bY\u0010\u0018\"\u001f\u0010\\\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b[\u0010\u0018\"\u001f\u0010^\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b]\u0010\u0018\"\u001f\u0010`\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b_\u0010\u0018\"\u001f\u0010b\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\ba\u0010\u0018\"\u001f\u0010d\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\bc\u0010\u0018\"\u001f\u0010f\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\be\u0010\u0018\"\u001f\u0010h\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\bg\u0010\u0018\"\u001f\u0010j\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\bi\u0010\u0018\"\u001f\u0010l\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\bk\u0010\u0018\"\u001f\u0010n\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\bm\u0010\u0018\"\u001f\u0010p\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\bo\u0010\u0018\"\u001f\u0010r\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\bq\u0010\u0018\"\u001f\u0010t\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\bs\u0010\u0018\"\u001f\u0010v\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\bu\u0010\u0018\"\u001f\u0010x\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\bw\u0010\u0018\"\u001f\u0010z\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\by\u0010\u0018\"\u001f\u0010|\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b{\u0010\u0018\"\u001f\u0010~\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b}\u0010\u0018\" \u0010\u0080\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b\u007f\u0010\u0018\"!\u0010\u0082\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b\u0081\u0001\u0010\u0018\"!\u0010\u0084\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b\u0083\u0001\u0010\u0018\"!\u0010\u0086\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b\u0085\u0001\u0010\u0018\"!\u0010\u0088\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b\u0087\u0001\u0010\u0018\"!\u0010\u008a\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b\u0089\u0001\u0010\u0018\"!\u0010\u008c\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b\u008b\u0001\u0010\u0018\"!\u0010\u008e\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b\u008d\u0001\u0010\u0018\"!\u0010\u0090\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b\u008f\u0001\u0010\u0018\"!\u0010\u0092\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b\u0091\u0001\u0010\u0018\"!\u0010\u0094\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b\u0093\u0001\u0010\u0018\"!\u0010\u0096\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b\u0095\u0001\u0010\u0018\"!\u0010\u0098\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b\u0097\u0001\u0010\u0018\"!\u0010\u009a\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b\u0099\u0001\u0010\u0018\"!\u0010\u009c\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b\u009b\u0001\u0010\u0018\"!\u0010\u009e\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b\u009d\u0001\u0010\u0018\"!\u0010 \u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b\u009f\u0001\u0010\u0018\"!\u0010¢\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b¡\u0001\u0010\u0018\"!\u0010¤\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b£\u0001\u0010\u0018\"!\u0010¦\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b¥\u0001\u0010\u0018\"!\u0010¨\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b§\u0001\u0010\u0018\"!\u0010ª\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b©\u0001\u0010\u0018\"!\u0010¬\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b«\u0001\u0010\u0018\"!\u0010®\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b\u00ad\u0001\u0010\u0018\"!\u0010°\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b¯\u0001\u0010\u0018\"!\u0010²\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b±\u0001\u0010\u0018\"!\u0010´\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b³\u0001\u0010\u0018\"!\u0010¶\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\bµ\u0001\u0010\u0018\"!\u0010¸\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b·\u0001\u0010\u0018\"!\u0010º\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b¹\u0001\u0010\u0018\"!\u0010¼\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b»\u0001\u0010\u0018\"!\u0010¾\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b½\u0001\u0010\u0018\"!\u0010À\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b¿\u0001\u0010\u0018\"!\u0010Â\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\bÁ\u0001\u0010\u0018\"!\u0010Ä\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\bÃ\u0001\u0010\u0018\"!\u0010Æ\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\bÅ\u0001\u0010\u0018\"!\u0010È\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\bÇ\u0001\u0010\u0018\"!\u0010Ê\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\bÉ\u0001\u0010\u0018\"!\u0010Ì\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\bË\u0001\u0010\u0018\"!\u0010Î\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\bÍ\u0001\u0010\u0018\"!\u0010Ð\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\bÏ\u0001\u0010\u0018\"!\u0010Ò\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\bÑ\u0001\u0010\u0018\"!\u0010Ô\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\bÓ\u0001\u0010\u0018\"!\u0010Ö\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\bÕ\u0001\u0010\u0018\"!\u0010Ø\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\b×\u0001\u0010\u0018\"!\u0010Ú\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\bÙ\u0001\u0010\u0018\"!\u0010Ü\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\bÛ\u0001\u0010\u0018\"!\u0010Þ\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\bÝ\u0001\u0010\u0018\"!\u0010à\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\bß\u0001\u0010\u0018\"!\u0010â\u0001\u001a\u00020\t\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u00008F¢\u0006\u0007\u001a\u0005\bá\u0001\u0010\u0018\"(\u0010ç\u0001\u001a\u0005\u0018\u00010ä\u0001\"\u0004\b\u0000\u0010\b*\t\u0012\u0004\u0012\u00028\u00000ã\u00018F¢\u0006\b\u001a\u0006\bå\u0001\u0010æ\u0001\"(\u0010ë\u0001\u001a\u0005\u0018\u00010è\u0001\"\u0004\b\u0000\u0010\b*\t\u0012\u0004\u0012\u00028\u00000ã\u00018F¢\u0006\b\u001a\u0006\bé\u0001\u0010ê\u0001\"\u001c\u0010ç\u0001\u001a\u0005\u0018\u00010ä\u0001*\u00030ì\u00018F¢\u0006\b\u001a\u0006\bí\u0001\u0010î\u0001¨\u0006ï\u0001"}, d2 = {"LL7/a;", "Landroid/content/Context;", "context", "", "i", "(LL7/a;Landroid/content/Context;)Ljava/lang/String;", "c", "", "T", "", "isContinuable", "", "defaultResId", "f", "(Ljava/lang/Throwable;Landroid/content/Context;ZLjava/lang/Integer;)Ljava/lang/String;", "e", "(LL7/a;Landroid/content/Context;ZLjava/lang/Integer;)Ljava/lang/String;", "LF7/d;", "d", "(LF7/d;Landroid/content/Context;)Ljava/lang/String;", "j", "(LL7/a;)Z", "hasDate", "N", "(Ljava/lang/Throwable;)Z", "isInvalidRefreshTokenException", "O", "isInvalidVersionException", "Q", "isMaintenanceException", "P", "isLoginException", "M0", "isRefreshTokenException", "R0", "isScanTicketFailedException", "V0", "isScanTicketRedeemedException", "Q0", "isScanTicketExpiredException", "S0", "isScanTicketInvalidException", "U0", "isScanTicketNotIssuedException", "T0", "isScanTicketNotAdmittedAnnualPassportException", "O0", "isScanTicketAlreadyLinkedMySelfException", "P0", "isScanTicketBothParkNotAdmittedException", "W0", "isScanTicketShellTicketForSelectVPException", "S", "isNotFoundTicket", "V", "isOpenTicketOrderInvalid", "U", "isOpenTicketOrderChangeInvalid", "isOpenTicketNotEnoughInventory", "o", "isAuthAccountDisable", "p", "isAuthAccountSecurityLockedOut", "q", "isAuthRequiredEmailVerification", "r", "isAuthService", "C", "isEntryRequestOffline", "B", "isEntryRequestOffHours", "A", "isEntryRequestInvalidTicket", "D", "isEntryRequestRequestFailed", "z", "isEntryRequestFastPassIssueFailed", "N0", "isRidePhotoLinkException", "p0", "isPhotoOrderExpired", "n0", "isPhotoFailed", "q0", "isPhotoOrderInvalidEmailFormat", "l0", "isPhotoAlreadyPurchased", "k0", "isPhotoAlreadyDownloadable", "r0", "isPhotoPendingPaymentNotFound", "m0", "isPhotoCheckoutExpired", "i0", "isPhotoAlreadyCanceled", "j0", "isPhotoAlreadyCheckedOut", "t0", "isPhotoValidation", "s0", "isPhotoPurchaseTemporarilyClosed", "o0", "isPhotoInvalidQrCode", "l", "isAddPhotoKeyException", "u0", "isPostcode", "H", "isFastPassBookOfferFailedException", "I", "isFastPassCancelEntitlementFailedException", "J", "isFastPassUpdateReasonFailed", "C0", "isPremierAccessLockOfferFailedException", "E0", "isPremierAccessNotEnoughInVentoryException", "x0", "isPremierAccessConflictDetectedException", "v0", "isPremierAccessCheckoutFailed", "w0", "isPremierAccessCheckoutFailedGoBack", "B0", "isPremierAccessInvalidEmailFormat", "D0", "isPremierAccessNotEnoughAllInventory", "y0", "isPremierAccessEntertainmentConflictDetected", "A0", "isPremierAccessEntertainmentNotEnoughInventory", "z0", "isPremierAccessEntertainmentLockOfferFailed", "L0", "isPriorityPassRetrieveFacilityFailed", "H0", "isPriorityPassConflictDetectedException", "J0", "isPriorityPassNotEnoughInventoryException", "K0", "isPriorityPassNotOfferStatusException", "I0", "isPriorityPassLockOfferFailed", "F0", "isPriorityPassBookOfferFailed", "G0", "isPriorityPassCancelEntitlementFailedException", "d1", "isStandbyPassAttractionRetrieveAttractionFailed", "Z0", "isStandbyPassAttractionConflictDetectedException", "b1", "isStandbyPassAttractionNotEnoughInventoryException", "c1", "isStandbyPassAttractionNotOfferStatusException", "a1", "isStandbyPassAttractionLockOfferFailedException", "Y0", "isStandbyPassAttractionCancelEntitlementFailedException", "X0", "isStandbyPassAttractionBookOfferFailedException", "t", "isCheckInExcludedTime", "h1", "isStandbyPassNotEnoughAllInventory", "i1", "isStandbyPassNotEnoughInventory", "f1", "isStandbyPassConflictDetected", "g1", "isStandbyPassLockOfferFailed", "e1", "isStandbyPassBookOfferFaild", "y", "isCheckedInException", "s", "isBuildingCodeError", "u", "isCheckInNehopsBatchError", "v", "isCheckInNehopsReservationError", "w", "isCheckInNehopsReservationStatusError", "R", "isNehopsExceptionError", "x", "isCheckInNotReserverAndNotAssigned", "G", "isErrorWaitDownload", "E", "isErrorAttentionDownload", "F", "isErrorAuthDownload", "m", "isAddressNotFound", "n", "isAddressOverseas", "Y", "isPartyGroupNotExistException", "Z", "isPartyGroupNotJoinedException", "a0", "isPartyGroupPastDateException", "W", "isPartyGroupAlreadyJoinedException", "X", "isPartyGroupMemberNotFoundException", "g0", "isPartyReservationNotFoundException", "h0", "isPartyReservationNotOnlineCheckinException", "f0", "isPartyOnlineCheckinGroupNotReserverException", "b0", "isPartyOnlineCheckinGroupCapacityOverException", "c0", "isPartyOnlineCheckinGroupMemberAlreadyFixedException", "d0", "isPartyOnlineCheckinGroupNotFoundException", "e0", "isPartyOnlineCheckinGroupNotJoinedException", "M", "isFutureMultiOwnerTicketNotFound", "L", "isFutureMultiEntitlementNotFound", "K", "isFutureMultiAssignUserNotFound", "LA8/a;", "Ljp/tokyodisneyresort/portalapp/domain/apis/exceptions/ApiException;", "a", "(LA8/a;)Ljp/tokyodisneyresort/portalapp/domain/apis/exceptions/ApiException;", "apiException", "Ljp/tokyodisneyresort/portalapp/domain/apis/veritrans/VeriTransApiException;", "k", "(LA8/a;)Ljp/tokyodisneyresort/portalapp/domain/apis/veritrans/VeriTransApiException;", "veriTransApiException", "LA8/b;", "b", "(LA8/b;)Ljp/tokyodisneyresort/portalapp/domain/apis/exceptions/ApiException;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C5742s {
    public static final <T extends Throwable> boolean A(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.entryRequest.invalidTicket");
        }
        return false;
    }

    public static final <T extends Throwable> boolean A0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.premierAccess.entertainment.notEnoughInventory");
        }
        return false;
    }

    public static final <T extends Throwable> boolean B(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.entryRequest.offHours");
        }
        return false;
    }

    public static final <T extends Throwable> boolean B0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.premierAccess.invalidEmailFormat");
        }
        return false;
    }

    public static final <T extends Throwable> boolean C(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.entryRequest.offline");
        }
        return false;
    }

    public static final <T extends Throwable> boolean C0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.premierAccess.lockOfferFailed");
        }
        return false;
    }

    public static final <T extends Throwable> boolean D(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.entryRequest.offerFailed");
        }
        return false;
    }

    public static final <T extends Throwable> boolean D0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.premierAccess.notEnoughAllInventory");
        }
        return false;
    }

    public static final <T extends Throwable> boolean E(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.d("error.nehops", "10001") || apiException.d("error.nehops", "10003");
        }
        return false;
    }

    public static final <T extends Throwable> boolean E0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.premierAccess.notEnoughInventory");
        }
        return false;
    }

    public static final <T extends Throwable> boolean F(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.d("error.nehops", "10005");
        }
        return false;
    }

    public static final <T extends Throwable> boolean F0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.priorityPass.bookOfferFailed");
        }
        return false;
    }

    public static final <T extends Throwable> boolean G(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.d("error.nehops", "10000") || apiException.d("error.nehops", "10004");
        }
        return false;
    }

    public static final <T extends Throwable> boolean G0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.priorityPass.cancelEntitlementFailed");
        }
        return false;
    }

    public static final <T extends Throwable> boolean H(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.fastpass.bookOfferFailed");
        }
        return false;
    }

    public static final <T extends Throwable> boolean H0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.priorityPass.conflictDetected");
        }
        return false;
    }

    public static final <T extends Throwable> boolean I(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.fastpass.cancelEntitlementFailed");
        }
        return false;
    }

    public static final <T extends Throwable> boolean I0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.priorityPass.lockOfferFailed");
        }
        return false;
    }

    public static final <T extends Throwable> boolean J(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.fastpass.updateReasonFailed");
        }
        return false;
    }

    public static final <T extends Throwable> boolean J0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.priorityPass.notEnoughInventory");
        }
        return false;
    }

    public static final <T extends Throwable> boolean K(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.futureMulti.assignUser.notFound");
        }
        return false;
    }

    public static final <T extends Throwable> boolean K0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.priorityPass.notOfferStatus");
        }
        return false;
    }

    public static final <T extends Throwable> boolean L(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.futureMulti.entitlement.notFound");
        }
        return false;
    }

    public static final <T extends Throwable> boolean L0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.priorityPass.retrieveFacilityFailed");
        }
        return false;
    }

    public static final <T extends Throwable> boolean M(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.futureMulti.ownerTicket.notFound");
        }
        return false;
    }

    public static final <T extends Throwable> boolean M0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.invalidRefreshToken", "error.authentication.accountDisable", "error.authentication.accountSecurityLockedOut", "error.authentication.requiredEmailVerification", "error.authentication.serviceError");
        }
        return false;
    }

    public static final <T extends Throwable> boolean N(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.invalidRefreshToken");
        }
        return false;
    }

    public static final <T extends Throwable> boolean N0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.photo.ridePhotoLink.invalidPhotoNumber", "error.photo.ridePhotoLink.invalidCurrentDay", "error.photo.ridePhotoLink.invalidAlreadyLinked", "error.photo.ridePhotoLink.invalidLinkCount", "error.photo.ridePhotoLink.invalidLinkInterval");
        }
        return false;
    }

    public static final <T extends Throwable> boolean O(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.invalidVersion");
        }
        return false;
    }

    public static final <T extends Throwable> boolean O0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.scanTicket.alreadyLinkedMyself");
        }
        return false;
    }

    public static final <T extends Throwable> boolean P(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.authentication.limitedByUsernameLength", "error.authentication.limitedByAgeBand", "error.authentication.accountDisable", "error.authentication.accountSecurityLockedOut", "error.authentication.requiredEmailVerification");
        }
        return false;
    }

    public static final <T extends Throwable> boolean P0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.scanTicket.bothParkNotAdmitted");
        }
        return false;
    }

    public static final <T extends Throwable> boolean Q(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.systemMaintenance", "error.systemMaintenance.reservation.emergency", "error.systemMaintenance.reservation.planning", "error.systemMaintenance.entryRequest", "error.systemMaintenance.photo", "error.systemMaintenance.mobileOrder");
        }
        return false;
    }

    public static final <T extends Throwable> boolean Q0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.scanTicket.expired");
        }
        return false;
    }

    public static final <T extends Throwable> boolean R(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.nehops");
        }
        return false;
    }

    public static final <T extends Throwable> boolean R0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.scanTicket.failed");
        }
        return false;
    }

    public static final <T extends Throwable> boolean S(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.ticketNotFound");
        }
        return false;
    }

    public static final <T extends Throwable> boolean S0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.scanTicket.invalid");
        }
        return false;
    }

    public static final <T extends Throwable> boolean T(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.openTicket.order.notEnoughInventory");
        }
        return false;
    }

    public static final <T extends Throwable> boolean T0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.scanTicket.notAdmittedAnnualPassport");
        }
        return false;
    }

    public static final <T extends Throwable> boolean U(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.openTicket.order.change.invalid");
        }
        return false;
    }

    public static final <T extends Throwable> boolean U0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.scanTicket.nonIssued");
        }
        return false;
    }

    public static final <T extends Throwable> boolean V(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.openTicket.order.invalid");
        }
        return false;
    }

    public static final <T extends Throwable> boolean V0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.scanTicket.redeemed");
        }
        return false;
    }

    public static final <T extends Throwable> boolean W(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.party.group.alreadyJoined");
        }
        return false;
    }

    public static final <T extends Throwable> boolean W0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.scanTicket.shellTicketForSelectVP");
        }
        return false;
    }

    public static final <T extends Throwable> boolean X(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.party.group.memberNotFound");
        }
        return false;
    }

    public static final <T extends Throwable> boolean X0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.sbpAttraction.bookOfferFailed");
        }
        return false;
    }

    public static final <T extends Throwable> boolean Y(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.party.group.notFound", "error.party.group.alreadyDissolved");
        }
        return false;
    }

    public static final <T extends Throwable> boolean Y0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.sbpAttraction.cancelEntitlementFailed");
        }
        return false;
    }

    public static final <T extends Throwable> boolean Z(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.party.group.notJoined");
        }
        return false;
    }

    public static final <T extends Throwable> boolean Z0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.sbpAttraction.conflictDetected");
        }
        return false;
    }

    public static final <T> ApiException a(a<T> aVar) {
        C4448t.f(aVar, "<this>");
        Throwable thB = aVar.getError();
        if (thB instanceof ApiException) {
            return (ApiException) thB;
        }
        return null;
    }

    public static final <T extends Throwable> boolean a0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.party.group.pastDate");
        }
        return false;
    }

    public static final <T extends Throwable> boolean a1(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.sbpAttraction.lockOfferFailed");
        }
        return false;
    }

    public static final ApiException b(b bVar) {
        C4448t.f(bVar, "<this>");
        Throwable thB = bVar.getError();
        if (thB instanceof ApiException) {
            return (ApiException) thB;
        }
        return null;
    }

    public static final <T extends Throwable> boolean b0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.party.onlineCheckinGroup.capacityOver");
        }
        return false;
    }

    public static final <T extends Throwable> boolean b1(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.sbpAttraction.notEnoughInventory");
        }
        return false;
    }

    public static final String c(APIError c1429a, Context context) {
        String strH;
        C4448t.f(c1429a, "<this>");
        C4448t.f(context, "context");
        Date dateB = c1429a.getEndAt();
        if (dateB == null) {
            return "";
        }
        String string = context.getString(R$string.label_date_format_9);
        C4448t.e(string, "getString(...)");
        String strA = O.a(dateB, string);
        return (strA == null || (strH = s.H(strA, "May.", "May", false, 4, null)) == null) ? "" : strH;
    }

    public static final <T extends Throwable> boolean c0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.party.onlineCheckinGroup.memberAlreadyFixed");
        }
        return false;
    }

    public static final <T extends Throwable> boolean c1(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.sbpAttraction.notOfferStatus");
        }
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final String d(VeriTransError dVar, Context context) {
        C4448t.f(dVar, "<this>");
        C4448t.f(context, "context");
        String strA = dVar.getCode();
        switch (strA.hashCode()) {
            case -1982559700:
                if (!strA.equals("invalid_token_api_key")) {
                    return "";
                }
                break;
            case -1888295979:
                if (!strA.equals("missing_card_expire")) {
                    return "";
                }
                String string = context.getString(R$string.label_veritrans_missing_card_expire);
                C4448t.e(string, "getString(...)");
                return string;
            case -1633500673:
                if (!strA.equals("missing_card_number")) {
                    return "";
                }
                String string2 = context.getString(R$string.label_veritrans_missing_card_number);
                C4448t.e(string2, "getString(...)");
                return string2;
            case -358283272:
                if (!strA.equals("system_error")) {
                    return "";
                }
                break;
            case 36745215:
                if (!strA.equals("digit_check_error")) {
                    return "";
                }
                String string3 = context.getString(R$string.label_veritrans_digit_check_error);
                C4448t.e(string3, "getString(...)");
                return string3;
            case 504562406:
                if (!strA.equals("invalid_card_expire")) {
                    return "";
                }
                String string4 = context.getString(R$string.label_veritrans_invalid_card_expire);
                C4448t.e(string4, "getString(...)");
                return string4;
            case 526973750:
                if (!strA.equals("invalid_lang")) {
                    return "";
                }
                break;
            case 583002971:
                if (!strA.equals("missing_token_api_key")) {
                    return "";
                }
                break;
            case 651593190:
                if (!strA.equals("invalid_cardholder_name")) {
                    return "";
                }
                String string5 = context.getString(R$string.label_veritrans_invalid_cardholder_name);
                C4448t.e(string5, "getString(...)");
                return string5;
            case 759357712:
                if (!strA.equals("invalid_card_number")) {
                    return "";
                }
                String string6 = context.getString(R$string.label_veritrans_invalid_card_number);
                C4448t.e(string6, "getString(...)");
                return string6;
            case 1162756847:
                if (!strA.equals("invalid_request_format")) {
                    return "";
                }
                break;
            case 1201078084:
                if (!strA.equals("invalid_security_code")) {
                    return "";
                }
                String string7 = context.getString(R$string.label_veritrans_invalid_security_code);
                C4448t.e(string7, "getString(...)");
                return string7;
            case 1499952307:
                if (!strA.equals("unauthorized_merchant")) {
                    return "";
                }
                break;
            default:
                return "";
        }
        String string8 = context.getString(R$string.label_veritrans_system_error);
        C4448t.e(string8, "getString(...)");
        return string8;
    }

    public static final <T extends Throwable> boolean d0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.party.onlineCheckinGroup.notFound");
        }
        return false;
    }

    public static final <T extends Throwable> boolean d1(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.sbpAttraction.retrieveFacilityFailed");
        }
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final String e(APIError c1429a, Context context, boolean z10, Integer num) {
        C4448t.f(c1429a, "<this>");
        C4448t.f(context, "context");
        String strC = c1429a.getMessage();
        if (strC != null) {
            if (strC.length() <= 0) {
                strC = null;
            }
            if (strC != null) {
                return strC;
            }
        }
        String string = num != null ? context.getString(num.intValue()) : null;
        if (string != null) {
            return string;
        }
        String strA = c1429a.getCode();
        switch (strA.hashCode()) {
            case -2021898498:
                if (!strA.equals("error.systemMaintenance")) {
                    return "";
                }
                break;
            case -2013419755:
                if (!strA.equals("error.fastpass.cancelEntitlementFailed")) {
                    return "";
                }
                String string2 = context.getString(R$string.label_fastpass_cancel_entitlement_failed);
                C4448t.e(string2, "getString(...)");
                return string2;
            case -1851709572:
                if (!strA.equals("error.scanTicket.failed")) {
                    return "";
                }
                String string3 = context.getString(R$string.label_scan_ticket_failed);
                C4448t.e(string3, "getString(...)");
                return string3;
            case -1781518675:
                if (!strA.equals("error.systemMaintenance.entryRequest")) {
                    return "";
                }
                break;
            case -1740296871:
                if (!strA.equals("error.invalidAuth")) {
                    return "";
                }
                String string4 = context.getString(R$string.label_invalid_auth);
                C4448t.e(string4, "getString(...)");
                return string4;
            case -1653181301:
                if (!strA.equals("error.entryRequest.offHours")) {
                    return "";
                }
                String string5 = context.getString(R$string.label_entry_request_off_hours);
                C4448t.e(string5, "getString(...)");
                return string5;
            case -1387919691:
                if (!strA.equals("error.fastpass.bookOfferFailed")) {
                    return "";
                }
                String string6 = context.getString(R$string.label_fastpass_book_offer_failed);
                C4448t.e(string6, "getString(...)");
                return string6;
            case -1174500132:
                if (!strA.equals("error.systemMaintenance.mobileOrder")) {
                    return "";
                }
                break;
            case -1074218174:
                if (!strA.equals("error.systemMaintenance.photo")) {
                    return "";
                }
                break;
            case -1067461977:
                if (!strA.equals("error.authentication.accountSecurityLockedOut")) {
                    return "";
                }
                String string7 = context.getString(R$string.label_auth_account_security_locked_out);
                C4448t.e(string7, "getString(...)");
                return string7;
            case -474231000:
                if (!strA.equals("error.authentication.requiredEmailVerification")) {
                    return "";
                }
                String string8 = context.getString(R$string.label_auth_required_email_verification);
                C4448t.e(string8, "getString(...)");
                return string8;
            case -126403960:
                if (!strA.equals("error.standbyPass.notEnoughAllInventory")) {
                    return "";
                }
                String string9 = context.getString(R$string.label_standby_pass_not_enough_all_inventory);
                C4448t.e(string9, "getString(...)");
                return string9;
            case 111114188:
                if (!strA.equals("error.payment.rateLimited")) {
                    return "";
                }
                String string10 = context.getString(R$string.label_payment_rate_limited);
                C4448t.e(string10, "getString(...)");
                return string10;
            case 182727883:
                if (!strA.equals("error.authentication.accountDisable")) {
                    return "";
                }
                String string11 = context.getString(R$string.label_auth_account_disable);
                C4448t.e(string11, "getString(...)");
                return string11;
            case 364372871:
                if (!strA.equals("error.invalidVersion")) {
                    return "";
                }
                String string12 = context.getString(R$string.label_invalid_version);
                C4448t.e(string12, "getString(...)");
                return string12;
            case 432358517:
                if (!strA.equals("error.photo.photoExpired")) {
                    return "";
                }
                String string13 = context.getString(R$string.label_photo_expired);
                C4448t.e(string13, "getString(...)");
                return string13;
            case 779022040:
                if (!strA.equals("error.entryRequest.offline")) {
                    return "";
                }
                String string14 = context.getString(R$string.label_entry_request_offline);
                C4448t.e(string14, "getString(...)");
                return string14;
            case 779049828:
                if (!strA.equals("error.sbpAttraction.cancelEntitlementFailed")) {
                    return "";
                }
                String string15 = context.getString(R$string.label_fastpass_cancel_entitlement_failed);
                C4448t.e(string15, "getString(...)");
                return string15;
            case 793433743:
                if (!strA.equals("error.invalidRefreshToken")) {
                    return "";
                }
                String string16 = context.getString(R$string.label_invalid_refresh_token);
                C4448t.e(string16, "getString(...)");
                return string16;
            case 981752099:
                if (!strA.equals("error.authentication.serviceError")) {
                    return "";
                }
                String string17 = context.getString(R$string.label_error_server_unavailable);
                C4448t.e(string17, "getString(...)");
                return string17;
            case 1054563375:
                if (!strA.equals("error.systemMaintenance.reservation.planning")) {
                    return "";
                }
                break;
            case 1193225029:
                if (!strA.equals("error.bannedWords")) {
                    return "";
                }
                String string18 = context.getString(R$string.label_banned_words);
                C4448t.e(string18, "getString(...)");
                return string18;
            case 1454032237:
                if (!strA.equals("error.photo.orderUniqueIdExpired")) {
                    return "";
                }
                String string19 = context.getString(R$string.label_order_unique_id_expired);
                C4448t.e(string19, "getString(...)");
                return string19;
            case 1555253528:
                if (!strA.equals("error.entryRequest.invalidTicket")) {
                    return "";
                }
                String string20 = context.getString(R$string.label_error_included_entry_request_disabled_ticket);
                C4448t.e(string20, "getString(...)");
                return string20;
            case 1589959293:
                if (!strA.equals("error.authentication.limitedByUsernameLength")) {
                    return "";
                }
                String string21 = context.getString(R$string.label_auth_limited_by_user_name_length);
                C4448t.e(string21, "getString(...)");
                return string21;
            case 1705754689:
                if (!strA.equals("error.ticketNotFound")) {
                    return "";
                }
                String string22 = context.getString(R$string.label_not_found_ticket_error);
                C4448t.e(string22, "getString(...)");
                return string22;
            case 1832815571:
                if (!strA.equals("error.authentication.limitedByAgeBand")) {
                    return "";
                }
                String string23 = context.getString(R$string.label_auth_limited_by_age_band);
                C4448t.e(string23, "getString(...)");
                return string23;
            case 2026791844:
                if (!strA.equals("error.payment.internalCredit")) {
                    return "";
                }
                String string24 = context.getString(R$string.label_payment_internal_credit);
                C4448t.e(string24, "getString(...)");
                return string24;
            case 2064167265:
                if (!strA.equals("error.photo.addressNotFound")) {
                    return "";
                }
                String string25 = context.getString(R$string.label_address_api_error_message);
                C4448t.e(string25, "getString(...)");
                return string25;
            case 2139646719:
                if (!strA.equals("error.systemMaintenance.reservation.emergency")) {
                    return "";
                }
                break;
            default:
                return "";
        }
        if (j(c1429a) && z10) {
            String string26 = context.getString(R$string.label_system_maintenance_continuable, i(c1429a, context), c(c1429a, context));
            C4448t.c(string26);
            return string26;
        }
        if (j(c1429a) && !z10) {
            String string27 = context.getString(R$string.label_system_maintenance, i(c1429a, context), c(c1429a, context));
            C4448t.c(string27);
            return string27;
        }
        if (j(c1429a) || !z10) {
            String string28 = context.getString(R$string.label_system_maintenance_no_date);
            C4448t.c(string28);
            return string28;
        }
        String string29 = context.getString(R$string.label_system_maintenance_no_date_continuable);
        C4448t.c(string29);
        return string29;
    }

    public static final <T extends Throwable> boolean e0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.party.onlineCheckinGroup.notJoined");
        }
        return false;
    }

    public static final <T extends Throwable> boolean e1(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.standbyPass.bookOfferFailed");
        }
        return false;
    }

    public static final <T extends Throwable> String f(T t10, Context context, boolean z10, Integer num) {
        C4448t.f(t10, "<this>");
        C4448t.f(context, "context");
        if (t10 instanceof ApiException) {
            return e(((ApiException) t10).a(), context, z10, num);
        }
        if (t10 instanceof VeriTransApiException) {
            return d(((VeriTransApiException) t10).getError(), context);
        }
        if (t10 instanceof OfflineException) {
            String string = context.getString(R$string.label_error_network_offline);
            C4448t.e(string, "getString(...)");
            return string;
        }
        if (t10 instanceof SocketTimeoutException) {
            String string2 = context.getString(R$string.label_error_network_timeout);
            C4448t.e(string2, "getString(...)");
            return string2;
        }
        if (t10 instanceof UnavailableException) {
            String string3 = context.getString(z10 ? R$string.label_error_server_unavailable_continuable : R$string.label_error_server_unavailable);
            C4448t.e(string3, "getString(...)");
            return string3;
        }
        if (t10 instanceof ServerErrorException) {
            String string4 = context.getString(R$string.label_error_server_error);
            C4448t.e(string4, "getString(...)");
            return string4;
        }
        String string5 = context.getString(R$string.label_snack_bar_title_error);
        C4448t.e(string5, "getString(...)");
        return string5;
    }

    public static final <T extends Throwable> boolean f0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.party.onlineCheckinGroup.notReserver");
        }
        return false;
    }

    public static final <T extends Throwable> boolean f1(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.standbyPass.conflictDetected");
        }
        return false;
    }

    public static /* synthetic */ String g(APIError c1429a, Context context, boolean z10, Integer num, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            num = null;
        }
        return e(c1429a, context, z10, num);
    }

    public static final <T extends Throwable> boolean g0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.party.reservation.notFound");
        }
        return false;
    }

    public static final <T extends Throwable> boolean g1(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.standbyPass.lockOfferFailed");
        }
        return false;
    }

    public static /* synthetic */ String h(Throwable th, Context context, boolean z10, Integer num, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            num = null;
        }
        return f(th, context, z10, num);
    }

    public static final <T extends Throwable> boolean h0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.party.reservation.notOnlineCheckin");
        }
        return false;
    }

    public static final <T extends Throwable> boolean h1(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.standbyPass.notEnoughAllInventory");
        }
        return false;
    }

    public static final String i(APIError c1429a, Context context) {
        String strH;
        C4448t.f(c1429a, "<this>");
        C4448t.f(context, "context");
        Date dateD = c1429a.getStartAt();
        if (dateD == null) {
            return "";
        }
        String string = context.getString(R$string.label_date_format_9);
        C4448t.e(string, "getString(...)");
        String strA = O.a(dateD, string);
        return (strA == null || (strH = s.H(strA, "May.", "May", false, 4, null)) == null) ? "" : strH;
    }

    public static final <T extends Throwable> boolean i0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.photo.canceledOrder");
        }
        return false;
    }

    public static final <T extends Throwable> boolean i1(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.standbyPass.notEnoughInventory");
        }
        return false;
    }

    public static final boolean j(APIError c1429a) {
        C4448t.f(c1429a, "<this>");
        return (c1429a.getStartAt() == null || c1429a.getEndAt() == null) ? false : true;
    }

    public static final <T extends Throwable> boolean j0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.photo.alreadyCheckedOut");
        }
        return false;
    }

    public static final <T> VeriTransApiException k(a<T> aVar) {
        C4448t.f(aVar, "<this>");
        Throwable thB = aVar.getError();
        if (thB instanceof VeriTransApiException) {
            return (VeriTransApiException) thB;
        }
        return null;
    }

    public static final <T extends Throwable> boolean k0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.photo.alreadyDownloadable");
        }
        return false;
    }

    public static final <T extends Throwable> boolean l(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.photo.photokey.alreadyLinkedToMyself", "error.photo.photokey.alreadyLinkedToAnother", "error.photo.photokey.notLinkedImage", "error.photo.photokey.notFound", "error.photo.photokey.disabled");
        }
        return false;
    }

    public static final <T extends Throwable> boolean l0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.photo.alreadyPurchased");
        }
        return false;
    }

    public static final <T extends Throwable> boolean m(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.onlineCheckin.addressNotFound");
        }
        return false;
    }

    public static final <T extends Throwable> boolean m0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.photo.orderCheckoutPhotoExpired");
        }
        return false;
    }

    public static final <T extends Throwable> boolean n(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.onlineCheckin.address.overseas");
        }
        return false;
    }

    public static final <T extends Throwable> boolean n0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.photo.orderFailed");
        }
        return false;
    }

    public static final <T extends Throwable> boolean o(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.authentication.accountDisable");
        }
        return false;
    }

    public static final <T extends Throwable> boolean o0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.photo.invalidQrCode");
        }
        return false;
    }

    public static final <T extends Throwable> boolean p(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.authentication.accountSecurityLockedOut");
        }
        return false;
    }

    public static final <T extends Throwable> boolean p0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.photo.photoExpired", "error.photo.orderUniqueIdExpired");
        }
        return false;
    }

    public static final <T extends Throwable> boolean q(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.authentication.requiredEmailVerification");
        }
        return false;
    }

    public static final <T extends Throwable> boolean q0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.photo.invalidEmailFormat");
        }
        return false;
    }

    public static final <T extends Throwable> boolean r(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.authentication.serviceError");
        }
        return false;
    }

    public static final <T extends Throwable> boolean r0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.photo.orderPendingPaymentNotFound");
        }
        return false;
    }

    public static final <T extends Throwable> boolean s(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.buildingCode.invalid");
        }
        return false;
    }

    public static final <T extends Throwable> boolean s0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.photo.purchaseTemporarilyClosed");
        }
        return false;
    }

    public static final <T extends Throwable> boolean t(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.smartcheckin.excluded.time");
        }
        return false;
    }

    public static final <T extends Throwable> boolean t0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.photo.validation");
        }
        return false;
    }

    public static final <T extends Throwable> boolean u(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.d("error.nehops", "10000");
        }
        return false;
    }

    public static final <T extends Throwable> boolean u0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.photo.addressNotFound");
        }
        return false;
    }

    public static final <T extends Throwable> boolean v(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.invalid");
        }
        return false;
    }

    public static final <T extends Throwable> boolean v0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.premierAccess.checkoutFailed");
        }
        return false;
    }

    public static final <T extends Throwable> boolean w(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.d("error.nehops", "10003");
        }
        return false;
    }

    public static final <T extends Throwable> boolean w0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.premierAccess.checkoutFailed.goBack");
        }
        return false;
    }

    public static final <T extends Throwable> boolean x(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.onlineCheckin.notReserverAndNotAssigned");
        }
        return false;
    }

    public static final <T extends Throwable> boolean x0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.premierAccess.conflictDetected");
        }
        return false;
    }

    public static final <T extends Throwable> boolean y(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.smartcheckin.duplicate");
        }
        return false;
    }

    public static final <T extends Throwable> boolean y0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.premierAccess.entertainment.conflictDetected");
        }
        return false;
    }

    public static final <T extends Throwable> boolean z(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.entryRequest.fastPassIssueFailed");
        }
        return false;
    }

    public static final <T extends Throwable> boolean z0(T t10) {
        C4448t.f(t10, "<this>");
        ApiException apiException = t10 instanceof ApiException ? (ApiException) t10 : null;
        if (apiException != null) {
            return apiException.c("error.premierAccess.entertainment.lockOfferFailed");
        }
        return false;
    }
}

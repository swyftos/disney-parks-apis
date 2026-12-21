package M6;

import O6.Library;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.disney.id.android.Guest;
import com.mikepenz.aboutlibraries.ui.LibsActivity;
import java.io.Serializable;
import java.util.Comparator;
import java.util.HashMap;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: LibsBuilder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b[\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00002\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\rJ\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\rJ\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\rJ%\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001a2\f\b\u0002\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001f\u0010 R(\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00140!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u0010,\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010#\u001a\u0004\b*\u0010%\"\u0004\b+\u0010'R*\u00100\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010#\u001a\u0004\b.\u0010%\"\u0004\b/\u0010'R\"\u00106\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010\u001f\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010:\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010\u001f\u001a\u0004\b8\u00103\"\u0004\b9\u00105R\"\u0010>\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010\u001f\u001a\u0004\b<\u00103\"\u0004\b=\u00105R*\u0010G\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR*\u0010O\u001a\u0004\u0018\u00010\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0004\bH\u0010I\u0012\u0004\bN\u0010\u0003\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR*\u0010\u000b\u001a\u00020\n2\u0006\u0010P\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010\u001f\u001a\u0004\bR\u00103\"\u0004\bS\u00105R\"\u0010W\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010\u001f\u001a\u0004\bU\u00103\"\u0004\bV\u00105R*\u0010\\\u001a\u0004\u0018\u00010\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0004\bX\u0010I\u0012\u0004\b[\u0010\u0003\u001a\u0004\bY\u0010K\"\u0004\bZ\u0010MR*\u0010\u000e\u001a\u00020\n2\u0006\u0010P\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010\u001f\u001a\u0004\b^\u00103\"\u0004\b_\u00105R\"\u0010\u0018\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010\u001f\u001a\u0004\ba\u00103\"\u0004\bb\u00105R*\u0010g\u001a\u0004\u0018\u00010\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0004\bc\u0010I\u0012\u0004\bf\u0010\u0003\u001a\u0004\bd\u0010K\"\u0004\be\u0010MR*\u0010\u0010\u001a\u00020\n2\u0006\u0010P\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\u001f\u001a\u0004\bT\u00103\"\u0004\bh\u00105R\"\u0010m\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010i\u001a\u0004\bc\u0010j\"\u0004\bk\u0010lR$\u0010o\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010i\u001a\u0004\b\"\u0010j\"\u0004\bn\u0010lR*\u0010s\u001a\u0004\u0018\u00010\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0004\b$\u0010I\u0012\u0004\br\u0010\u0003\u001a\u0004\bp\u0010K\"\u0004\bq\u0010MR*\u0010\u0012\u001a\u00020\n2\u0006\u0010P\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\u001f\u001a\u0004\bX\u00103\"\u0004\bt\u00105R$\u0010w\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010i\u001a\u0004\bH\u0010j\"\u0004\bv\u0010lR*\u0010{\u001a\u0004\u0018\u00010\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0004\bC\u0010I\u0012\u0004\bz\u0010\u0003\u001a\u0004\bx\u0010K\"\u0004\by\u0010MR*\u0010~\u001a\u00020\n2\u0006\u0010P\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b|\u0010\u001f\u001a\u0004\b`\u00103\"\u0004\b}\u00105R.\u0010\u0083\u0001\u001a\u0004\u0018\u00010\n8\u0000@\u0000X\u0080\u000e¢\u0006\u001b\n\u0004\b\u007f\u0010I\u0012\u0005\b\u0082\u0001\u0010\u0003\u001a\u0005\b\u0080\u0001\u0010K\"\u0005\b\u0081\u0001\u0010MR,\u0010\u0085\u0001\u001a\u00020\n2\u0006\u0010P\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0013\n\u0004\bR\u0010\u001f\u001a\u0004\b]\u00103\"\u0005\b\u0084\u0001\u00105R$\u0010\u0087\u0001\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\bU\u0010\u001f\u001a\u0004\bQ\u00103\"\u0005\b\u0086\u0001\u00105R&\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\ba\u0010i\u001a\u0004\b)\u0010j\"\u0005\b\u0088\u0001\u0010lR&\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b^\u0010i\u001a\u0004\b-\u0010j\"\u0005\b\u008a\u0001\u0010lR&\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b<\u0010i\u001a\u0004\b1\u0010j\"\u0005\b\u008c\u0001\u0010lR&\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\bd\u0010i\u001a\u0004\b7\u0010j\"\u0005\b\u008e\u0001\u0010lR&\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\bp\u0010i\u001a\u0004\b;\u0010j\"\u0005\b\u0090\u0001\u0010lR'\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b\u0080\u0001\u0010i\u001a\u0004\bA\u0010j\"\u0005\b\u0092\u0001\u0010lR&\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\bx\u0010i\u001a\u0005\b\u0094\u0001\u0010j\"\u0005\b\u0095\u0001\u0010lR%\u0010\u0098\u0001\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\bJ\u0010\u001f\u001a\u0005\b\u0096\u0001\u00103\"\u0005\b\u0097\u0001\u00105R%\u0010\u009b\u0001\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\bY\u0010\u001f\u001a\u0005\b\u0099\u0001\u00103\"\u0005\b\u009a\u0001\u00105R(\u0010¡\u0001\u001a\u00030\u009c\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u001d\u0010\u009d\u0001\u001a\u0005\bu\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001Rd\u0010§\u0001\u001aK\u0012\u0004\u0012\u00020\u0014\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140¢\u00010¢\u0001j-\u0012\u0004\u0012\u00020\u0014\u0012\"\u0012 \u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140¢\u0001j\u000f\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014`£\u0001`£\u00018\u0006¢\u0006\u000f\n\u0006\b¤\u0001\u0010¥\u0001\u001a\u0005\b\u007f\u0010¦\u0001R9\u0010¨\u0001\u001a \u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140¢\u0001j\u000f\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014`£\u00018\u0006¢\u0006\u000f\n\u0006\b\u0084\u0001\u0010¥\u0001\u001a\u0005\b|\u0010¦\u0001R,\u0010®\u0001\u001a\u0006\u0012\u0002\b\u00030\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b}\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001¨\u0006¯\u0001"}, d2 = {"LM6/d;", "Ljava/io/Serializable;", "<init>", "()V", "Lza/G;", "K", "Ljava/lang/Class;", "clazz", "e0", "(Ljava/lang/Class;)LM6/d;", "", "showLicense", "d0", "(Z)LM6/d;", "showVersion", "g0", "aboutShowIcon", "a0", "aboutShowVersion", "b0", "", "activityTitle", "c0", "(Ljava/lang/String;)LM6/d;", "showLoadingProgress", "f0", "Landroid/content/Context;", "ctx", "Landroid/content/Intent;", "I", "(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Intent;", "Z", "(Landroid/content/Context;)V", "", "a", "[Ljava/lang/String;", "r", "()[Ljava/lang/String;", "setFields", "([Ljava/lang/String;)V", "fields", "b", "s", "setInternalLibraries", "internalLibraries", "c", "q", "setExcludeLibraries", "excludeLibraries", "d", "o", "()Z", "setAutoDetect", "(Z)V", "autoDetect", "e", "p", "setCheckCachedDetection", "checkCachedDetection", "f", "B", "setSort", "sort", "Ljava/util/Comparator;", "LO6/a;", "g", "Ljava/util/Comparator;", "u", "()Ljava/util/Comparator;", "setLibraryComparator", "(Ljava/util/Comparator;)V", "libraryComparator", "h", "Ljava/lang/Boolean;", "G", "()Ljava/lang/Boolean;", "set_showLicense$aboutlibraries", "(Ljava/lang/Boolean;)V", "get_showLicense$aboutlibraries$annotations", "_showLicense", "value", "i", "x", "X", "j", "y", "setShowLicenseDialog", "showLicenseDialog", "k", "H", "set_showVersion$aboutlibraries", "get_showVersion$aboutlibraries$annotations", "_showVersion", "l", "A", "Y", "m", "z", "setShowLoadingProgress", "n", "C", "set_aboutShowIcon$aboutlibraries", "get_aboutShowIcon$aboutlibraries$annotations", "_aboutShowIcon", "T", "Ljava/lang/String;", "()Ljava/lang/String;", "setAboutVersionString", "(Ljava/lang/String;)V", "aboutVersionString", "L", "aboutAppName", "D", "set_aboutShowVersion$aboutlibraries", "get_aboutShowVersion$aboutlibraries$annotations", "_aboutShowVersion", "U", "t", "S", "aboutDescription", "F", "set_aboutShowVersionName$aboutlibraries", "get_aboutShowVersionName$aboutlibraries$annotations", "_aboutShowVersionName", "v", "W", "aboutShowVersionName", "w", "E", "set_aboutShowVersionCode$aboutlibraries", "get_aboutShowVersionCode$aboutlibraries$annotations", "_aboutShowVersionCode", "V", "aboutShowVersionCode", "setAboutMinimalDesign", "aboutMinimalDesign", "M", "aboutAppSpecial1", "N", "aboutAppSpecial1Description", "O", "aboutAppSpecial2", "P", "aboutAppSpecial2Description", "Q", "aboutAppSpecial3", "R", "aboutAppSpecial3Description", "getActivityTitle", "setActivityTitle", "getEdgeToEdge", "setEdgeToEdge", "edgeToEdge", "getSearchEnabled", "setSearchEnabled", "searchEnabled", "LM6/b;", "LM6/b;", "()LM6/b;", "setLibTaskExecutor", "(LM6/b;)V", "libTaskExecutor", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "J", "Ljava/util/HashMap;", "()Ljava/util/HashMap;", "libraryModification", "libraryEnchantment", "Ljava/lang/Class;", "getOwnLibsActivityClass", "()Ljava/lang/Class;", "setOwnLibsActivityClass", "(Ljava/lang/Class;)V", "ownLibsActivityClass", "aboutlibraries"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class d implements Serializable {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private String aboutAppSpecial1Description;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private String aboutAppSpecial2;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private String aboutAppSpecial2Description;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private String aboutAppSpecial3;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private String aboutAppSpecial3Description;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private String activityTitle;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private boolean edgeToEdge;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private boolean searchEnabled;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Comparator<Library> libraryComparator;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private Boolean _showLicense;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean showLicense;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private Boolean _showVersion;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private Boolean _aboutShowIcon;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private String aboutAppName;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private Boolean _aboutShowVersion;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private String aboutDescription;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private Boolean _aboutShowVersionName;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private Boolean _aboutShowVersionCode;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean aboutMinimalDesign;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private String aboutAppSpecial1;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String[] fields = new String[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String[] internalLibraries = new String[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String[] excludeLibraries = new String[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean autoDetect = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean checkCachedDetection = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean sort = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean showLicenseDialog = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private boolean showVersion = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private boolean showLoadingProgress = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean aboutShowIcon = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private String aboutVersionString = "";

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private boolean aboutShowVersion = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean aboutShowVersionName = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean aboutShowVersionCode = true;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private b libTaskExecutor = b.DEFAULT_EXECUTOR;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final HashMap<String, HashMap<String, String>> libraryModification = new HashMap<>();

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private final HashMap<String, String> libraryEnchantment = new HashMap<>();

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    private Class<?> ownLibsActivityClass = LibsActivity.class;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Intent J(d dVar, Context context, Class cls, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            cls = dVar.ownLibsActivityClass;
        }
        return dVar.I(context, cls);
    }

    private final void K() {
        if (this.fields.length == 0) {
            Log.w("AboutLibraries", "Have you missed to call withFields(R.string.class.getFields())? - autoDetect won't work - https://github.com/mikepenz/AboutLibraries/wiki/HOWTO:-Fragment");
        }
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final boolean getShowVersion() {
        return this.showVersion;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final boolean getSort() {
        return this.sort;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final Boolean get_aboutShowIcon() {
        return this._aboutShowIcon;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final Boolean get_aboutShowVersion() {
        return this._aboutShowVersion;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final Boolean get_aboutShowVersionCode() {
        return this._aboutShowVersionCode;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final Boolean get_aboutShowVersionName() {
        return this._aboutShowVersionName;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final Boolean get_showLicense() {
        return this._showLicense;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final Boolean get_showVersion() {
        return this._showVersion;
    }

    public final Intent I(Context ctx, Class<?> clazz) {
        C4448t.f(ctx, "ctx");
        C4448t.f(clazz, "clazz");
        K();
        Intent intent = new Intent(ctx, clazz);
        intent.putExtra(Guest.DATA, this);
        String str = this.activityTitle;
        if (str != null) {
            intent.putExtra("ABOUT_LIBRARIES_TITLE", str);
        }
        intent.putExtra("ABOUT_LIBRARIES_EDGE_TO_EDGE", this.edgeToEdge);
        intent.putExtra("ABOUT_LIBRARIES_SEARCH_ENABLED", this.searchEnabled);
        return intent;
    }

    public final void L(String str) {
        this.aboutAppName = str;
    }

    public final void M(String str) {
        this.aboutAppSpecial1 = str;
    }

    public final void N(String str) {
        this.aboutAppSpecial1Description = str;
    }

    public final void O(String str) {
        this.aboutAppSpecial2 = str;
    }

    public final void P(String str) {
        this.aboutAppSpecial2Description = str;
    }

    public final void Q(String str) {
        this.aboutAppSpecial3 = str;
    }

    public final void R(String str) {
        this.aboutAppSpecial3Description = str;
    }

    public final void S(String str) {
        this.aboutDescription = str;
    }

    public final void T(boolean z10) {
        this._aboutShowIcon = Boolean.valueOf(z10);
        this.aboutShowIcon = z10;
    }

    public final void U(boolean z10) {
        this._aboutShowVersion = Boolean.valueOf(z10);
        this.aboutShowVersion = z10;
    }

    public final void V(boolean z10) {
        this._aboutShowVersionCode = Boolean.valueOf(z10);
        this.aboutShowVersionCode = z10;
    }

    public final void W(boolean z10) {
        this._aboutShowVersionName = Boolean.valueOf(z10);
        this.aboutShowVersionName = z10;
    }

    public final void X(boolean z10) {
        this._showLicense = Boolean.valueOf(z10);
        this.showLicense = z10;
    }

    public final void Y(boolean z10) {
        this._showVersion = Boolean.valueOf(z10);
        this.showVersion = z10;
    }

    public final void Z(Context ctx) {
        C4448t.f(ctx, "ctx");
        Intent intentJ = J(this, ctx, null, 2, null);
        intentJ.addFlags(268435456);
        ctx.startActivity(intentJ);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAboutAppName() {
        return this.aboutAppName;
    }

    public final d a0(boolean aboutShowIcon) {
        T(aboutShowIcon);
        return this;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAboutAppSpecial1() {
        return this.aboutAppSpecial1;
    }

    public final d b0(boolean aboutShowVersion) {
        U(aboutShowVersion);
        W(aboutShowVersion);
        V(aboutShowVersion);
        return this;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getAboutAppSpecial1Description() {
        return this.aboutAppSpecial1Description;
    }

    public final d c0(String activityTitle) {
        C4448t.f(activityTitle, "activityTitle");
        this.activityTitle = activityTitle;
        return this;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getAboutAppSpecial2() {
        return this.aboutAppSpecial2;
    }

    public final d d0(boolean showLicense) {
        X(showLicense);
        return this;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getAboutAppSpecial2Description() {
        return this.aboutAppSpecial2Description;
    }

    public final d e0(Class<?> clazz) {
        C4448t.f(clazz, "clazz");
        this.ownLibsActivityClass = clazz;
        return this;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getAboutAppSpecial3() {
        return this.aboutAppSpecial3;
    }

    public final d f0(boolean showLoadingProgress) {
        this.showLoadingProgress = showLoadingProgress;
        return this;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getAboutAppSpecial3Description() {
        return this.aboutAppSpecial3Description;
    }

    public final d g0(boolean showVersion) {
        Y(showVersion);
        return this;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getAboutDescription() {
        return this.aboutDescription;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getAboutMinimalDesign() {
        return this.aboutMinimalDesign;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getAboutShowIcon() {
        return this.aboutShowIcon;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getAboutShowVersion() {
        return this.aboutShowVersion;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getAboutShowVersionCode() {
        return this.aboutShowVersionCode;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getAboutShowVersionName() {
        return this.aboutShowVersionName;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getAboutVersionString() {
        return this.aboutVersionString;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final boolean getAutoDetect() {
        return this.autoDetect;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getCheckCachedDetection() {
        return this.checkCachedDetection;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String[] getExcludeLibraries() {
        return this.excludeLibraries;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String[] getFields() {
        return this.fields;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String[] getInternalLibraries() {
        return this.internalLibraries;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final b getLibTaskExecutor() {
        return this.libTaskExecutor;
    }

    public final Comparator<Library> u() {
        return this.libraryComparator;
    }

    public final HashMap<String, String> v() {
        return this.libraryEnchantment;
    }

    public final HashMap<String, HashMap<String, String>> w() {
        return this.libraryModification;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final boolean getShowLicense() {
        return this.showLicense;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final boolean getShowLicenseDialog() {
        return this.showLicenseDialog;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final boolean getShowLoadingProgress() {
        return this.showLoadingProgress;
    }
}

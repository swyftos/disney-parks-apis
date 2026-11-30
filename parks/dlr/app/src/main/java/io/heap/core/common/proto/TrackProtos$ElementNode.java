package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.b1;
import com.google.protobuf.e3;
import com.google.protobuf.l1;
import com.google.protobuf.y1;
import com.google.protobuf.z0;
import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class TrackProtos$ElementNode extends GeneratedMessageLite<TrackProtos$ElementNode, b> implements l1 {
    public static final int ACCESSIBILITY_LABEL_FIELD_NUMBER = 6;
    public static final int ATTRIBUTES_FIELD_NUMBER = 8;
    private static final TrackProtos$ElementNode DEFAULT_INSTANCE;
    public static final int HREF_FIELD_NUMBER = 5;
    public static final int NODE_HTML_CLASS_FIELD_NUMBER = 2;
    public static final int NODE_ID_FIELD_NUMBER = 3;
    public static final int NODE_NAME_FIELD_NUMBER = 1;
    public static final int NODE_TEXT_FIELD_NUMBER = 4;
    private static volatile y1<TrackProtos$ElementNode> PARSER = null;
    public static final int REFERENCING_PROPERTY_NAME_FIELD_NUMBER = 7;
    private int bitField0_;
    private b1<String, CommonProtos$Value> attributes_ = b1.i();
    private String nodeName_ = Utils.Str.EMPTY_STRING;
    private String nodeHtmlClass_ = Utils.Str.EMPTY_STRING;
    private String nodeId_ = Utils.Str.EMPTY_STRING;
    private String nodeText_ = Utils.Str.EMPTY_STRING;
    private String href_ = Utils.Str.EMPTY_STRING;
    private String accessibilityLabel_ = Utils.Str.EMPTY_STRING;
    private String referencingPropertyName_ = Utils.Str.EMPTY_STRING;

    private static final class a {
        static final z0<String, CommonProtos$Value> a = z0.d(e3.b.STRING, Utils.Str.EMPTY_STRING, e3.b.MESSAGE, CommonProtos$Value.b());
    }

    public static final class b extends GeneratedMessageLite.a<TrackProtos$ElementNode, b> implements l1 {
        /* synthetic */ b(e eVar) {
            this();
        }

        private b() {
            super(TrackProtos$ElementNode.DEFAULT_INSTANCE);
        }
    }

    static {
        TrackProtos$ElementNode trackProtos$ElementNode = new TrackProtos$ElementNode();
        DEFAULT_INSTANCE = trackProtos$ElementNode;
        GeneratedMessageLite.registerDefaultInstance(TrackProtos$ElementNode.class, trackProtos$ElementNode);
    }

    private TrackProtos$ElementNode() {
    }

    protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = e.a[eVar.ordinal()];
        e eVar2 = null;
        switch (i) {
            case 1:
                return new TrackProtos$ElementNode();
            case 2:
                return new b(eVar2);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0001\u0001\b\b\u0001\u0000\u0000\u0001ለ\u0000\u0002ለ\u0001\u0003ለ\u0002\u0004ለ\u0003\u0005ለ\u0004\u0006ለ\u0005\u0007ለ\u0006\b2", new Object[]{"bitField0_", "nodeName_", "nodeHtmlClass_", "nodeId_", "nodeText_", "href_", "accessibilityLabel_", "referencingPropertyName_", "attributes_", a.a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y1<TrackProtos$ElementNode> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (TrackProtos$ElementNode.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new GeneratedMessageLite.b(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}

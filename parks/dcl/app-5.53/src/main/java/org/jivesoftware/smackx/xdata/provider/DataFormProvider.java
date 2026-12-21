package org.jivesoftware.smackx.xdata.provider;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Logger;
import javax.xml.namespace.QName;
import okhttp3.HttpUrl;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.parsing.SmackParsingException;
import org.jivesoftware.smack.provider.ExtensionElementProvider;
import org.jivesoftware.smack.roster.packet.RosterPacket;
import org.jivesoftware.smack.roster.provider.RosterPacketProvider;
import org.jivesoftware.smack.util.EqualsUtil;
import org.jivesoftware.smack.util.HashCode;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jivesoftware.smackx.formtypes.FormFieldRegistry;
import org.jivesoftware.smackx.xdata.AbstractMultiFormField;
import org.jivesoftware.smackx.xdata.AbstractSingleStringValueFormField;
import org.jivesoftware.smackx.xdata.BooleanFormField;
import org.jivesoftware.smackx.xdata.FormField;
import org.jivesoftware.smackx.xdata.FormFieldChildElement;
import org.jivesoftware.smackx.xdata.FormFieldWithOptions;
import org.jivesoftware.smackx.xdata.ListMultiFormField;
import org.jivesoftware.smackx.xdata.ListSingleFormField;
import org.jivesoftware.smackx.xdata.TextSingleFormField;
import org.jivesoftware.smackx.xdata.packet.DataForm;
import org.jivesoftware.smackx.xdatalayout.packet.DataLayout;
import org.jivesoftware.smackx.xdatalayout.provider.DataLayoutProvider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class DataFormProvider extends ExtensionElementProvider<DataForm> {
    private static final Logger LOGGER = Logger.getLogger(DataFormProvider.class.getName());
    public static final DataFormProvider INSTANCE = new DataFormProvider();
    private static final Set<FieldNameAndFormType> UNKNOWN_FIELDS = new CopyOnWriteArraySet();

    @Override // org.jivesoftware.smack.provider.Provider
    public DataForm parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException, SmackParsingException {
        DataForm.Builder builder = DataForm.builder(DataForm.Type.fromString(xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "type")));
        String value = null;
        DataForm.ReportedData reported = null;
        while (true) {
            int i2 = AnonymousClass1.$SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$Event[xmlPullParser.next().ordinal()];
            if (i2 == 1) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                XmlEnvironment xmlEnvironmentFrom = XmlEnvironment.from(xmlPullParser, xmlEnvironment);
                name.getClass();
                switch (name) {
                    case "reported":
                        if (reported != null) {
                            throw new SmackParsingException("Data form with multiple <reported/> elements");
                        }
                        reported = parseReported(xmlPullParser, xmlEnvironmentFrom, value);
                        builder.setReportedData(reported);
                        break;
                        break;
                    case "item":
                        builder.addItem(parseItem(xmlPullParser, xmlEnvironmentFrom, value, reported));
                        break;
                    case "page":
                        if (!namespace.equals(DataLayout.NAMESPACE)) {
                            break;
                        } else {
                            builder.addExtensionElement(DataLayoutProvider.parse(xmlPullParser));
                            break;
                        }
                        break;
                    case "field":
                        FormField field = parseField(xmlPullParser, xmlEnvironmentFrom, value);
                        TextSingleFormField textSingleFormFieldAsHiddenFormTypeFieldIfPossible = field.asHiddenFormTypeFieldIfPossible();
                        if (textSingleFormFieldAsHiddenFormTypeFieldIfPossible != null) {
                            if (value != null) {
                                throw new SmackParsingException("Multiple hidden form type fields");
                            }
                            value = textSingleFormFieldAsHiddenFormTypeFieldIfPossible.getValue();
                        }
                        builder.addField(field);
                        break;
                    case "query":
                        if (!namespace.equals(RosterPacket.NAMESPACE)) {
                            break;
                        } else {
                            builder.addExtensionElement(RosterPacketProvider.INSTANCE.parse(xmlPullParser));
                            break;
                        }
                        break;
                    case "title":
                        builder.setTitle(xmlPullParser.nextText());
                        break;
                    case "instructions":
                        builder.addInstruction(xmlPullParser.nextText());
                        break;
                }
            } else if (i2 == 2 && xmlPullParser.getDepth() == i) {
                return builder.build();
            }
        }
    }

    private static FormField parseField(XmlPullParser xmlPullParser, XmlEnvironment xmlEnvironment, String str) throws XmlPullParserException, IOException, SmackParsingException {
        return parseField(xmlPullParser, xmlEnvironment, str, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class FieldNameAndFormType {
        private final String fieldName;
        private final String formType;
        private final HashCode.Cache hashCodeCache;

        /* synthetic */ FieldNameAndFormType(String str, String str2, AnonymousClass1 anonymousClass1) {
            this(str, str2);
        }

        private FieldNameAndFormType(String str, String str2) {
            this.hashCodeCache = new HashCode.Cache();
            this.fieldName = str;
            this.formType = str2;
        }

        public int hashCode() {
            return this.hashCodeCache.getHashCode(new HashCode.Calculator() { // from class: org.jivesoftware.smackx.xdata.provider.DataFormProvider$FieldNameAndFormType$$ExternalSyntheticLambda0
                @Override // org.jivesoftware.smack.util.HashCode.Calculator
                public final void calculateHash(HashCode.Builder builder) {
                    DataFormProvider.FieldNameAndFormType fieldNameAndFormType = this.f$0;
                    builder.append(fieldNameAndFormType.fieldName).append(fieldNameAndFormType.formType).build();
                }
            });
        }

        public boolean equals(Object obj) {
            return EqualsUtil.equals(this, obj, new EqualsUtil.EqualsComperator() { // from class: org.jivesoftware.smackx.xdata.provider.DataFormProvider$FieldNameAndFormType$$ExternalSyntheticLambda1
                @Override // org.jivesoftware.smack.util.EqualsUtil.EqualsComperator
                public final void compare(EqualsUtil.Builder builder, Object obj2) {
                    DataFormProvider.FieldNameAndFormType fieldNameAndFormType = this.f$0;
                    DataFormProvider.FieldNameAndFormType fieldNameAndFormType2 = (DataFormProvider.FieldNameAndFormType) obj2;
                    builder.append(fieldNameAndFormType.fieldName, fieldNameAndFormType2.fieldName).append(fieldNameAndFormType.formType, fieldNameAndFormType2.formType);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [org.jivesoftware.smackx.xdata.AbstractMultiFormField$Builder] */
    /* JADX WARN: Type inference failed for: r0v13, types: [org.jivesoftware.smackx.xdata.AbstractSingleStringValueFormField$Builder] */
    /* JADX WARN: Type inference failed for: r0v15, types: [org.jivesoftware.smackx.xdata.AbstractMultiFormField$Builder] */
    /* JADX WARN: Type inference failed for: r0v17, types: [org.jivesoftware.smackx.xdata.AbstractSingleStringValueFormField$Builder] */
    /* JADX WARN: Type inference failed for: r0v18, types: [org.jivesoftware.smackx.xdata.FormField$Builder] */
    /* JADX WARN: Type inference failed for: r0v22, types: [org.jivesoftware.smackx.xdata.AbstractSingleStringValueFormField$Builder] */
    /* JADX WARN: Type inference failed for: r0v3, types: [org.jivesoftware.smackx.xdata.FormField$Builder] */
    /* JADX WARN: Type inference failed for: r0v5, types: [org.jivesoftware.smackx.xdata.AbstractSingleStringValueFormField$Builder] */
    /* JADX WARN: Type inference failed for: r0v7, types: [org.jivesoftware.smackx.xdata.AbstractSingleStringValueFormField$Builder] */
    /* JADX WARN: Type inference failed for: r0v8, types: [org.jivesoftware.smackx.xdata.JidMultiFormField$Builder] */
    /* JADX WARN: Type inference failed for: r0v9, types: [org.jivesoftware.smackx.xdata.JidSingleFormField$Builder] */
    private static FormField parseField(XmlPullParser xmlPullParser, XmlEnvironment xmlEnvironment, String str, DataForm.ReportedData reportedData) throws XmlPullParserException, SmackParsingException, IOException {
        ?? booleanFormField;
        FormField field;
        int depth = xmlPullParser.getDepth();
        String attributeValue = xmlPullParser.getAttributeValue("var");
        String attributeValue2 = xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, AnnotatedPrivateKey.LABEL);
        String attributeValue3 = xmlPullParser.getAttributeValue("type");
        AnonymousClass1 anonymousClass1 = null;
        FormField.Type typeFromString = attributeValue3 != null ? FormField.Type.fromString(attributeValue3) : null;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        boolean z = false;
        while (true) {
            int i = AnonymousClass1.$SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$TagEvent[xmlPullParser.nextTag().ordinal()];
            if (i == 1) {
                QName qName = xmlPullParser.getQName();
                if (qName.equals(FormField.Value.QNAME)) {
                    arrayList.add(parseValue(xmlPullParser));
                } else if (qName.equals(FormField.Option.QNAME)) {
                    arrayList2.add(parseOption(xmlPullParser));
                } else if (qName.equals(FormField.Required.QNAME)) {
                    z = true;
                } else {
                    FormFieldChildElementProvider<?> formFieldChildElementProvider = FormFieldChildElementProviderManager.getFormFieldChildElementProvider(qName);
                    if (formFieldChildElementProvider == null) {
                        LOGGER.warning("Unknown form field child element " + qName + " ignored");
                    } else {
                        arrayList3.add((FormFieldChildElement) formFieldChildElementProvider.parse(xmlPullParser, XmlEnvironment.from(xmlPullParser, xmlEnvironment)));
                    }
                }
            } else if (i == 2 && xmlPullParser.getDepth() == depth) {
                break;
            }
            anonymousClass1 = null;
        }
        if (typeFromString == null && reportedData != null && (field = reportedData.getField(attributeValue)) != null) {
            typeFromString = field.getType();
        }
        if (typeFromString == null) {
            if (attributeValue.equals(FormField.FORM_TYPE)) {
                typeFromString = FormField.Type.hidden;
            } else {
                typeFromString = FormFieldRegistry.lookup(str, attributeValue);
                if (typeFromString == null) {
                    FieldNameAndFormType fieldNameAndFormType = new FieldNameAndFormType(attributeValue, str, anonymousClass1);
                    Set<FieldNameAndFormType> set = UNKNOWN_FIELDS;
                    if (!set.contains(fieldNameAndFormType)) {
                        LOGGER.warning("The Field '" + attributeValue + "' from FORM_TYPE '" + str + "' is not registered. Field type is unknown, assuming text-single.");
                        set.add(fieldNameAndFormType);
                    }
                    typeFromString = FormField.Type.text_single;
                }
            }
        }
        switch (AnonymousClass1.$SwitchMap$org$jivesoftware$smackx$xdata$FormField$Type[typeFromString.ordinal()]) {
            case 1:
                booleanFormField = parseBooleanFormField(attributeValue, arrayList);
                break;
            case 2:
                booleanFormField = parseSingleKindFormField(FormField.fixedBuilder(attributeValue), arrayList);
                break;
            case 3:
                booleanFormField = parseSingleKindFormField(FormField.hiddenBuilder(attributeValue), arrayList);
                break;
            case 4:
                booleanFormField = FormField.jidMultiBuilder(attributeValue);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    booleanFormField.addValue((FormField.Value) it.next());
                }
                break;
            case 5:
                ensureAtMostSingleValue(typeFromString, arrayList);
                booleanFormField = FormField.jidSingleBuilder(attributeValue);
                if (!arrayList.isEmpty()) {
                    booleanFormField.setValue((FormField.Value) arrayList.get(0));
                }
                break;
            case 6:
                ListMultiFormField.Builder builderListMultiBuilder = FormField.listMultiBuilder(attributeValue);
                addOptionsToBuilder(arrayList2, builderListMultiBuilder);
                booleanFormField = parseMultiKindFormField(builderListMultiBuilder, arrayList);
                break;
            case 7:
                ListSingleFormField.Builder builderListSingleBuilder = FormField.listSingleBuilder(attributeValue);
                addOptionsToBuilder(arrayList2, builderListSingleBuilder);
                booleanFormField = parseSingleKindFormField(builderListSingleBuilder, arrayList);
                break;
            case 8:
                booleanFormField = parseMultiKindFormField(FormField.textMultiBuilder(attributeValue), arrayList);
                break;
            case 9:
                booleanFormField = parseSingleKindFormField(FormField.textPrivateBuilder(attributeValue), arrayList);
                break;
            case 10:
                booleanFormField = parseSingleKindFormField(FormField.textSingleBuilder(attributeValue), arrayList);
                break;
            default:
                throw new AssertionError("Unknown type " + typeFromString);
        }
        int i2 = AnonymousClass1.$SwitchMap$org$jivesoftware$smackx$xdata$FormField$Type[typeFromString.ordinal()];
        if (i2 != 6 && i2 != 7 && !arrayList2.isEmpty()) {
            throw new SmackParsingException("Form fields of type " + typeFromString + " must not have options. This one had " + arrayList2.size());
        }
        if (attributeValue2 != null) {
            booleanFormField.setLabel(attributeValue2);
        }
        booleanFormField.setRequired(z);
        booleanFormField.addFormFieldChildElements(arrayList3);
        return booleanFormField.build();
    }

    /* JADX INFO: renamed from: org.jivesoftware.smackx.xdata.provider.DataFormProvider$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$Event;
        static final /* synthetic */ int[] $SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$TagEvent;
        static final /* synthetic */ int[] $SwitchMap$org$jivesoftware$smackx$xdata$FormField$Type;

        static {
            int[] iArr = new int[FormField.Type.values().length];
            $SwitchMap$org$jivesoftware$smackx$xdata$FormField$Type = iArr;
            try {
                iArr[FormField.Type.bool.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$jivesoftware$smackx$xdata$FormField$Type[FormField.Type.fixed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$jivesoftware$smackx$xdata$FormField$Type[FormField.Type.hidden.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$jivesoftware$smackx$xdata$FormField$Type[FormField.Type.jid_multi.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$jivesoftware$smackx$xdata$FormField$Type[FormField.Type.jid_single.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$jivesoftware$smackx$xdata$FormField$Type[FormField.Type.list_multi.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$org$jivesoftware$smackx$xdata$FormField$Type[FormField.Type.list_single.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$org$jivesoftware$smackx$xdata$FormField$Type[FormField.Type.text_multi.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$org$jivesoftware$smackx$xdata$FormField$Type[FormField.Type.text_private.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$org$jivesoftware$smackx$xdata$FormField$Type[FormField.Type.text_single.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            int[] iArr2 = new int[XmlPullParser.TagEvent.values().length];
            $SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$TagEvent = iArr2;
            try {
                iArr2[XmlPullParser.TagEvent.START_ELEMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$TagEvent[XmlPullParser.TagEvent.END_ELEMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            int[] iArr3 = new int[XmlPullParser.Event.values().length];
            $SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$Event = iArr3;
            try {
                iArr3[XmlPullParser.Event.START_ELEMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$Event[XmlPullParser.Event.END_ELEMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    private static FormField.Builder<?, ?> parseBooleanFormField(String str, List<FormField.Value> list) throws SmackParsingException {
        BooleanFormField.Builder builderBooleanBuilder = FormField.booleanBuilder(str);
        ensureAtMostSingleValue(builderBooleanBuilder.getType(), list);
        if (list.size() == 1) {
            builderBooleanBuilder.setValue(list.get(0));
        }
        return builderBooleanBuilder;
    }

    private static AbstractSingleStringValueFormField.Builder<?, ?> parseSingleKindFormField(AbstractSingleStringValueFormField.Builder<?, ?> builder, List<FormField.Value> list) throws SmackParsingException {
        ensureAtMostSingleValue(builder.getType(), list);
        if (list.size() == 1) {
            builder.setValue(list.get(0).getValue().toString());
        }
        return builder;
    }

    private static AbstractMultiFormField.Builder<?, ?> parseMultiKindFormField(AbstractMultiFormField.Builder<?, ?> builder, List<FormField.Value> list) {
        Iterator<FormField.Value> it = list.iterator();
        while (it.hasNext()) {
            builder.addValue(it.next().getValue());
        }
        return builder;
    }

    private static DataForm.Item parseItem(XmlPullParser xmlPullParser, XmlEnvironment xmlEnvironment, String str, DataForm.ReportedData reportedData) throws XmlPullParserException, IOException, SmackParsingException {
        int depth = xmlPullParser.getDepth();
        ArrayList arrayList = new ArrayList();
        while (true) {
            int i = AnonymousClass1.$SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$TagEvent[xmlPullParser.nextTag().ordinal()];
            if (i == 1) {
                String name = xmlPullParser.getName();
                name.getClass();
                if (name.equals(FormField.ELEMENT)) {
                    arrayList.add(parseField(xmlPullParser, XmlEnvironment.from(xmlPullParser, xmlEnvironment), str, reportedData));
                }
            } else if (i == 2 && xmlPullParser.getDepth() == depth) {
                return new DataForm.Item(arrayList);
            }
        }
    }

    private static DataForm.ReportedData parseReported(XmlPullParser xmlPullParser, XmlEnvironment xmlEnvironment, String str) throws XmlPullParserException, IOException, SmackParsingException {
        int depth = xmlPullParser.getDepth();
        ArrayList arrayList = new ArrayList();
        while (true) {
            int i = AnonymousClass1.$SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$TagEvent[xmlPullParser.nextTag().ordinal()];
            if (i == 1) {
                String name = xmlPullParser.getName();
                name.getClass();
                if (name.equals(FormField.ELEMENT)) {
                    arrayList.add(parseField(xmlPullParser, XmlEnvironment.from(xmlPullParser, xmlEnvironment), str));
                }
            } else if (i == 2 && xmlPullParser.getDepth() == depth) {
                return new DataForm.ReportedData(arrayList);
            }
        }
    }

    public static FormField.Value parseValue(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return new FormField.Value(xmlPullParser.nextText());
    }

    public static FormField.Option parseOption(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth();
        String attributeValue = xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, AnnotatedPrivateKey.LABEL);
        FormField.Option option = null;
        while (true) {
            int i = AnonymousClass1.$SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$TagEvent[xmlPullParser.nextTag().ordinal()];
            if (i == 1) {
                String name = xmlPullParser.getName();
                name.getClass();
                if (name.equals(FormField.Value.ELEMENT)) {
                    option = new FormField.Option(attributeValue, xmlPullParser.nextText());
                }
            } else if (i == 2 && xmlPullParser.getDepth() == depth) {
                return option;
            }
        }
    }

    private static void ensureAtMostSingleValue(FormField.Type type, List<FormField.Value> list) throws SmackParsingException {
        if (list.size() <= 1) {
            return;
        }
        throw new SmackParsingException(type + " fields can have at most one value, this one had " + list.size());
    }

    private static void addOptionsToBuilder(Collection<FormField.Option> collection, FormFieldWithOptions.Builder<?> builder) {
        Iterator<FormField.Option> it = collection.iterator();
        while (it.hasNext()) {
            builder.addOption(it.next());
        }
    }
}

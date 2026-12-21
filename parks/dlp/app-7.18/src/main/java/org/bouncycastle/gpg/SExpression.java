package org.bouncycastle.gpg;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlinx.p000serialization.json.internal.AbstractJsonLexerKt;
import org.bouncycastle.openpgp.PGPExtendedKeyAttribute;
import org.bouncycastle.openpgp.PGPRuntimeOperationException;
import org.bouncycastle.util.Characters;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.encoders.Hex;
import org.bouncycastle.util.io.Streams;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public class SExpression {
    private static final Set labelStop = new HashSet() { // from class: org.bouncycastle.gpg.SExpression.1
        {
            add(Characters.valueOf(' '));
            add(Characters.valueOf(')'));
            add(Characters.valueOf('('));
            add(Characters.valueOf('#'));
            add(Characters.valueOf('\"'));
            add(Characters.valueOf(AbstractJsonLexerKt.COLON));
        }
    };
    private boolean canonical;
    private final ArrayList values;

    public static class Builder {
        List values = new ArrayList();

        public Builder addContent(SExpression sExpression) {
            Iterator it = sExpression.values.iterator();
            while (it.hasNext()) {
                this.values.add(it.next());
            }
            return this;
        }

        public Builder addValue(Object obj) {
            this.values.add(obj);
            return this;
        }

        public SExpression build() {
            return new SExpression(this.values);
        }
    }

    public static class QuotedString {
        private final String value;

        public QuotedString(String str) {
            this.value = str;
        }

        public String toString() {
            return this.value;
        }
    }

    public SExpression() {
        this.values = new ArrayList();
        this.canonical = false;
    }

    public SExpression(List<Object> list) {
        ArrayList arrayList = new ArrayList();
        this.values = arrayList;
        this.canonical = false;
        arrayList.addAll(list);
    }

    public static Builder builder() {
        return new Builder();
    }

    private static int consumeUntilSkipCRorLF(InputStream inputStream, ByteArrayOutputStream byteArrayOutputStream, char c) throws IOException {
        byteArrayOutputStream.reset();
        while (true) {
            boolean z = false;
            while (true) {
                int i = inputStream.read();
                if (i <= -1) {
                    return -1;
                }
                if (!z || i > 32) {
                    if (i == 10) {
                        z = true;
                    } else {
                        if (c == i) {
                            return i;
                        }
                        byteArrayOutputStream.write(i);
                    }
                }
            }
        }
    }

    private static int consumeUntilSkipCRorLF(InputStream inputStream, ByteArrayOutputStream byteArrayOutputStream, Set set) throws IOException {
        byteArrayOutputStream.reset();
        while (true) {
            boolean z = false;
            while (true) {
                int i = inputStream.read();
                if (i <= -1) {
                    return -1;
                }
                if (!z || i > 32) {
                    if (i == 10) {
                        z = true;
                    } else {
                        if (set.contains(Characters.valueOf((char) i))) {
                            return i;
                        }
                        byteArrayOutputStream.write(i);
                    }
                }
            }
        }
    }

    private static void consumeUntilSkipWhiteSpace(InputStream inputStream, ByteArrayOutputStream byteArrayOutputStream, char c) throws IOException {
        byteArrayOutputStream.reset();
        while (true) {
            int i = inputStream.read();
            if (i <= -1) {
                return;
            }
            if (i > 32) {
                if (i == c) {
                    return;
                } else {
                    byteArrayOutputStream.write(i);
                }
            }
        }
    }

    public static SExpression parse(InputStream inputStream, int i) throws IOException {
        return parseExpression(inputStream, null, new ByteArrayOutputStream(), i);
    }

    public static SExpression parse(byte[] bArr, int i) throws IOException {
        return parse(new ByteArrayInputStream(bArr), i);
    }

    private static SExpression parseExpression(InputStream inputStream, SExpression sExpression, ByteArrayOutputStream byteArrayOutputStream, int i) throws IOException {
        Object expression;
        if (byteArrayOutputStream == null) {
            byteArrayOutputStream = new ByteArrayOutputStream();
        }
        int i2 = i - 1;
        if (i2 < 0) {
            throw new IllegalStateException("S-Expression exceeded maximum depth");
        }
        while (true) {
            int iConsumeUntilSkipCRorLF = consumeUntilSkipCRorLF(inputStream, byteArrayOutputStream, labelStop);
            if (iConsumeUntilSkipCRorLF == 58) {
                byte[] bArr = new byte[Integer.parseInt(Strings.fromByteArray(byteArrayOutputStream.toByteArray()))];
                Streams.readFully(inputStream, bArr);
                sExpression.addValue(bArr);
                sExpression.setCanonical(true);
            } else {
                if (byteArrayOutputStream.size() > 0) {
                    sExpression.addValue(Strings.fromByteArray(byteArrayOutputStream.toByteArray()));
                }
                if (iConsumeUntilSkipCRorLF == 40) {
                    if (sExpression == null) {
                        SExpression sExpression2 = new SExpression();
                        parseExpression(inputStream, sExpression2, byteArrayOutputStream, i2);
                        return sExpression2;
                    }
                    expression = parseExpression(inputStream, new SExpression(), byteArrayOutputStream, i2);
                } else if (iConsumeUntilSkipCRorLF == 35) {
                    consumeUntilSkipWhiteSpace(inputStream, byteArrayOutputStream, '#');
                    sExpression.addValue(Hex.decode(Strings.fromByteArray(byteArrayOutputStream.toByteArray())));
                } else if (iConsumeUntilSkipCRorLF == 34) {
                    consumeUntilSkipCRorLF(inputStream, byteArrayOutputStream, '\"');
                    expression = new QuotedString(Strings.fromByteArray(byteArrayOutputStream.toByteArray()));
                } else if (iConsumeUntilSkipCRorLF == 41 || iConsumeUntilSkipCRorLF == -1) {
                    return sExpression;
                }
                sExpression.addValue(expression);
            }
        }
    }

    private void setCanonical(boolean z) {
        this.canonical = z;
    }

    public void addValue(Object obj) {
        this.values.add(obj);
    }

    public SExpression filterIn(String... strArr) {
        HashSet hashSet = new HashSet();
        hashSet.addAll(Arrays.asList(strArr));
        SExpression sExpression = new SExpression();
        for (Object obj : this.values) {
            if (obj instanceof SExpression) {
                SExpression sExpression2 = (SExpression) obj;
                if (sExpression2.values.isEmpty() || hashSet.contains(sExpression2.values.get(0).toString())) {
                    sExpression.values.add(obj);
                }
            } else if (hashSet.contains(obj.toString())) {
                sExpression.values.add(obj);
            }
        }
        return sExpression;
    }

    public SExpression filterOut(String... strArr) {
        ArrayList arrayList;
        HashSet hashSet = new HashSet();
        hashSet.addAll(Arrays.asList(strArr));
        SExpression sExpression = new SExpression();
        for (Object objFilterOut : this.values) {
            if (!hashSet.contains(objFilterOut.toString())) {
                if (objFilterOut instanceof SExpression) {
                    SExpression sExpression2 = (SExpression) objFilterOut;
                    if (sExpression2.values.isEmpty() || !hashSet.contains(sExpression2.values.get(0).toString())) {
                        arrayList = sExpression.values;
                        objFilterOut = sExpression2.filterOut(strArr);
                    }
                } else {
                    arrayList = sExpression.values;
                }
                arrayList.add(objFilterOut);
            }
        }
        return sExpression;
    }

    public byte[] getBytes(int i) {
        return (byte[]) this.values.get(i);
    }

    public SExpression getExpression(int i) {
        return (SExpression) this.values.get(i);
    }

    public SExpression getExpressionWithLabel(String str) {
        for (Object obj : this.values) {
            if (obj instanceof SExpression) {
                SExpression sExpression = (SExpression) obj;
                if (sExpression.hasLabel(str)) {
                    return sExpression;
                }
            }
        }
        return null;
    }

    public SExpression getExpressionWithLabelOrFail(String str) {
        for (Object obj : this.values) {
            if (obj instanceof SExpression) {
                SExpression sExpression = (SExpression) obj;
                if (sExpression.hasLabel(str)) {
                    return sExpression;
                }
            }
        }
        throw new IllegalArgumentException("label " + str + " was not found");
    }

    public int getInt(int i) {
        return Integer.parseInt(getString(i));
    }

    public String getString(int i) {
        Object obj = this.values.get(i);
        return obj instanceof byte[] ? Strings.fromUTF8ByteArray((byte[]) obj) : this.values.get(i).toString();
    }

    public Object getValue(int i) {
        return this.values.get(i);
    }

    public List<Object> getValues() {
        return this.values;
    }

    public boolean hasLabel(String str) {
        if (this.values.isEmpty()) {
            throw new IllegalArgumentException("S-Expression is empty");
        }
        Object obj = this.values.get(0);
        return (((obj instanceof String) || (obj instanceof QuotedString)) ? obj.toString() : Strings.fromByteArray((byte[]) obj)).equals(str);
    }

    public boolean isCanonical() {
        return this.canonical;
    }

    public PGPExtendedKeyAttribute toAttribute() {
        PGPExtendedKeyAttribute.Builder builder = PGPExtendedKeyAttribute.builder();
        Iterator it = this.values.iterator();
        while (it.hasNext()) {
            builder.addAttribute(it.next());
        }
        return builder.build();
    }

    public void toCanonicalForm(OutputStream outputStream) throws IOException {
        outputStream.write(40);
        for (Object obj : this.values) {
            if (obj instanceof QuotedString) {
                String str = ((QuotedString) obj).value;
                outputStream.write(Strings.toByteArray(Integer.toString(str.length())));
                outputStream.write(58);
                outputStream.write(Strings.toUTF8ByteArray(str));
            } else if (obj instanceof String) {
                String str2 = (String) obj;
                outputStream.write(Strings.toByteArray(Integer.toString(str2.length())));
                outputStream.write(58);
                outputStream.write(Strings.toUTF8ByteArray(str2));
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                outputStream.write(Strings.toByteArray(Integer.toString(bArr.length)));
                outputStream.write(58);
                outputStream.write(bArr);
            } else {
                if (!(obj instanceof SExpression)) {
                    throw new IllegalStateException("unhandled type " + obj.getClass().getName() + " in value list");
                }
                ((SExpression) obj).toCanonicalForm(outputStream);
            }
        }
        outputStream.write(41);
        outputStream.flush();
    }

    public byte[] toCanonicalForm() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            toCanonicalForm(byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            throw new PGPRuntimeOperationException(e.getMessage(), e);
        }
    }
}

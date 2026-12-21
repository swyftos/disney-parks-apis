package org.jivesoftware.smack.util;

import java.io.IOException;
import java.nio.CharBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.regex.Pattern;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class StringUtils {
    public static final String AMP_ENCODE = "&amp;";
    public static final String APOS_ENCODE = "&apos;";
    public static final String GT_ENCODE = "&gt;";
    public static final String LT_ENCODE = "&lt;";
    public static final String MD5 = "MD5";
    public static final String PORTABLE_NEWLINE_REGEX = "\\r?\\n";
    public static final String QUOTE_ENCODE = "&quot;";
    private static final int RANDOM_STRING_CHUNK_SIZE = 4;
    public static final String SHA1 = "SHA-1";

    @Deprecated
    public static final String USASCII = "US-ASCII";

    @Deprecated
    public static final String UTF8 = "UTF-8";
    public static final char[] HEX_CHARS = "0123456789abcdef".toCharArray();
    public static final String UNAMBIGUOUS_NUMBERS_AND_LETTERS_STRING = "123456789ABCDEFGHIJKLMNPQRSTUVWXYZ";
    private static final char[] UNAMBIGUOUS_NUMBERS_AND_LETTERS = UNAMBIGUOUS_NUMBERS_AND_LETTERS_STRING.toCharArray();
    private static final Pattern XML_WHITESPACE = Pattern.compile("[\t\n\r ]");

    private enum XmlEscapeMode {
        safe,
        forAttribute,
        forAttributeApos,
        forText
    }

    public static CharSequence escapeForXml(CharSequence charSequence) {
        return escapeForXml(charSequence, XmlEscapeMode.safe);
    }

    public static CharSequence escapeForXmlAttribute(CharSequence charSequence) {
        return escapeForXml(charSequence, XmlEscapeMode.forAttribute);
    }

    public static CharSequence escapeForXmlAttributeApos(CharSequence charSequence) {
        return escapeForXml(charSequence, XmlEscapeMode.forAttributeApos);
    }

    public static CharSequence escapeForXmlText(CharSequence charSequence) {
        return escapeForXml(charSequence, XmlEscapeMode.forText);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    private static CharSequence escapeForXml(CharSequence charSequence, XmlEscapeMode xmlEscapeMode) {
        if (charSequence == null) {
            return null;
        }
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder((int) (((double) length) * 1.3d));
        int i = 0;
        int i2 = 0;
        while (i < length) {
            char cCharAt = charSequence.charAt(i);
            int i3 = AnonymousClass1.$SwitchMap$org$jivesoftware$smack$util$StringUtils$XmlEscapeMode[xmlEscapeMode.ordinal()];
            String str = QUOTE_ENCODE;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 == 4) {
                            if (cCharAt == '&') {
                                str = AMP_ENCODE;
                            } else if (cCharAt == '<') {
                                str = LT_ENCODE;
                            }
                        }
                        str = null;
                    } else if (cCharAt == '&') {
                        str = AMP_ENCODE;
                    } else if (cCharAt == '\'') {
                        str = APOS_ENCODE;
                    } else if (cCharAt != '<') {
                        str = null;
                    } else {
                        str = LT_ENCODE;
                    }
                } else if (cCharAt != '\"') {
                    if (cCharAt == '<') {
                        str = LT_ENCODE;
                    } else if (cCharAt == '&') {
                        str = AMP_ENCODE;
                    } else if (cCharAt != '\'') {
                        str = null;
                    } else {
                        str = APOS_ENCODE;
                    }
                }
            } else if (cCharAt != '\"') {
                if (cCharAt == '<') {
                    str = LT_ENCODE;
                } else if (cCharAt == '>') {
                    str = GT_ENCODE;
                } else if (cCharAt == '&') {
                    str = AMP_ENCODE;
                } else if (cCharAt != '\'') {
                    str = null;
                } else {
                    str = APOS_ENCODE;
                }
            }
            if (str != null) {
                if (i > i2) {
                    sb.append(charSequence, i2, i);
                }
                sb.append((CharSequence) str);
                i2 = i + 1;
                i = i2;
            } else {
                i++;
            }
        }
        if (i2 == 0) {
            return charSequence;
        }
        if (i > i2) {
            sb.append(charSequence, i2, i);
        }
        return sb;
    }

    /* JADX INFO: renamed from: org.jivesoftware.smack.util.StringUtils$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$jivesoftware$smack$util$StringUtils$XmlEscapeMode;

        static {
            int[] iArr = new int[XmlEscapeMode.values().length];
            $SwitchMap$org$jivesoftware$smack$util$StringUtils$XmlEscapeMode = iArr;
            try {
                iArr[XmlEscapeMode.safe.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$jivesoftware$smack$util$StringUtils$XmlEscapeMode[XmlEscapeMode.forAttribute.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$jivesoftware$smack$util$StringUtils$XmlEscapeMode[XmlEscapeMode.forAttributeApos.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$jivesoftware$smack$util$StringUtils$XmlEscapeMode[XmlEscapeMode.forText.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Deprecated
    public static synchronized String hash(String str) {
        return SHA1.hex(str);
    }

    public static String encodeHex(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            int i2 = i * 2;
            char[] cArr2 = HEX_CHARS;
            cArr[i2] = cArr2[(b & 255) >>> 4];
            cArr[i2 + 1] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public static byte[] toUtf8Bytes(String str) {
        return str.getBytes(StandardCharsets.UTF_8);
    }

    public static String insecureRandomString(int i) {
        return randomString(i, RandomUtil.RANDOM.get());
    }

    public static String secureOnlineAttackSafeRandomString() {
        return randomString(RandomUtil.SECURE_RANDOM.get(), UNAMBIGUOUS_NUMBERS_AND_LETTERS, 10);
    }

    public static String secureUniqueRandomString() {
        return randomString(RandomUtil.SECURE_RANDOM.get(), UNAMBIGUOUS_NUMBERS_AND_LETTERS, 13);
    }

    public static String secureOfflineAttackSafeRandomString() {
        return randomString(RandomUtil.SECURE_RANDOM.get(), UNAMBIGUOUS_NUMBERS_AND_LETTERS, 24);
    }

    private static String randomString(Random random, char[] cArr, int i) {
        CharBuffer charBufferAllocate = CharBuffer.allocate(((i - 1) / 4) + i);
        try {
            randomString(charBufferAllocate, random, cArr, i);
            return charBufferAllocate.flip().toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    private static void randomString(Appendable appendable, Random random, char[] cArr, int i) throws IOException {
        for (int i2 = 1; i2 <= i; i2++) {
            appendable.append(cArr[random.nextInt(cArr.length)]);
            if (i2 % 4 == 0 && i2 < i) {
                appendable.append('-');
            }
        }
    }

    public static String randomString(int i) {
        return randomString(i, RandomUtil.SECURE_RANDOM.get());
    }

    public static String randomString(int i, Random random) {
        if (i == 0) {
            return HttpUrl.FRAGMENT_ENCODE_SET;
        }
        char[] cArr = new char[i];
        for (int i2 = 0; i2 < i; i2++) {
            char[] cArr2 = UNAMBIGUOUS_NUMBERS_AND_LETTERS;
            cArr[i2] = cArr2[random.nextInt(cArr2.length)];
        }
        return new String(cArr);
    }

    public static boolean isNotEmpty(CharSequence charSequence) {
        return !isNullOrEmpty(charSequence);
    }

    public static boolean isNullOrEmpty(CharSequence charSequence) {
        return charSequence == null || isEmpty(charSequence);
    }

    public static boolean isNotEmpty(CharSequence... charSequenceArr) {
        for (CharSequence charSequence : charSequenceArr) {
            if (isNullOrEmpty(charSequence)) {
                return false;
            }
        }
        return true;
    }

    public static boolean isNullOrEmpty(CharSequence... charSequenceArr) {
        for (CharSequence charSequence : charSequenceArr) {
            if (isNotEmpty(charSequence)) {
                return false;
            }
        }
        return true;
    }

    public static boolean isNullOrNotEmpty(CharSequence charSequence) {
        if (charSequence == null) {
            return true;
        }
        return !charSequence.toString().isEmpty();
    }

    public static boolean isEmpty(CharSequence charSequence) {
        return charSequence.length() == 0;
    }

    public static String collectionToString(Collection<? extends Object> collection) {
        return toStringBuilder(collection, " ").toString();
    }

    public static StringBuilder toStringBuilder(Collection<? extends Object> collection, String str) {
        StringBuilder sb = new StringBuilder(collection.size() * 20);
        appendTo(collection, str, sb);
        return sb;
    }

    public static void appendTo(Collection<? extends Object> collection, StringBuilder sb) {
        appendTo(collection, ", ", sb);
    }

    public static <O> void appendTo(Collection<O> collection, StringBuilder sb, Consumer<O> consumer) {
        appendTo(collection, ", ", sb, consumer);
    }

    public static void appendTo(Collection<? extends Object> collection, String str, final StringBuilder sb) {
        appendTo(collection, str, sb, new Consumer() { // from class: org.jivesoftware.smack.util.StringUtils$$ExternalSyntheticLambda0
            @Override // org.jivesoftware.smack.util.Consumer
            public final void accept(Object obj) {
                sb.append(obj);
            }
        });
    }

    public static <O> void appendTo(Collection<O> collection, String str, StringBuilder sb, Consumer<O> consumer) {
        Iterator<O> it = collection.iterator();
        while (it.hasNext()) {
            consumer.accept(it.next());
            if (it.hasNext()) {
                sb.append(str);
            }
        }
    }

    public static String returnIfNotEmptyTrimmed(String str) {
        if (str == null) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.length() > 0) {
            return strTrim;
        }
        return null;
    }

    public static boolean nullSafeCharSequenceEquals(CharSequence charSequence, CharSequence charSequence2) {
        return nullSafeCharSequenceComparator(charSequence, charSequence2) == 0;
    }

    public static int nullSafeCharSequenceComparator(CharSequence charSequence, CharSequence charSequence2) {
        if ((charSequence == null) ^ (charSequence2 == null)) {
            return charSequence == null ? -1 : 1;
        }
        if (charSequence == null && charSequence2 == null) {
            return 0;
        }
        return charSequence.toString().compareTo(charSequence2.toString());
    }

    @Deprecated
    public static <CS extends CharSequence> CS requireNotNullOrEmpty(CS cs, String str) {
        return (CS) requireNotNullNorEmpty(cs, str);
    }

    public static <CS extends CharSequence> CS requireNotNullNorEmpty(CS cs, String str) {
        if (isNullOrEmpty(cs)) {
            throw new IllegalArgumentException(str);
        }
        return cs;
    }

    public static <CS extends CharSequence> CS requireNullOrNotEmpty(CS cs, String str) {
        if (cs == null) {
            return null;
        }
        if (isEmpty(cs)) {
            throw new IllegalArgumentException(str);
        }
        return cs;
    }

    public static String maybeToString(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        return charSequence.toString();
    }

    public static String deleteXmlWhitespace(String str) {
        return XML_WHITESPACE.matcher(str).replaceAll(HttpUrl.FRAGMENT_ENCODE_SET);
    }

    public static Appendable appendHeading(Appendable appendable, String str) throws IOException {
        return appendHeading(appendable, str, '-');
    }

    public static Appendable appendHeading(Appendable appendable, String str, char c) throws IOException {
        appendable.append(str).append('\n');
        for (int i = 0; i < str.length(); i++) {
            appendable.append(c);
        }
        return appendable.append('\n');
    }

    public static List<String> splitLinesPortable(String str) {
        return Arrays.asList(str.split(PORTABLE_NEWLINE_REGEX));
    }

    public static List<String> toStrings(Collection<? extends CharSequence> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<? extends CharSequence> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toString());
        }
        return arrayList;
    }
}

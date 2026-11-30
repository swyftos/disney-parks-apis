package com.github.mustachejava;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.exoplayer2.extractor.flac.FlacConstants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class MustacheParser {
    public static final String DEFAULT_EM = "}}";
    public static final String DEFAULT_SM = "{{";
    private MustacheFactory mf;

    protected MustacheParser(MustacheFactory mustacheFactory) {
        this.mf = mustacheFactory;
    }

    public Mustache compile(String str) {
        Reader reader = this.mf.getReader(str);
        if (reader == null) {
            throw new MustacheException("Failed to find: " + str);
        }
        return compile(reader, str);
    }

    public Mustache compile(Reader reader, String str) {
        return compile(reader, str, "{{", "}}");
    }

    public Mustache compile(Reader reader, String str, String str2, String str3) {
        return compile(reader, null, new AtomicInteger(0), str, str2, str3, true);
    }

    public Mustache compile(Reader reader, String str, String str2, String str3, boolean z) {
        return compile(reader, null, new AtomicInteger(0), str, str2, str3, z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:165:0x0440  */
    /* JADX WARN: Code duplicated, block: B:79:0x01bf  */
    /* JADX WARN: Multi-variable type inference failed */
    protected Mustache compile(Reader reader, String str, AtomicInteger atomicInteger, String str2, String str3, String str4, boolean z) throws MustacheException {
        Reader reader2;
        int i;
        MustacheVisitor mustacheVisitor;
        int i2;
        MustacheVisitor mustacheVisitor2;
        String str5;
        MustacheVisitor mustacheVisitor3;
        int i3;
        String str6;
        String str7;
        String strSubstring;
        StringBuilder sbWrite;
        MustacheVisitor mustacheVisitor4;
        this = this;
        AtomicInteger atomicInteger2 = atomicInteger;
        if (reader == null) {
            throw new MustacheException("Reader is null");
        }
        Reader bufferedReader = reader.markSupported() ? reader : new BufferedReader(reader);
        try {
            int i4 = atomicInteger2.get();
            MustacheVisitor mustacheVisitorCreateMustacheVisitor = this.mf.createMustacheVisitor();
            int i5 = 0;
            int i6 = 1;
            int i7 = atomicInteger2.get() != 0 ? 1 : 0;
            atomicInteger2.compareAndSet(0, 1);
            String str8 = str3;
            String strSubstring2 = str4;
            boolean z2 = z;
            int i8 = i7;
            StringBuilder sb = new StringBuilder();
            int i9 = 0;
            int i10 = 1;
            while (true) {
                try {
                    int i11 = bufferedReader.read();
                    if (i11 == -1) {
                        Reader reader3 = bufferedReader;
                        write(mustacheVisitorCreateMustacheVisitor, sb, str2, atomicInteger2.intValue(), z2);
                        MustacheVisitor mustacheVisitor5 = mustacheVisitorCreateMustacheVisitor;
                        if (str == null) {
                            reader3.close();
                            String str9 = str8;
                            String str10 = strSubstring2;
                            mustacheVisitor5.eof(new TemplateContext(str9, str10, str2, atomicInteger2.get(), z2));
                            return mustacheVisitor5.mustache(new TemplateContext(str9, str10, str2, 0, z2));
                        }
                        throw new MustacheException("Failed to close '" + str + "' tag at line " + i4);
                    }
                    if (i11 == 13) {
                        i9 = i6;
                    } else if (i11 == 10) {
                        atomicInteger2.incrementAndGet();
                        if (i8 == 0 || (i8 != 0 && i10 == 0)) {
                            if (i9 != 0) {
                                sb.append("\r");
                            }
                            sb.append("\n");
                        }
                        sb = this.write(mustacheVisitorCreateMustacheVisitor, sb, str2, atomicInteger2.intValue(), z2);
                        i8 = i5;
                        z2 = i6;
                        i10 = z2 ? 1 : 0;
                    } else {
                        if (i11 == str8.charAt(i5)) {
                            bufferedReader.mark(i6);
                            if (str8.length() == i6 || bufferedReader.read() == str8.charAt(i6)) {
                                StringBuilder sb2 = new StringBuilder();
                                while (true) {
                                    i = bufferedReader.read();
                                    if (i != -1) {
                                        bufferedReader.mark(i6);
                                        if (i != strSubstring2.charAt(0)) {
                                            mustacheVisitor = mustacheVisitorCreateMustacheVisitor;
                                        } else if (strSubstring2.length() > 1) {
                                            mustacheVisitor = mustacheVisitorCreateMustacheVisitor;
                                            if (bufferedReader.read() != strSubstring2.charAt(1)) {
                                                bufferedReader.reset();
                                            }
                                        }
                                        sb2.append((char) i);
                                        mustacheVisitorCreateMustacheVisitor = mustacheVisitor;
                                        i6 = 1;
                                    }
                                    mustacheVisitor = mustacheVisitorCreateMustacheVisitor;
                                }
                                String strTranslate = this.mf.translate(sb2.toString());
                                if (strTranslate.length() == 0) {
                                    throw new MustacheException("Empty mustache in " + str2 + ":" + atomicInteger2);
                                }
                                char cCharAt = strTranslate.charAt(0);
                                String strTrim = strTranslate.substring(1).trim();
                                if (cCharAt == '!') {
                                    reader2 = bufferedReader;
                                    i2 = 1;
                                    mustacheVisitorCreateMustacheVisitor = mustacheVisitor;
                                    sb = write(mustacheVisitorCreateMustacheVisitor, sb, str2, atomicInteger2.intValue(), z2);
                                } else if (cCharAt != '/') {
                                    if (cCharAt != '^') {
                                        reader2 = bufferedReader;
                                        if (cCharAt == '{') {
                                            String strSubstring3 = strTrim;
                                            MustacheVisitor mustacheVisitor6 = mustacheVisitor;
                                            StringBuilder sbWrite2 = write(mustacheVisitor6, sb, str2, atomicInteger2.intValue(), z2);
                                            if (strSubstring2.charAt(1) != '}') {
                                                strSubstring3 = strSubstring3.substring(0, strSubstring3.length() - 1);
                                            } else if (reader2.read() != 125) {
                                                throw new MustacheException("Improperly closed variable in " + str2 + ":" + atomicInteger2);
                                            }
                                            i2 = 1;
                                            String str11 = str8;
                                            String str12 = strSubstring2;
                                            mustacheVisitor6.value(new TemplateContext(str11, str12, str2, atomicInteger2.get(), false), strSubstring3, false);
                                            str8 = str11;
                                            strSubstring2 = str12;
                                            mustacheVisitorCreateMustacheVisitor = mustacheVisitor6;
                                            reader2 = reader2;
                                            sb = sbWrite2;
                                        } else {
                                            switch (cCharAt) {
                                                case '#':
                                                case '$':
                                                    str5 = strSubstring2;
                                                    break;
                                                case '%':
                                                    MustacheVisitor mustacheVisitor7 = mustacheVisitor;
                                                    String str13 = strTrim;
                                                    if (i10 == 0) {
                                                        sb = write(mustacheVisitor7, sb, str2, atomicInteger2.intValue(), z2);
                                                        mustacheVisitor7 = mustacheVisitor7;
                                                    }
                                                    StringBuilder sb3 = sb;
                                                    int iIndexOf = str13.indexOf(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                                                    if (iIndexOf == -1) {
                                                        strSubstring = null;
                                                    } else {
                                                        String strSubstring4 = str13.substring(0, iIndexOf);
                                                        strSubstring = str13.substring(iIndexOf + 1);
                                                        str13 = strSubstring4;
                                                    }
                                                    String str14 = str8;
                                                    String str15 = strSubstring2;
                                                    str8 = str14;
                                                    strSubstring2 = str15;
                                                    mustacheVisitor7.pragma(new TemplateContext(str14, str15, str2, atomicInteger2.get(), z2), str13, strSubstring);
                                                    mustacheVisitorCreateMustacheVisitor = mustacheVisitor7;
                                                    sb = sb3;
                                                    i2 = 1;
                                                    break;
                                                case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                                                    MustacheVisitor mustacheVisitor8 = mustacheVisitor;
                                                    sbWrite = write(mustacheVisitor8, sb, str2, atomicInteger2.intValue(), z2);
                                                    mustacheVisitor4 = mustacheVisitor8;
                                                    mustacheVisitor4.value(new TemplateContext(str8, strSubstring2, str2, atomicInteger2.get(), false), strTrim, false);
                                                    sb = sbWrite;
                                                    mustacheVisitorCreateMustacheVisitor = mustacheVisitor4;
                                                    i2 = 1;
                                                    break;
                                                default:
                                                    switch (cCharAt) {
                                                        case '<':
                                                            str5 = strSubstring2;
                                                            break;
                                                        case '=':
                                                            mustacheVisitorCreateMustacheVisitor = mustacheVisitor;
                                                            sb = write(mustacheVisitorCreateMustacheVisitor, sb, str2, atomicInteger2.intValue(), z2);
                                                            String strReplaceAll = strTranslate.replaceAll("\\s+", "");
                                                            int length = strReplaceAll.length();
                                                            if (length > 6 || (length / 2) * 2 != length) {
                                                                throw new MustacheException("Invalid delimiter string");
                                                            }
                                                            String strSubstring5 = strReplaceAll.substring(1, length / 2);
                                                            strSubstring2 = strReplaceAll.substring(length / 2, length - 1);
                                                            str8 = strSubstring5;
                                                            reader2 = reader2;
                                                            i2 = 1;
                                                            break;
                                                            break;
                                                        case '>':
                                                            MustacheVisitor mustacheVisitor9 = mustacheVisitor;
                                                            sbWrite = write(mustacheVisitor9, sb, str2, atomicInteger2.intValue(), z2);
                                                            mustacheVisitor4 = mustacheVisitor9;
                                                            String str16 = str8;
                                                            String str17 = strSubstring2;
                                                            str8 = str16;
                                                            strSubstring2 = str17;
                                                            mustacheVisitor4.partial(new TemplateContext(str16, str17, str2, atomicInteger2.get(), (z2 ? 1 : 0) & (i10 == true ? 1 : 0)), strTrim);
                                                            sb = sbWrite;
                                                            mustacheVisitorCreateMustacheVisitor = mustacheVisitor4;
                                                            i2 = 1;
                                                            break;
                                                        default:
                                                            if (i == -1) {
                                                                throw new MustacheException("Improperly closed variable in " + str2 + ":" + atomicInteger2);
                                                            }
                                                            try {
                                                                MustacheVisitor mustacheVisitor10 = mustacheVisitor;
                                                                sbWrite = write(mustacheVisitor10, sb, str2, atomicInteger2.intValue(), z2);
                                                                mustacheVisitor4 = mustacheVisitor10;
                                                                mustacheVisitor4.value(new TemplateContext(str8, strSubstring2, str2, atomicInteger2.get(), false), strTranslate.trim(), true);
                                                                sb = sbWrite;
                                                                mustacheVisitorCreateMustacheVisitor = mustacheVisitor4;
                                                                i2 = 1;
                                                            } catch (MustacheException e) {
                                                                e = e;
                                                                reader2 = reader2;
                                                                try {
                                                                    reader2.close();
                                                                    break;
                                                                } catch (IOException unused) {
                                                                }
                                                                throw e;
                                                            } catch (IOException e2) {
                                                                e = e2;
                                                                throw new MustacheException("Failed to read", e);
                                                            }
                                                            break;
                                                            break;
                                                    }
                                                    break;
                                            }
                                        }
                                    } else {
                                        str5 = strSubstring2;
                                        reader2 = bufferedReader;
                                    }
                                    String str18 = str8;
                                    i2 = 1;
                                    boolean z3 = z2 & (i10 == true ? 1 : 0);
                                    int i12 = atomicInteger2.get();
                                    AtomicInteger atomicInteger3 = atomicInteger2;
                                    String str19 = str5;
                                    Reader reader4 = reader2;
                                    try {
                                        Mustache mustacheCompile = compile(reader4, strTrim, atomicInteger3, str2, str18, str19, z3);
                                        reader2 = reader4;
                                        String str20 = str19;
                                        atomicInteger2 = atomicInteger3;
                                        String str21 = str18;
                                        try {
                                            try {
                                                int i13 = atomicInteger2.get() - i12;
                                                if (i10 == 0 || i13 == 0) {
                                                    MustacheVisitor mustacheVisitor11 = mustacheVisitor;
                                                    write(mustacheVisitor11, sb, str2, atomicInteger2.intValue(), z2 ? 1 : 0);
                                                    mustacheVisitor3 = mustacheVisitor11;
                                                } else {
                                                    mustacheVisitor3 = mustacheVisitor;
                                                }
                                                StringBuilder sb4 = new StringBuilder();
                                                if (cCharAt != '#') {
                                                    if (cCharAt == '$') {
                                                        str6 = str21;
                                                        str7 = str20;
                                                        mustacheVisitor3.name(new TemplateContext(str6, str7, str2, i12, z3), r2, mustacheCompile);
                                                    } else if (cCharAt == '<') {
                                                        str6 = str21;
                                                        str7 = str20;
                                                        mustacheVisitor3.extend(new TemplateContext(str6, str7, str2, i12, z3), r2, mustacheCompile);
                                                    } else if (cCharAt == '^') {
                                                        str6 = str21;
                                                        str7 = str20;
                                                        mustacheVisitor3.notIterable(new TemplateContext(str6, str7, str2, i12, z3), strTrim, mustacheCompile);
                                                    }
                                                    str21 = str6;
                                                    str20 = str7;
                                                } else {
                                                    mustacheVisitor3.iterable(new TemplateContext(str21, str20, str2, i12, z3), r2, mustacheCompile);
                                                }
                                                if (i13 != 0) {
                                                    str21 = str21;
                                                    str20 = str20;
                                                    i3 = 1;
                                                } else {
                                                    str21 = str21;
                                                    str20 = str20;
                                                    i3 = 0;
                                                }
                                                str8 = str21;
                                                sb = sb4;
                                                mustacheVisitorCreateMustacheVisitor = mustacheVisitor3;
                                                strSubstring2 = str20;
                                                i8 = i3;
                                            } catch (MustacheException e3) {
                                                e = e3;
                                                reader2.close();
                                                throw e;
                                            }
                                        } catch (IOException e4) {
                                            e = e4;
                                            throw new MustacheException("Failed to read", e);
                                        }
                                    } catch (MustacheException e5) {
                                        e = e5;
                                        reader2 = reader4;
                                    } catch (IOException e6) {
                                        e = e6;
                                    }
                                } else {
                                    MustacheVisitor mustacheVisitor12 = mustacheVisitor;
                                    String str22 = str8;
                                    String str23 = strSubstring2;
                                    if (z2 == 0 || i10 == 0) {
                                        write(mustacheVisitor12, sb, str2, atomicInteger2.intValue(), z2);
                                        mustacheVisitor2 = mustacheVisitor12;
                                    } else {
                                        mustacheVisitor2 = mustacheVisitor12;
                                    }
                                    if (!strTrim.equals(str)) {
                                        throw new MustacheException("Mismatched start/end tags: " + str + " != " + strTrim + " in " + str2 + ":" + atomicInteger2);
                                    }
                                    return mustacheVisitor2.mustache(new TemplateContext(str22, str23, str2, 0, z2));
                                }
                                i6 = i2;
                                bufferedReader = reader2;
                                z2 = 0;
                            } else {
                                bufferedReader.reset();
                                Reader reader5 = bufferedReader;
                                int i14 = i6;
                                if (i10 == 0 && (i11 == 32 || i11 == 9 || i11 == 13)) {
                                    i10 = i14;
                                } else {
                                    i10 = 0;
                                }
                                sb.append((char) i11);
                                i6 = i14;
                                bufferedReader = reader5;
                                z2 = z2;
                            }
                        } else {
                            Reader reader6 = bufferedReader;
                            int i15 = i6;
                            if (i10 == 0) {
                                i10 = 0;
                            } else {
                                i10 = 0;
                            }
                            sb.append((char) i11);
                            i6 = i15;
                            bufferedReader = reader6;
                            z2 = z2;
                        }
                        i5 = 0;
                        i9 = 0;
                    }
                } catch (IOException e7) {
                    e = e7;
                }
            }
        } catch (MustacheException e8) {
            e = e8;
            reader2 = bufferedReader;
        }
    }

    private StringBuilder write(MustacheVisitor mustacheVisitor, StringBuilder sb, String str, int i, boolean z) {
        mustacheVisitor.write(new TemplateContext(null, null, str, i, z), sb.toString());
        return new StringBuilder();
    }
}

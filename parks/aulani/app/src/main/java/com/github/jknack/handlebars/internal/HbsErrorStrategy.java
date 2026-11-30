package com.github.jknack.handlebars.internal;

import com.github.jknack.handlebars.HandlebarsException;
import com.github.jknack.handlebars.io.TemplateLoader;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import org.antlr.v4.runtime.DefaultErrorStrategy;
import org.antlr.v4.runtime.InputMismatchException;
import org.antlr.v4.runtime.NoViableAltException;
import org.antlr.v4.runtime.Parser;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Token;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
class HbsErrorStrategy extends DefaultErrorStrategy {
    public void sync(Parser parser) {
    }

    HbsErrorStrategy() {
    }

    private class ErrorStrategyVisitor extends HbsParserBaseVisitor<String> {
        private String endDelimiter;
        private String startDelimiter;

        public ErrorStrategyVisitor(String str, String str2) {
            this.startDelimiter = (String) Validate.notEmpty(str, "The startDelimiter can't be empty/null.", new Object[0]);
            this.endDelimiter = (String) Validate.notEmpty(str2, "The end delimiter can't be empty/null.", new Object[0]);
        }

        @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
        public String visitVar(HbsParser.VarContext varContext) {
            if (varContext.stop == null) {
                return this.endDelimiter;
            }
            return null;
        }

        @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
        public String visitTvar(HbsParser.TvarContext tvarContext) {
            if (tvarContext.stop == null) {
                return "}" + this.endDelimiter;
            }
            return null;
        }

        @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
        public String visitAmpvar(HbsParser.AmpvarContext ampvarContext) {
            if (ampvarContext.stop == null) {
                return this.endDelimiter;
            }
            return null;
        }

        @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
        public String visitBlock(HbsParser.BlockContext blockContext) {
            if (blockContext.stop == null) {
                return this.startDelimiter + TemplateLoader.DEFAULT_PREFIX;
            }
            return null;
        }

        @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
        public String visitUnless(HbsParser.UnlessContext unlessContext) {
            if (unlessContext.stop == null) {
                return this.endDelimiter;
            }
            return null;
        }

        @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
        public String visitPartial(HbsParser.PartialContext partialContext) {
            if (partialContext.stop == null) {
                return this.endDelimiter;
            }
            return null;
        }

        @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
        public String visitComment(HbsParser.CommentContext commentContext) {
            if (commentContext.stop == null) {
                return this.endDelimiter;
            }
            return null;
        }

        @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
        public String visitDelimiters(HbsParser.DelimitersContext delimitersContext) {
            if (delimitersContext.stop == null) {
                return "=" + this.endDelimiter;
            }
            return null;
        }
    }

    public void recover(Parser parser, RecognitionException recognitionException) {
        throw new HandlebarsException((Throwable) recognitionException);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.antlr.v4.runtime.InputMismatchException */
    public Token recoverInline(Parser parser) throws InputMismatchException {
        throw new InputMismatchException(parser);
    }

    public void reportNoViableAlternative(Parser parser, NoViableAltException noViableAltException) {
        HbsLexer tokenSource = ((HbsParser) parser).getTokenStream().getTokenSource();
        String str = (String) new ErrorStrategyVisitor(tokenSource.start, tokenSource.end).visit(noViableAltException.getCtx());
        if (str != null) {
            parser.notifyErrorListeners(noViableAltException.getOffendingToken(), str, noViableAltException);
        } else {
            super.reportNoViableAlternative(parser, noViableAltException);
        }
    }

    public void reportMissingToken(Parser parser) {
        if (this.errorRecoveryMode) {
            return;
        }
        parser.notifyErrorListeners(parser.getCurrentToken(), getExpectedTokens(parser).toString(parser.getTokenNames()), (RecognitionException) null);
    }

    public void reportInputMismatch(Parser parser, InputMismatchException inputMismatchException) {
        parser.notifyErrorListeners(inputMismatchException.getOffendingToken(), inputMismatchException.getExpectedTokens().toString(displayNames(parser)), inputMismatchException);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007f  */
    private String[] displayNames(Parser parser) {
        HbsLexer tokenSource = ((HbsParser) parser).getTokenStream().getTokenSource();
        String[] tokenNames = parser.getTokenNames();
        int length = tokenNames.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            String[] strArrSplit = StringUtils.split(tokenNames[i], "_");
            String str = "=";
            if (strArrSplit[0].equals("START")) {
                if (strArrSplit.length <= 1) {
                    str = "";
                } else if (strArrSplit[1].equals("COMMENT")) {
                    str = "!";
                } else if (strArrSplit[1].equals("AMP")) {
                    str = "&";
                } else if (strArrSplit[1].equals("T")) {
                    str = "{";
                } else if (strArrSplit[1].equals("BLOCK")) {
                    str = "#";
                } else if (!strArrSplit[1].equals("DELIM")) {
                    if (strArrSplit[1].equals("PARTIAL")) {
                        str = ">";
                    } else {
                        str = "";
                    }
                }
                strArr[i] = tokenSource.start + str;
            } else if (strArrSplit[0].equals("END")) {
                if (strArrSplit.length > 1) {
                    if (strArrSplit[1].equals("BLOCK")) {
                        strArr[i] = tokenSource.start + TemplateLoader.DEFAULT_PREFIX;
                    } else if (strArrSplit[1].equals("DELIM")) {
                        strArr[i] = "=" + tokenSource.end;
                    } else if (strArrSplit[1].equals("T")) {
                        strArr[i] = "}" + tokenSource.end;
                    } else {
                        strArr[i] = "" + tokenSource.end;
                    }
                } else {
                    strArr[i] = "" + tokenSource.end;
                }
            } else if (strArrSplit[0].equals("UNLESS")) {
                strArr[i] = "^";
            } else if (strArrSplit[0].equals("NL")) {
                strArr[i] = "\\n";
            } else if (strArrSplit[0].equals("WS")) {
                strArr[i] = "space";
            } else if (strArrSplit[0].equals("DOUBLE")) {
                strArr[i] = "string";
            } else if (strArrSplit[0].equals("SINGLE")) {
                strArr[i] = "string";
            } else if (strArrSplit[0].equals("QID")) {
                strArr[i] = TtmlNode.ATTR_ID;
            } else {
                strArr[i] = tokenNames[i];
            }
            strArr[i] = strArr[i].toLowerCase().replace("'", "");
        }
        return strArr;
    }
}

package com.github.jknack.handlebars.internal;

import com.github.jknack.handlebars.Context;
import com.github.jknack.handlebars.Handlebars;
import com.github.jknack.handlebars.HelperRegistry;
import com.github.jknack.handlebars.TagType;
import com.github.jknack.handlebars.Template;
import com.github.jknack.handlebars.io.TemplateLoader;
import com.github.jknack.handlebars.io.TemplateSource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.antlr.v4.runtime.CommonToken;
import org.antlr.v4.runtime.RuleContext;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.TerminalNode;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
abstract class TemplateBuilder extends HbsParserBaseVisitor<Object> {
    private Handlebars handlebars;
    private Boolean hasTag;
    protected StringBuilder line = new StringBuilder();
    private TemplateSource source;

    protected abstract void reportError(CommonToken commonToken, int i, int i2, String str);

    public TemplateBuilder(Handlebars handlebars, TemplateSource templateSource) {
        this.handlebars = (Handlebars) Validate.notNull(handlebars, "The handlebars can't be null.", new Object[0]);
        this.source = (TemplateSource) Validate.notNull(templateSource, "The template source is requied.", new Object[0]);
    }

    /* JADX INFO: renamed from: visit, reason: merged with bridge method [inline-methods] */
    public Template m184visit(ParseTree parseTree) {
        return (Template) super.visit(parseTree);
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
    public Template visitBlock(HbsParser.BlockContext blockContext) {
        Template templateVisitBody;
        HbsParser.SexprContext sexprContextSexpr = blockContext.sexpr();
        Token symbol = sexprContextSexpr.QID().getSymbol();
        String text = symbol.getText();
        String text2 = blockContext.nameEnd.getText();
        if (!text.equals(text2)) {
            reportError(null, blockContext.nameEnd.getLine(), blockContext.nameEnd.getCharPositionInLine(), String.format("found: '%s', expected: '%s'", text2, text));
        }
        hasTag(true);
        Block block = new Block(this.handlebars, text, false, params(sexprContextSexpr.param()), hash(sexprContextSexpr.hash()));
        block.filename(this.source.filename());
        block.position(symbol.getLine(), symbol.getCharPositionInLine());
        String text3 = blockContext.start.getText();
        String strSubstring = text3.substring(0, text3.length() - 1);
        block.startDelimiter(strSubstring);
        block.endDelimiter(blockContext.stop.getText());
        Template templateVisitBody2 = visitBody(blockContext.thenBody);
        if (templateVisitBody2 != null) {
            block.body(templateVisitBody2);
        }
        HbsParser.ElseBlockContext elseBlockContextElseBlock = blockContext.elseBlock();
        if (elseBlockContextElseBlock != null && (templateVisitBody = visitBody(elseBlockContextElseBlock.unlessBody)) != null) {
            String text4 = elseBlockContextElseBlock.inverseToken.getText();
            if (text4.startsWith(strSubstring)) {
                text4 = text4.substring(strSubstring.length());
            }
            block.inverse(text4, templateVisitBody);
        }
        hasTag(true);
        return block;
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
    public Template visitUnless(HbsParser.UnlessContext unlessContext) {
        hasTag(true);
        Block block = new Block(this.handlebars, unlessContext.nameStart.getText(), true, Collections.emptyList(), Collections.emptyMap());
        block.filename(this.source.filename());
        block.position(unlessContext.nameStart.getLine(), unlessContext.nameStart.getCharPositionInLine());
        String text = unlessContext.start.getText();
        block.startDelimiter(text.substring(0, text.length() - 1));
        block.endDelimiter(unlessContext.stop.getText());
        Template templateVisitBody = visitBody(unlessContext.body());
        if (templateVisitBody != null) {
            block.body(templateVisitBody);
        }
        hasTag(true);
        return block;
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
    public Template visitVar(HbsParser.VarContext varContext) {
        hasTag(false);
        HbsParser.SexprContext sexprContextSexpr = varContext.sexpr();
        return newVar(sexprContextSexpr.QID().getSymbol(), TagType.VAR, params(sexprContextSexpr.param()), hash(sexprContextSexpr.hash()), varContext.start.getText(), varContext.stop.getText());
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
    public Object visitEscape(HbsParser.EscapeContext escapeContext) {
        Token symbol = escapeContext.ESC_VAR().getSymbol();
        String strSubstring = symbol.getText().substring(1);
        this.line.append(strSubstring);
        return new Text(strSubstring, "\\").filename(this.source.filename()).position(symbol.getLine(), symbol.getCharPositionInLine());
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
    public Template visitTvar(HbsParser.TvarContext tvarContext) {
        hasTag(false);
        HbsParser.SexprContext sexprContextSexpr = tvarContext.sexpr();
        return newVar(sexprContextSexpr.QID().getSymbol(), TagType.TRIPLE_VAR, params(sexprContextSexpr.param()), hash(sexprContextSexpr.hash()), tvarContext.start.getText(), tvarContext.stop.getText());
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
    public Template visitAmpvar(HbsParser.AmpvarContext ampvarContext) {
        hasTag(false);
        HbsParser.SexprContext sexprContextSexpr = ampvarContext.sexpr();
        return newVar(sexprContextSexpr.QID().getSymbol(), TagType.AMP_VAR, params(sexprContextSexpr.param()), hash(sexprContextSexpr.hash()), ampvarContext.start.getText(), ampvarContext.stop.getText());
    }

    private Template newVar(Token token, TagType tagType, List<Object> list, Map<String, Object> map, String str, String str2) {
        String text = token.getText();
        if (this.handlebars.helper(text) == null && ((list.size() > 0 || map.size() > 0 || tagType == TagType.SUB_EXPRESSION) && this.handlebars.helper(HelperRegistry.HELPER_MISSING) == null)) {
            reportError(null, token.getLine(), token.getCharPositionInLine(), "could not find helper: '" + text + "'");
        }
        return new Variable(this.handlebars, text, tagType, list, map).startDelimiter(str).endDelimiter(str2).filename(this.source.filename()).position(token.getLine(), token.getCharPositionInLine());
    }

    private Map<String, Object> hash(List<HbsParser.HashContext> list) {
        if (list == null || list.size() == 0) {
            return Collections.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (HbsParser.HashContext hashContext : list) {
            linkedHashMap.put(hashContext.QID().getText(), super.visit((ParseTree) hashContext.hashValue()));
        }
        return linkedHashMap;
    }

    private List<Object> params(List<HbsParser.ParamContext> list) {
        if (list == null || list.size() == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<HbsParser.ParamContext> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(super.visit((ParseTree) it.next()));
        }
        return arrayList;
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
    public Object visitBoolParam(HbsParser.BoolParamContext boolParamContext) {
        return Boolean.valueOf(boolParamContext.getText());
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
    public Object visitSubexpression(HbsParser.SubexpressionContext subexpressionContext) {
        HbsParser.SexprContext sexprContextSexpr = subexpressionContext.sexpr();
        return newVar(sexprContextSexpr.QID().getSymbol(), TagType.SUB_EXPRESSION, params(sexprContextSexpr.param()), hash(sexprContextSexpr.hash()), subexpressionContext.start.getText(), subexpressionContext.stop.getText());
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
    public Object visitBoolHash(HbsParser.BoolHashContext boolHashContext) {
        return Boolean.valueOf(boolHashContext.getText());
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
    public Object visitCharHash(HbsParser.CharHashContext charHashContext) {
        return charLiteral(charHashContext);
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
    public Object visitStringHash(HbsParser.StringHashContext stringHashContext) {
        return stringLiteral(stringHashContext);
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
    public Object visitStringParam(HbsParser.StringParamContext stringParamContext) {
        return stringLiteral(stringParamContext);
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
    public Object visitCharParam(HbsParser.CharParamContext charParamContext) {
        return charLiteral(charParamContext);
    }

    private String charLiteral(RuleContext ruleContext) {
        return ruleContext.getText().replace("\\'", "'");
    }

    private String stringLiteral(RuleContext ruleContext) {
        return ruleContext.getText().replace("\\\"", "\"");
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
    public Object visitRefHash(HbsParser.RefHashContext refHashContext) {
        return refHashContext.getText();
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
    public Object visitRefPram(HbsParser.RefPramContext refPramContext) {
        return refPramContext.getText();
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
    public Object visitIntHash(HbsParser.IntHashContext intHashContext) {
        return Integer.valueOf(Integer.parseInt(intHashContext.getText()));
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
    public Object visitIntParam(HbsParser.IntParamContext intParamContext) {
        return Integer.valueOf(Integer.parseInt(intParamContext.getText()));
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
    public Template visitTemplate(HbsParser.TemplateContext templateContext) {
        Template templateVisitBody = visitBody(templateContext.body());
        if (!this.handlebars.infiniteLoops() && (templateVisitBody instanceof BaseTemplate)) {
            templateVisitBody = infiniteLoop(this.source, (BaseTemplate) templateVisitBody);
        }
        destroy();
        return templateVisitBody;
    }

    private static Template infiniteLoop(final TemplateSource templateSource, BaseTemplate baseTemplate) {
        return new ForwardingTemplate(baseTemplate) { // from class: com.github.jknack.handlebars.internal.TemplateBuilder.1
            @Override // com.github.jknack.handlebars.internal.ForwardingTemplate
            protected void beforeApply(Context context) {
                ((LinkedList) context.data(Context.INVOCATION_STACK)).addLast(templateSource);
            }

            @Override // com.github.jknack.handlebars.internal.ForwardingTemplate
            protected void afterApply(Context context) {
                LinkedList linkedList = (LinkedList) context.data(Context.INVOCATION_STACK);
                if (linkedList.isEmpty()) {
                    return;
                }
                linkedList.removeLast();
            }
        };
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
    public Template visitPartial(HbsParser.PartialContext partialContext) {
        hasTag(true);
        Token symbol = partialContext.PATH().getSymbol();
        String text = symbol.getText();
        if (text.startsWith("[") && text.endsWith("]")) {
            text = text.substring(1, text.length() - 1);
        }
        if (text.startsWith(TemplateLoader.DEFAULT_PREFIX)) {
            reportError(null, symbol.getLine(), symbol.getCharPositionInLine(), "found: '/', partial shouldn't start with '/'");
        }
        String string = this.line.toString();
        if (!hasTag() || StringUtils.isEmpty(string) || !StringUtils.isEmpty(string.trim())) {
            string = null;
        }
        TerminalNode terminalNodeQID = partialContext.QID();
        String text2 = partialContext.start.getText();
        return new Partial(this.handlebars, text, terminalNodeQID != null ? terminalNodeQID.getText() : null).startDelimiter(text2.substring(0, text2.length() - 1)).endDelimiter(partialContext.stop.getText()).indent(string).filename(this.source.filename()).position(symbol.getLine(), symbol.getCharPositionInLine());
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
    public Template visitBody(HbsParser.BodyContext bodyContext) {
        List<HbsParser.StatementContext> listStatement = bodyContext.statement();
        if (listStatement.size() == 0) {
            return Template.EMPTY;
        }
        if (listStatement.size() == 1) {
            return m184visit((ParseTree) listStatement.get(0));
        }
        TemplateList templateList = new TemplateList();
        Iterator<HbsParser.StatementContext> it = listStatement.iterator();
        Template template = null;
        while (it.hasNext()) {
            Template templateM184visit = m184visit((ParseTree) it.next());
            if (templateM184visit != null) {
                if (templateM184visit instanceof Text) {
                    if (!(template instanceof Text)) {
                        templateList.add(templateM184visit);
                    } else {
                        ((Text) template).append(((Text) templateM184visit).textWithoutEscapeChar());
                    }
                } else {
                    templateList.add(templateM184visit);
                }
                template = templateM184visit;
            }
        }
        return templateList.size() == 1 ? templateList.iterator().next() : templateList;
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
    public Object visitComment(HbsParser.CommentContext commentContext) {
        return Template.EMPTY;
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
    public Template visitStatement(HbsParser.StatementContext statementContext) {
        return m184visit(statementContext.getChild(0));
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
    public Template visitText(HbsParser.TextContext textContext) {
        String text = textContext.getText();
        this.line.append(text);
        return new Text(text).filename(this.source.filename()).position(textContext.start.getLine(), textContext.start.getCharPositionInLine());
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
    public Template visitSpaces(HbsParser.SpacesContext spacesContext) {
        Token symbol = spacesContext.SPACE().getSymbol();
        String text = symbol.getText();
        this.line.append(text);
        if (symbol.getChannel() == 1) {
            return null;
        }
        return new Text(text).filename(this.source.filename()).position(spacesContext.start.getLine(), spacesContext.start.getCharPositionInLine());
    }

    @Override // com.github.jknack.handlebars.internal.HbsParserBaseVisitor, com.github.jknack.handlebars.internal.HbsParserVisitor
    public BaseTemplate visitNewline(HbsParser.NewlineContext newlineContext) {
        Token symbol = newlineContext.NL().getSymbol();
        if (symbol.getChannel() == 1) {
            return null;
        }
        this.line.setLength(0);
        return new Text(symbol.getText()).filename(this.source.filename()).position(symbol.getLine(), symbol.getCharPositionInLine());
    }

    private boolean hasTag() {
        Boolean bool;
        if (!this.handlebars.prettyPrint() || (bool = this.hasTag) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    private void hasTag(boolean z) {
        if (this.hasTag != Boolean.FALSE) {
            this.hasTag = Boolean.valueOf(z);
        }
    }

    private void destroy() {
        this.handlebars = null;
        this.source = null;
        this.hasTag = null;
        StringBuilder sb = this.line;
        sb.delete(0, sb.length());
        this.line = null;
    }

    protected void reportError(CommonToken commonToken, String str) {
        reportError(commonToken, commonToken.getLine(), commonToken.getCharPositionInLine(), str);
    }
}

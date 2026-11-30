package com.github.jknack.handlebars.internal;

import org.antlr.v4.runtime.tree.ParseTreeListener;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface HbsParserListener extends ParseTreeListener {
    void enterAmpvar(HbsParser.AmpvarContext ampvarContext);

    void enterBlock(HbsParser.BlockContext blockContext);

    void enterBody(HbsParser.BodyContext bodyContext);

    void enterBoolHash(HbsParser.BoolHashContext boolHashContext);

    void enterBoolParam(HbsParser.BoolParamContext boolParamContext);

    void enterCharHash(HbsParser.CharHashContext charHashContext);

    void enterCharParam(HbsParser.CharParamContext charParamContext);

    void enterComment(HbsParser.CommentContext commentContext);

    void enterDelimiters(HbsParser.DelimitersContext delimitersContext);

    void enterElseBlock(HbsParser.ElseBlockContext elseBlockContext);

    void enterEscape(HbsParser.EscapeContext escapeContext);

    void enterHash(HbsParser.HashContext hashContext);

    void enterIntHash(HbsParser.IntHashContext intHashContext);

    void enterIntParam(HbsParser.IntParamContext intParamContext);

    void enterNewline(HbsParser.NewlineContext newlineContext);

    void enterPartial(HbsParser.PartialContext partialContext);

    void enterRefHash(HbsParser.RefHashContext refHashContext);

    void enterRefPram(HbsParser.RefPramContext refPramContext);

    void enterSexpr(HbsParser.SexprContext sexprContext);

    void enterSpaces(HbsParser.SpacesContext spacesContext);

    void enterStatement(HbsParser.StatementContext statementContext);

    void enterStringHash(HbsParser.StringHashContext stringHashContext);

    void enterStringParam(HbsParser.StringParamContext stringParamContext);

    void enterSubexpression(HbsParser.SubexpressionContext subexpressionContext);

    void enterTemplate(HbsParser.TemplateContext templateContext);

    void enterText(HbsParser.TextContext textContext);

    void enterTvar(HbsParser.TvarContext tvarContext);

    void enterUnless(HbsParser.UnlessContext unlessContext);

    void enterVar(HbsParser.VarContext varContext);

    void exitAmpvar(HbsParser.AmpvarContext ampvarContext);

    void exitBlock(HbsParser.BlockContext blockContext);

    void exitBody(HbsParser.BodyContext bodyContext);

    void exitBoolHash(HbsParser.BoolHashContext boolHashContext);

    void exitBoolParam(HbsParser.BoolParamContext boolParamContext);

    void exitCharHash(HbsParser.CharHashContext charHashContext);

    void exitCharParam(HbsParser.CharParamContext charParamContext);

    void exitComment(HbsParser.CommentContext commentContext);

    void exitDelimiters(HbsParser.DelimitersContext delimitersContext);

    void exitElseBlock(HbsParser.ElseBlockContext elseBlockContext);

    void exitEscape(HbsParser.EscapeContext escapeContext);

    void exitHash(HbsParser.HashContext hashContext);

    void exitIntHash(HbsParser.IntHashContext intHashContext);

    void exitIntParam(HbsParser.IntParamContext intParamContext);

    void exitNewline(HbsParser.NewlineContext newlineContext);

    void exitPartial(HbsParser.PartialContext partialContext);

    void exitRefHash(HbsParser.RefHashContext refHashContext);

    void exitRefPram(HbsParser.RefPramContext refPramContext);

    void exitSexpr(HbsParser.SexprContext sexprContext);

    void exitSpaces(HbsParser.SpacesContext spacesContext);

    void exitStatement(HbsParser.StatementContext statementContext);

    void exitStringHash(HbsParser.StringHashContext stringHashContext);

    void exitStringParam(HbsParser.StringParamContext stringParamContext);

    void exitSubexpression(HbsParser.SubexpressionContext subexpressionContext);

    void exitTemplate(HbsParser.TemplateContext templateContext);

    void exitText(HbsParser.TextContext textContext);

    void exitTvar(HbsParser.TvarContext tvarContext);

    void exitUnless(HbsParser.UnlessContext unlessContext);

    void exitVar(HbsParser.VarContext varContext);
}

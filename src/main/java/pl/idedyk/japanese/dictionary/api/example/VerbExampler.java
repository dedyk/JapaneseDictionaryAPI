package pl.idedyk.japanese.dictionary.api.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import pl.idedyk.japanese.dictionary.api.dto.AttributeList;
import pl.idedyk.japanese.dictionary.api.dto.AttributeType;
import pl.idedyk.japanese.dictionary.api.dto.DictionaryEntryType;
import pl.idedyk.japanese.dictionary.api.example.dto.ExampleGroupType;
import pl.idedyk.japanese.dictionary.api.example.dto.ExampleGroupTypeElements;
import pl.idedyk.japanese.dictionary.api.example.dto.ExampleRequest;
import pl.idedyk.japanese.dictionary.api.example.dto.ExampleResult;
import pl.idedyk.japanese.dictionary.api.gramma.dto.GrammaFormConjugateResult;
import pl.idedyk.japanese.dictionary.api.gramma.dto.GrammaFormConjugateResultType;
import pl.idedyk.japanese.dictionary.api.grammaexample.GrammaExampleHelper;
import pl.idedyk.japanese.dictionary.api.keigo.KeigoHelper;
import pl.idedyk.japanese.dictionary.api.keigo.KeigoHelper.KeigoEntry;

public class VerbExampler {
	public static List<ExampleGroupTypeElements> makeAll(KeigoHelper keigoHelper, ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache, boolean addVirtual) {

		List<ExampleGroupTypeElements> result = new ArrayList<ExampleGroupTypeElements>();

		// like : suki		
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_LIKE, makeSukiExample(exampleRequest));

		// dislike : kirai		
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_DISLIKE, makeKiraiExample(exampleRequest));

		// stem + ni + iku
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_STEM_NI_IKU,
				makeStemNiIkuExample(exampleRequest, grammaFormCache));

		// te iru
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TE_IRU,
				makeTeIruExample(exampleRequest, grammaFormCache));

		// te kudasai
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TE_KUDASAI,
				makeTeKudasaiExample(exampleRequest, grammaFormCache));

		// te kure
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TE_KURE,
				makeTeKureExample(exampleRequest, grammaFormCache));		

		// te choudai
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TE_CHOUDAI,
				makeTeChoudaiExample(exampleRequest, grammaFormCache));		
		
		// te mo ii desu
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TE_MO_II,
				makeTeMoIiExample(exampleRequest, grammaFormCache));

		// te wa ikemasen
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TE_HA_IKEMASEN,
				makeTeHaIkemasenExample(exampleRequest, grammaFormCache));

		// nai de kudasai
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_NAI_DE_KUDASAI,
				makeNaiDeKudasai(exampleRequest, grammaFormCache));
		
		// imperative not (zakaz)
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_IMPERATIVE_NOT,
				makeImperativeNot(exampleRequest, grammaFormCache));

		// mada te imasen
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_MADA_TE_IMASEN,
				makeMadaTeImasen(exampleRequest, grammaFormCache));

		// tsumori desu
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TSUMORI_DESU,
				makeTsumoriDesu(exampleRequest, grammaFormCache));

		// koto ga aru
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_KOTO_GA_ARU,
				makeKotoGaAru(exampleRequest, grammaFormCache));

		// tai
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TAI,
				makeTaiExample(exampleRequest, grammaFormCache));

		// tagaru
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TAGARU,
				makeTagaruExample(exampleRequest, grammaFormCache));

		// n desu
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_N_DESU, makeNDesuExample(exampleRequest));

		// sugiru
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_SUGIRU,
				makeSugiruExample(exampleRequest, grammaFormCache));

		// advice
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_ADVICE,
				makeAdviceExample(exampleRequest, grammaFormCache));

		// nakucha ikenai
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_NAKUCHA_IKENAI,
				makeNakuchaIkenaiExample(exampleRequest, grammaFormCache));

		// deshou
		// GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_DESHOU, makeDeshouExample(exampleRequest));

		// te miru
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TE_MIRU,
				makeTeMiruExample(exampleRequest, grammaFormCache));
		
		// you to suru
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERV_YOU_TO_SURU,
				makeYouToSuruExample(exampleRequest, grammaFormCache));
		
		// kamoshi remasen
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_KAMOSHI_REMASEN,
				makeKamoshiRemasenExample(exampleRequest));

		// tara dou desu ka
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TARA_DOU_DESU_KA,
				makeTaraDouDesuKaExample(exampleRequest, grammaFormCache));

		// ou to omou
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_OU_TO_OMOU,
				makeOuToOmou(exampleRequest, grammaFormCache));

		// ou to omotte iru
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_OU_TO_OMOTTE_IRU,
				makeOuToOmotteIru(exampleRequest, grammaFormCache));

		// te oku
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TE_OKU,
				makeTeOkuExample(exampleRequest, grammaFormCache));

		// te ageru
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TE_AGERU,
				makeTeAgeruExample(exampleRequest, grammaFormCache));

		// te kureru
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TE_KURERU,
				makeTeKureruExample(exampleRequest, grammaFormCache));

		// te morau
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TE_MORAU,
				makeTeMorauExample(exampleRequest, grammaFormCache));

		// te kudasai
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_REQUEST,
				makeRequest(exampleRequest, grammaFormCache));

		// to ii to others
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TO_II_TO_OTHERS,
				makeToIIToOthers(exampleRequest, grammaFormCache));

		// to ii to me
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TO_II_TO_ME,
				makeToIIToMe(exampleRequest, grammaFormCache));

		// toki
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TOKI, makeToki(exampleRequest, grammaFormCache));

		// te arigatou
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TE_ARIGATOU,
				makeTeArigatou(exampleRequest, grammaFormCache));

		// te kute arigatou
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_KUTE_ARIGATOU,
				makeKuteArigatou(exampleRequest, grammaFormCache));

		// te sumimasen
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TE_SUMIMASEN,
				makeTeSumimasen(exampleRequest, grammaFormCache));

		// kute sumimasen
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_KUTE_SUMIMASEN,
				makeKuteSumimasen(exampleRequest, grammaFormCache));

		// sou desu (hear)
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_SOU_DESU_HEAR,
				makeSouDesuHear(exampleRequest, grammaFormCache));

		// sou desu (hear)
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TTE, makeTte(exampleRequest, grammaFormCache));

		// sou desu (looks like)
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_SOU_DESU_LOOKS_LIKE, makeSouLooksLikeExample(exampleRequest, grammaFormCache));		
		
		// tara
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TARA,
				makeTaraExample(exampleRequest, grammaFormCache));

		// tari
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TARI,
				makeTariExample(exampleRequest, grammaFormCache));

		// tarou
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TAROU,
				makeTarouExample(exampleRequest, grammaFormCache));
		
		// nakute mo ii desu
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_NAKUTE_MO_II_DESU,
				makeNakuteMoIiDesu(exampleRequest, grammaFormCache));

		// mitai desu
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_MITAI_DESU,
				makeMitaiDesuExample(exampleRequest, grammaFormCache));

		// mae ni
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_MAE_NI,
				makeMaeNi(exampleRequest, grammaFormCache));

		// te kara
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TE_KARA,
				makeTeKara(exampleRequest, grammaFormCache));

		// te shimau
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TE_SHIMAU,
				makeTeShimau(exampleRequest, grammaFormCache));

		// to
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TO, makeTo(exampleRequest, grammaFormCache));

		// nagara
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_NAGARA,
				makeNagara(exampleRequest, grammaFormCache));

		// ba yokatta
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_BA_YOKATTA,
				makeBaYokatta(exampleRequest, grammaFormCache));

		// te yokatta
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TE_YOKATTA,
				makeTeYokatta(exampleRequest, grammaFormCache));

		// nakute yokatta
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_NAKUTE_YOKATTA,
				makeNakuteYokatta(exampleRequest, grammaFormCache));

		// ba negative yokatta
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_BA_NEGATIVE_YOKATTA,
				makeBaNegativeYokatta(exampleRequest, grammaFormCache));

		// keigo kudasai
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_KEIGO_KUDASAI,
				makeKeigoKudasai(keigoHelper, exampleRequest, grammaFormCache));

		// hazu desu
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_HAZU_DESU,
				makeHazuDesu(exampleRequest, grammaFormCache));

		// questions with larger sentences
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_QUESTIONS_WITH_LARGER_SENTENCES,
				makeQuestionsWithLargerSentences(exampleRequest, grammaFormCache));

		// yasui
		GrammaExampleHelper
				.addExample(result, ExampleGroupType.VERB_YASUI, makeYasui(exampleRequest, grammaFormCache));

		// nikui
		GrammaExampleHelper
				.addExample(result, ExampleGroupType.VERB_NIKUI, makeNikui(exampleRequest, grammaFormCache));

		// te aru
		if ((exampleRequest.getAttributeList() != null && exampleRequest.getAttributeList().contains(AttributeType.VERB_TRANSITIVITY) == true)
				|| exampleRequest.getDictionaryEntryTypeList().contains(DictionaryEntryType.WORD_VERB_IRREGULAR) == true) {
			GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TE_ARU,
					makeTeAruExample(exampleRequest, grammaFormCache));
		}

		// te iru aida ni
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TE_IRU_AIDA_NI,
				makeTeIruAidaNi(exampleRequest, grammaFormCache));

		// te hoshii
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TE_HOSHII,
				makeTeHoshii(exampleRequest, grammaFormCache));

		// negative te hoshii
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_NEGATIVE_TE_HOSHII,
				makeNegativeTeHoshii(exampleRequest, grammaFormCache));

		// make let verb
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_MAKE_LET,
				makeMakeLet(exampleRequest, grammaFormCache));

		// let verb
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_LET, makeLet(exampleRequest, grammaFormCache));

		// imperative (rozkaz)
		GrammaExampleHelper
		.addExample(result, ExampleGroupType.VERB_IMPERATIVE, makeImperative(exampleRequest, grammaFormCache));
		
		// nasai
		GrammaExampleHelper
				.addExample(result, ExampleGroupType.VERB_NASAI, makeNasai(exampleRequest, grammaFormCache));

		// eba
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_EBA, makeEba(exampleRequest, grammaFormCache));

		// noni
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_NONI, makeNoni(exampleRequest, grammaFormCache));

		// te mo, pozytywny
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TE_MO,
				makePositiveTeMoExample(exampleRequest, grammaFormCache));

		// te mo, negatywny
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TE_MO_NEGATIVE,
				makeNegativeTeMoExample(exampleRequest, grammaFormCache));

		// koto ni suru
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_KOTO_NI_SURU,
				makeKotoNiSuruExample(exampleRequest, grammaFormCache));

		// koto ni shite iru
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_KOTO_NI_SHITE_IRU,
				makeKotoNiShiteIruExample(exampleRequest, grammaFormCache));

		// made
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_MADE,
				makeMadeExample(exampleRequest, grammaFormCache));

		// kata
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_KATA,
				makeKataExample(exampleRequest, grammaFormCache));

		// te kudasaru
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TE_KUDASARU,
				makeTeKudasaru(exampleRequest, grammaFormCache));

		// te goran nasai
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TE_GORAN_NASAI,
				makeTeGoranNasai(exampleRequest, grammaFormCache));

		// te mo kamawanai
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_TE_MO_KAMAWANAI,
				makeTeMoKamawanai(exampleRequest, grammaFormCache));

		// nakute mo kamawanai
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_NAKUTE_MO_KAMAWANAI,
				makeNakuteMoKamawanai(exampleRequest, grammaFormCache));

		// nakereba naranai
		// nakute wa naranai
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_NAKEREBA_NARANAI_NAKUTE_WA_NARANAI,
				makeNakerebaNaranaiNakuteWaNaranai(exampleRequest, grammaFormCache));

		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_NAKEREBA_NARANAI_NAKUTE_WA_NARANAI_INFORMAL,
				makeNakerebaNaranaiNakuteWaNaranaiInformal(exampleRequest, grammaFormCache));

		// neba naranai
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_NEBA_NARANAI_NAKUTE_WA_NARANAI,
				makeNebaNaranaiNakuteWaNaranai(exampleRequest, grammaFormCache));
		
		// ka mo shirenai
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_KA_MO_SHIRENAI,
				makeKaMoShirenai(exampleRequest, grammaFormCache));
		
		// mai
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_MAI,
				makeMai(exampleRequest, grammaFormCache));
		
		// alternatywy dla -nai
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_NAI_ALTERNATIVE,
				makeNaiAlternative(exampleRequest, grammaFormCache));		

		// nai de
		GrammaExampleHelper.addExample(result, ExampleGroupType.VERB_NAI_DE,
				makeNaiDe(exampleRequest, result, grammaFormCache));
		
		return result;
	}

	private static List<ExampleResult> makeStemNiIkuExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String[][] templates = {
				{ "[miejsce] [に/へ] %sに行く", "[miejsce] [に/へ] %sにいく", "[miejsce] [に/へ] %s ni iku" },
				{ "[miejsce] [に/へ] %sに来る", "[miejsce] [に/へ] %sにくる", "[miejsce] [に/へ] %s ni kuru" },
				{ "[miejsce] [に/へ] %sに帰る", "[miejsce] [に/へ] %sにかえる", "[miejsce] [に/へ] %s ni kaeru" } };

		GrammaFormConjugateResult stemForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_STEM);

		ExampleResult exampleResult = GrammaExampleHelper.makeSimpleTemplateExample(stemForm, templates[0][0],
				templates[0][1], templates[0][2], false);

		ExampleResult alternative1 = GrammaExampleHelper.makeSimpleTemplateExample(stemForm, templates[1][0],
				templates[1][1], templates[1][2], false);

		ExampleResult alternative2 = GrammaExampleHelper.makeSimpleTemplateExample(stemForm, templates[2][0],
				templates[2][1], templates[2][2], false);
		
		List<ExampleResult> result = new ArrayList<>();
		
		result.add(exampleResult);
		result.add(alternative1);
		result.add(alternative2);

		return result;
	}

	private static List<ExampleResult> makeTeIruExample(ExampleRequest exampleRequest, Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		String[][] templates = new String[][] { 
			{ "%sいます",  "%sいます",  "%s imasu",  "Forma formalna, twierdzenie czasu teraźniejszego"},
			{ "%sいません ",  "%sいません",  "%s imasen",  "Forma formalna, przeczenie czasu teraźniejszego"},
			{ "%sいました ",  "%sいました",  "%s imashita",  "Forma formalna, twierdzenie czasu przeszłego"},
			{ "%sいませんでした",  "%sいませんでした",  "%s imasen deshita",  "Forma formalna, przeczenie czasu przeszłego"},
			
			{ "%sいる",  "%sいる",  "%s iru",  "Forma nieformalna, twierdzenie czasu teraźniejszego"},
			{ "%sいない ",  "%sいない ",  "%s inai",  "Forma nieformalna, przeczenie czasu teraźniejszego"},
			{ "%sいた",  "%sいた",  "%s ita",  "Forma nieformalna, twierdzenie czasu przeszłego"},
			{ "%sいなかった",  "%sいなかった",  "%s inakatta",  "Forma nieformalna, przeczenie czasu przeszłego"},
			
			{ "%sる",  "%sる",  "%sru",  "Forma potoczna, twierdzenie czasu teraźniejszego"},
			{ "%sん",  "%sん",  "%sn",  "Forma potoczna, twierdzenie czasu teraźniejszego"},
			{ "%sない ",  "%sない ",  "%snai",  "Forma potoczna, przeczenie czasu teraźniejszego"},
			{ "%sた",  "%sた",  "%sta",  "Forma potoczna, twierdzenie czasu przeszłego"},
			{ "%sなかった",  "%sなかった",  "%snakatta",  "Forma potoczna, przeczenie czasu przeszłego"},
		};
		
		GrammaFormConjugateResult teForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_TE);
		
		List<ExampleResult> result = new ArrayList<>();

		for (int idx = 0; idx < templates.length; ++idx) {

			if (idx == 0) {
				ExampleResult currentExampleResult = GrammaExampleHelper.makeSimpleTemplateExample(teForm,
						templates[idx][0], templates[idx][1], templates[idx][2], true);
				
				currentExampleResult.setInfo(templates[idx][3]);
				
				result.add(currentExampleResult);
			} else {
				ExampleResult alternativeExampleResult = GrammaExampleHelper.makeSimpleTemplateExample(teForm,
						templates[idx][0], templates[idx][1], templates[idx][2], true);

				alternativeExampleResult.setInfo(templates[idx][3]);				
				result.add(alternativeExampleResult);
			}
		}
		
		return result;
	}

	private static List<ExampleResult> makeTeKudasaiExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji = "%sください";
		final String templateKana = "%sください";
		final String templateRomaji = "%s kudasai";

		GrammaFormConjugateResult teForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_TE);

		return Arrays.asList(GrammaExampleHelper.makeSimpleTemplateExample(teForm, templateKanji, templateKana, templateRomaji, true));
	}

	private static List<ExampleResult> makeTeKureExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji = "%sくれ";
		final String templateKana = "%sくれ";
		final String templateRomaji = "%s kure";

		GrammaFormConjugateResult teForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_TE);

		return Arrays.asList(GrammaExampleHelper.makeSimpleTemplateExample(teForm, templateKanji, templateKana, templateRomaji, true));
	}

	private static List<ExampleResult> makeTeChoudaiExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji = "%sちょうだい";
		final String templateKana = "%sちょうだい";
		final String templateRomaji = "%s choudai";

		GrammaFormConjugateResult teForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_TE);

		return Arrays.asList(GrammaExampleHelper.makeSimpleTemplateExample(teForm, templateKanji, templateKana, templateRomaji, true));
	}

	private static List<ExampleResult> makeTeMoIiExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji = "%sもいいです";
		final String templateKana = "%sもいいです";
		final String templateRomaji = "%s mo ii desu";

		GrammaFormConjugateResult teForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_TE);

		ExampleResult moIidesu = GrammaExampleHelper.makeSimpleTemplateExample(teForm, templateKanji, templateKana,
				templateRomaji, true);

		List<ExampleResult> result = new ArrayList<>();
		
		result.add(moIidesu);
		result.add(GrammaExampleHelper.makeSimpleTemplateExample(teForm, templateKanji + "か", templateKana
				+ "か", templateRomaji + " ka", true));

		return result;
	}

	private static List<ExampleResult> makeNaiDeKudasai(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji = "%sでください";
		final String templateKana = "%sでください";
		final String templateRomaji = "%sde kudasai";

		GrammaFormConjugateResult informalPresentNegativeForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_INFORMAL_PRESENT_NEGATIVE);

		return Arrays.asList(GrammaExampleHelper.makeSimpleTemplateExample(informalPresentNegativeForm, templateKanji, templateKana,
				templateRomaji, true));
	}

	private static List<ExampleResult> makeMadaTeImasen(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji = "まだ%sいません";
		final String templateKana = "まだ%sいません";
		final String templateRomaji = "mada %s imasen";

		GrammaFormConjugateResult teForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_TE);

		return Arrays.asList(GrammaExampleHelper
				.makeSimpleTemplateExample(teForm, templateKanji, templateKana, templateRomaji, false));
	}

	private static List<ExampleResult> makeTsumoriDesu(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		GrammaFormConjugateResult informalPresentForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_INFORMAL_PRESENT);

		GrammaFormConjugateResult informalPresentNegativeForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_INFORMAL_PRESENT_NEGATIVE);

		final String templateKanji = "%sつもりです";
		final String templateKana = "%sつもりです";
		final String templateRomaji = "%s tsumori desu";

		ExampleResult tsumoriDesu = GrammaExampleHelper.makeSimpleTemplateExample(informalPresentForm, templateKanji,
				templateKana, templateRomaji, true);

		ExampleResult naiTsumoriDesu = GrammaExampleHelper.makeSimpleTemplateExample(informalPresentNegativeForm,
				templateKanji, templateKana, templateRomaji, true);

		List<ExampleResult> result = new ArrayList<>();
		
		result.add(tsumoriDesu);
		result.add(naiTsumoriDesu);
		
		return result;
	}

	private static List<ExampleResult> makeKotoGaAru(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		GrammaFormConjugateResult informalPastForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_INFORMAL_PAST);

		final String templateKanji = "%sことがある";
		final String templateKana = "%sことがある";
		final String templateRomaji = "%s koto ga aru";

		ExampleResult kotoGaAru = GrammaExampleHelper.makeSimpleTemplateExample(informalPastForm, templateKanji,
				templateKana, templateRomaji, true);

		ExampleResult kotoGaAruKa = GrammaExampleHelper.makeSimpleTemplateExample(informalPastForm,
				templateKanji + "か", templateKana + "か", templateRomaji + " ka", true);

		List<ExampleResult> result = new ArrayList<>();
		
		result.add(kotoGaAru);
		result.add(kotoGaAruKa);

		return result;
	}

	private static List<ExampleResult> makeTeHaIkemasenExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji = "%sはいけません";
		final String templateKana = "%sはいけません";
		final String templateRomaji = "%s wa ikemasen";

		GrammaFormConjugateResult teForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_TE);

		ExampleResult moIidesu = GrammaExampleHelper.makeSimpleTemplateExample(teForm, templateKanji, templateKana,
				templateRomaji, true);

		return Arrays.asList(moIidesu);
	}

	private static List<ExampleResult> makeTaiExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		GrammaFormConjugateResult stemForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_STEM);

		String prefixKana = stemForm.getPrefixKana();
		String prefixRomaji = stemForm.getPrefixRomaji();

		if (prefixKana != null && prefixKana.equals("を") == true) {
			prefixKana = "が";
			prefixRomaji = "ga";
		}

		String kanji = stemForm.getKanji();

		if (kanji != null) {
			kanji = kanji.replaceAll("を", "が");
		}

		String kana = stemForm.getKana();
		kana = kana.replaceAll("を", "が");		

		String romaji = stemForm.getRomaji();
		romaji = romaji.replaceAll(" o ", " ga ");
		
		final String templateKanji = "%sたい";
		final String templateKana = "%sたい";
		final String templateRomaji = "%stai";

		ExampleResult taiExample = GrammaExampleHelper.makeSimpleTemplateExample(prefixKana, kanji, kana, prefixRomaji, romaji,
				templateKanji, templateKana, templateRomaji, true);
		
		taiExample.setInfo("Odmiana, jak przy i-przymiotnikach");

		//
		
		final String template2Kanji = "%sたいです";
		final String template2Kana = "%sたいです";
		final String template2Romaji = "%stai desu";

		ExampleResult tai2Example = GrammaExampleHelper.makeSimpleTemplateExample(prefixKana, kanji, kana, prefixRomaji, romaji,
				template2Kanji, template2Kana, template2Romaji, true);

		List<ExampleResult> result = new ArrayList<>();
		
		result.add(taiExample);
		result.add(tai2Example);
				
		return result;
	}

	private static List<ExampleResult> makeTagaruExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		GrammaFormConjugateResult stemForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_STEM);

		final String tagaruTemplateKanji = "%sたがる";
		final String tagaruTemplateKana = "%sたがる";
		final String tagaruTemplateRomaji = "%stagaru";
		
		ExampleResult tagaruExample = GrammaExampleHelper.makeSimpleTemplateExample(stemForm, tagaruTemplateKanji, tagaruTemplateKana, tagaruTemplateRomaji,
				true); 
		
		tagaruExample.setInfo("Odmiana, jak przy u-czasownikach");
		
		//
		
		final String tagatteIruTemplateKanji = "%sたがっている";
		final String tagatteIruTemplateKana = "%sたがっている";
		final String tagatteIruTemplateRomaji = "%stagatte iru";

		ExampleResult tagatteExample =  GrammaExampleHelper.makeSimpleTemplateExample(stemForm, tagatteIruTemplateKanji, tagatteIruTemplateKana, tagatteIruTemplateRomaji,
				true);
		
		tagatteExample.setInfo("Forma te + iru");
		
		List<ExampleResult> result = new ArrayList<>();
		
		result.add(tagaruExample);
		result.add(tagatteExample);
				
		return result;
	}

	private static List<ExampleResult> makeNDesuExample(ExampleRequest exampleRequest) {

		final String templateKanji = "%sんです";
		final String templateKana = "%sんです";
		final String templateRomaji = "%sn desu";

		return Arrays.asList(GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest, templateKanji, templateKana,
				templateRomaji, true));
	}

	private static List<ExampleResult> makeSugiruExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		GrammaFormConjugateResult stemForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_STEM);

		final String templateKanji = "%sすぎる";
		final String templateKana = "%sすぎる";
		final String templateRomaji = "%s sugiru";

		return Arrays.asList(GrammaExampleHelper.makeSimpleTemplateExample(stemForm, templateKanji, templateKana, templateRomaji,
				true));
	}

	private static List<ExampleResult> makeSukiExample(ExampleRequest exampleRequest) {

		final String templateKanji = "%sのが好き";
		final String templateKana = "%sのがすき";
		final String templateRomaji = "%s no ga suki";

		return Arrays.asList(GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest, templateKanji, templateKana,
				templateRomaji, true));
	}

	private static List<ExampleResult> makeKiraiExample(ExampleRequest exampleRequest) {

		final String templateKanji = "%sのがきらい";
		final String templateKana = "%sのがきらい";
		final String templateRomaji = "%s no ga kirai";

		return Arrays.asList(GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest, templateKanji, templateKana,
				templateRomaji, true));
	}

	private static List<ExampleResult> makeAdviceExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji = "%sほうがいいです";
		final String templateKana = "%sほうがいいです";
		final String templateRomaji = "%s hou ga ii desu";

		GrammaFormConjugateResult informalPastForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_INFORMAL_PAST);
		GrammaFormConjugateResult informalPresentNegativeForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_INFORMAL_PRESENT_NEGATIVE);

		ExampleResult houGaIiDesu = GrammaExampleHelper.makeSimpleTemplateExample(informalPastForm, templateKanji,
				templateKana, templateRomaji, true);
		
		List<ExampleResult> result = new ArrayList<>();
		
		result.add(houGaIiDesu);
		result.add(GrammaExampleHelper.makeSimpleTemplateExample(informalPresentNegativeForm,
				templateKanji, templateKana, templateRomaji, true));

		return result;
	}

	private static List<ExampleResult> makeNakuchaIkenaiExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		String[][] templates = new String[][] { 
			{ "くちゃいけません", "kucha ikemasen", "Forma formalna"},
			{ "くちゃいけない", "kucha ikenai", "Forma nieformalna"},
		};
		
		GrammaFormConjugateResult informalPresentNegativeForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_INFORMAL_PRESENT_NEGATIVE);
		
		List<ExampleResult> result = new ArrayList<>();

		for (int idx = 0; idx < templates.length; ++idx) {

			if (idx == 0) {
				List<ExampleResult> currentExampleResultList = makeNakuchaIkenaiExample(exampleRequest, informalPresentNegativeForm, templates[idx][0], templates[idx][1]);
				
				for (ExampleResult currentExampleResult : currentExampleResultList) {
					currentExampleResult.setInfo(templates[idx][2]);
					
					result.add(currentExampleResult);
				}
				
			} else {
				List<ExampleResult> alternativeExampleResultList = makeNakuchaIkenaiExample(exampleRequest, informalPresentNegativeForm, templates[idx][0], templates[idx][1]);

				for (ExampleResult alternativeExampleResult : alternativeExampleResultList) {
					alternativeExampleResult.setInfo(templates[idx][2]);
					
					result.add(alternativeExampleResult);
				}
			}
		}
		
		return result;
	}
	
	private static List<ExampleResult> makeNakuchaIkenaiExample(ExampleRequest exampleRequest, GrammaFormConjugateResult informalPresentNegativeForm, String postfixKana, String postfixRomaji) {
		
		String kanji = informalPresentNegativeForm.getKanji();
		String kana = informalPresentNegativeForm.getKana();
		String romaji = informalPresentNegativeForm.getRomaji();

		ExampleResult result = new ExampleResult();

		result.setPrefixKana(exampleRequest.getPrefixKana());
		result.setPrefixRomaji(exampleRequest.getPrefixRomaji());

		if (kanji != null) {
			result.setKanji(removeLastChar(kanji) + postfixKana);
		}
		
		result.setKana(removeLastChar(kana) + postfixKana);
		result.setRomaji(removeLastChar(romaji) + postfixRomaji);

		return Arrays.asList(result);
	}

	private static String removeLastChar(String text) {
		return text.substring(0, text.length() - 1);
	}

	private static String removeLast2Chars(String text) {
		return text.substring(0, text.length() - 2);
	}

	private static String removeLast3Chars(String text) {
		return text.substring(0, text.length() - 3);
	}

	/*
	private static ExampleResult makeDeshouExample(ExampleRequest exampleRequest) {

		final String templateKanji = "%sでしょう";
		final String templateKana = "%sでしょう";
		final String templateRomaji = "%s deshou";

		return GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest, templateKanji, templateKana,
				templateRomaji, true);
	}
	*/

	private static List<ExampleResult> makeTeMiruExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji = "%sみる";
		final String templateKana = "%sみる";
		final String templateRomaji = "%s miru";

		GrammaFormConjugateResult teForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_TE);

		ExampleResult teMiru = GrammaExampleHelper.makeSimpleTemplateExample(teForm, templateKanji, templateKana,
				templateRomaji, true);

		return Arrays.asList(teMiru);
	}

	private static List<ExampleResult> makeYouToSuruExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji = "%sとする";
		final String templateKana = "%sとする";
		final String templateRomaji = "%s to suru";

		GrammaFormConjugateResult volitionalForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_VOLITIONAL);

		if (volitionalForm == null) {
			return null;
		}
		
		ExampleResult toSuru = GrammaExampleHelper.makeSimpleTemplateExample(volitionalForm, templateKanji, templateKana,
				templateRomaji, true);

		return Arrays.asList(toSuru);
	}

	private static List<ExampleResult> makeKamoshiRemasenExample(ExampleRequest exampleRequest) {

		final String templateKanji = "%sかもしれません";
		final String templateKana = "%sかもしれません";
		final String templateRomaji = "%s kamoshi remasen";

		return Arrays.asList(GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest, templateKanji, templateKana,
				templateRomaji, true));
	}

	private static List<ExampleResult> makeTaraExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		List<ExampleResult> result = new ArrayList<>();
		
		GrammaFormConjugateResult informalPastForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_INFORMAL_PAST);

		final String templateKanji1 = "%sら、...";
		final String templateKana1 = "%sら、...";
		final String templateRomaji1 = "%sra, ...";

		ExampleResult exampleResult = GrammaExampleHelper.makeSimpleTemplateExample(informalPastForm, templateKanji1,
				templateKana1, templateRomaji1, true);

		exampleResult.setInfo("twierdzenie");
		
		//
		
		GrammaFormConjugateResult informalPresentNegativeForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_INFORMAL_PRESENT_NEGATIVE);

		final String templateKanji2 = "%sかったら、...";
		final String templateKana2 = "%sかったら、...";
		final String templateRomaji2 = "%skattara, ...";

		ExampleResult alternativeExample = GrammaExampleHelper.makeSimpleTemplateExampleWithLastCharRemove(
				informalPresentNegativeForm, templateKanji2, templateKana2, templateRomaji2, true);
		
		alternativeExample.setInfo("przeczenie");
		
		result.add(exampleResult);
		result.add(alternativeExample);
		
		// od formy wolitywnej (tai)
		ExampleResult taiExample = makeTaiExample(exampleRequest, grammaFormCache).get(0);
				
		ExampleResult alternativeExample2 = GrammaExampleHelper.makeSimpleTemplateExampleWithLastCharRemove(
				taiExample, templateKanji2, templateKana2, templateRomaji2, true);
		
		alternativeExample2.setInfo("od formy wolitywnej (gdybym chciał)");
		
		result.add(alternativeExample2);
		
		return result;
	}
	
	private static List<ExampleResult> makeTariExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		List<ExampleResult> result = new ArrayList<>();
		
		GrammaFormConjugateResult informalPastForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_INFORMAL_PAST);

		final String templateKanji1 = "%sり、...";
		final String templateKana1 = "%sり、...";
		final String templateRomaji1 = "%sri, ...";

		ExampleResult exampleResult = GrammaExampleHelper.makeSimpleTemplateExample(informalPastForm, templateKanji1,
				templateKana1, templateRomaji1, true);

		exampleResult.setInfo("twierdzenie");
		
		GrammaFormConjugateResult informalPresentNegativeForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_INFORMAL_PRESENT_NEGATIVE);

		final String templateKanji2 = "%sかったり、...";
		final String templateKana2 = "%sかったり、...";
		final String templateRomaji2 = "%skattari, ...";

		ExampleResult alternativeExample = GrammaExampleHelper.makeSimpleTemplateExampleWithLastCharRemove(
				informalPresentNegativeForm, templateKanji2, templateKana2, templateRomaji2, true);
		
		alternativeExample.setInfo("przeczenie");
		
		result.add(exampleResult);
		result.add(alternativeExample);
		
		// od formy wolitywnej (tai)
		ExampleResult taiExample = makeTaiExample(exampleRequest, grammaFormCache).get(0);
		
		ExampleResult alternativeExample2 = GrammaExampleHelper.makeSimpleTemplateExampleWithLastCharRemove(
				taiExample, templateKanji2, templateKana2, templateRomaji2, true);
		
		alternativeExample2.setInfo("od formy wolitywnej");
		
		result.add(alternativeExample2);			

		return result;
	}

	private static List<ExampleResult> makeTarouExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		List<ExampleResult> result = new ArrayList<>();
		
		GrammaFormConjugateResult informalPastForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_INFORMAL_PAST);

		final String templateKanji1 = "%sろう、...";
		final String templateKana1 = "%sろう、...";
		final String templateRomaji1 = "%srou, ...";

		ExampleResult exampleResult = GrammaExampleHelper.makeSimpleTemplateExample(informalPastForm, templateKanji1,
				templateKana1, templateRomaji1, true);

		exampleResult.setInfo("twierdzenie");
		
		GrammaFormConjugateResult informalPresentNegativeForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_INFORMAL_PRESENT_NEGATIVE);

		final String templateKanji2 = "%sかったろう、...";
		final String templateKana2 = "%sかったろう、...";
		final String templateRomaji2 = "%skattarou, ...";

		ExampleResult alternativeExample = GrammaExampleHelper.makeSimpleTemplateExampleWithLastCharRemove(
				informalPresentNegativeForm, templateKanji2, templateKana2, templateRomaji2, true);
		
		alternativeExample.setInfo("przeczenie");
		
		result.add(exampleResult);
		result.add(alternativeExample);
		
		// od formy wolitywnej (tai)
		ExampleResult taiExample = makeTaiExample(exampleRequest, grammaFormCache).get(0);
		
		ExampleResult alternativeExample2 = GrammaExampleHelper.makeSimpleTemplateExampleWithLastCharRemove(
				taiExample, templateKanji2, templateKana2, templateRomaji2, true);
		
		alternativeExample2.setInfo("od formy wolitywnej (chyba chciał)");
		
		result.add(alternativeExample2);
		
		return result;
	}

	private static List<ExampleResult> makeOuToOmou(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		GrammaFormConjugateResult volitionalForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_VOLITIONAL);

		if (volitionalForm == null) {
			return null;
		}

		final String templateKanji = "%sと思う";
		final String templateKana = "%sとおもう";
		final String templateRomaji = "%s to omou";

		return Arrays.asList(GrammaExampleHelper.makeSimpleTemplateExample(volitionalForm, templateKanji, templateKana,
				templateRomaji, true));
	}

	private static List<ExampleResult> makeOuToOmotteIru(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		GrammaFormConjugateResult volitionalForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_VOLITIONAL);

		if (volitionalForm == null) {
			return null;
		}

		final String templateKanji = "%sと思っている";
		final String templateKana = "%sとおもっている";
		final String templateRomaji = "%s to omotte iru";

		return Arrays.asList(GrammaExampleHelper.makeSimpleTemplateExample(volitionalForm, templateKanji, templateKana,
				templateRomaji, true));
	}

	private static List<ExampleResult> makeTaraDouDesuKaExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		GrammaFormConjugateResult informalPastForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_INFORMAL_PAST);

		final String templateKanji = "%sらどうですか";
		final String templateKana = "%sらどうですか";
		final String templateRomaji = "%sra dou desu ka";

		return Arrays.asList(GrammaExampleHelper.makeSimpleTemplateExample(informalPastForm, templateKanji, templateKana,
				templateRomaji, true));
	}

	private static List<ExampleResult> makeTeOkuExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		List<ExampleResult> result = new ArrayList<>();
		
		GrammaFormConjugateResult teForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_TE);
		
		// te oku
		{
			final String templateKanji = "%sおく";
			final String templateKana = "%sおく";
			final String templateRomaji = "%s oku";
	
			result.add(GrammaExampleHelper.makeSimpleTemplateExample(teForm, templateKanji, templateKana, templateRomaji, true));
		}
		
		// toku / ttoku / doku - potocznie
		{
			String kanji = teForm.getKanji();
			String kana = teForm.getKana();
			String romaji = teForm.getRomaji();
			
			if (kanji != null) {
				if (kanji.endsWith("って") == true) {
					kanji = removeLastChar(kanji);
					
					kanji = kanji + "とく";
					
				} else if (kanji.endsWith("て") == true) {
					kanji = removeLastChar(kanji);
					
					kanji = kanji + "とく";					
				
				} else if (kanji.endsWith("で") == true) {
					kanji = removeLastChar(kanji);
					
					kanji = kanji + "どく";					
				
				} else {
					throw new RuntimeException(kanji); // to nigdy nie powinno zdarzyc sie
				}
			}
			
			if (kana.endsWith("って") == true) {
				kana = removeLastChar(kana);
				
				kana = kana + "とく";
				
			} else if (kana.endsWith("て") == true) {
				kana = removeLastChar(kana);
				
				kana = kana + "とく";					
			
			} else if (kana.endsWith("で") == true) {
				kana = removeLastChar(kana);
				
				kana = kana + "どく";					
			
			} else {
				throw new RuntimeException(kana); // to nigdy nie powinno zdarzyc sie
			}
			
			if (romaji.endsWith("tte") == true) {
				romaji = removeLast3Chars(romaji);
				
				romaji = romaji + "ttoku";
				
			} else if (romaji.endsWith("te") == true) {
				romaji = removeLast2Chars(romaji);
				
				romaji = romaji + "toku";					
			
			} else if (romaji.endsWith("de") == true) {
				romaji = removeLast2Chars(romaji);
				
				romaji = romaji + "doku";					
			
			} else {
				throw new RuntimeException(romaji); // to nigdy nie powinno zdarzyc sie
			}
			
			 ExampleResult teOkuCasualExampleResult = GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest.getPrefixKana(), kanji, kana, exampleRequest.getPrefixRomaji(), romaji,
						"%s", "%s", "%s", true);	
			
			 teOkuCasualExampleResult.setInfo("potocznie");
			 
			 result.add(teOkuCasualExampleResult);			
		}
		
		// toku / ttoku / doku - potocznie, rozkaz
		{
			String kanji = teForm.getKanji();
			String kana = teForm.getKana();
			String romaji = teForm.getRomaji();
			
			if (kanji != null) {
				if (kanji.endsWith("って") == true) {
					kanji = removeLastChar(kanji);
					
					kanji = kanji + "とけ";
					
				} else if (kanji.endsWith("て") == true) {
					kanji = removeLastChar(kanji);
					
					kanji = kanji + "とけ";					
				
				} else if (kanji.endsWith("で") == true) {
					kanji = removeLastChar(kanji);
					
					kanji = kanji + "どけ";					
				
				} else {
					throw new RuntimeException(kanji); // to nigdy nie powinno zdarzyc sie
				}
			}
			
			if (kana.endsWith("って") == true) {
				kana = removeLastChar(kana);
				
				kana = kana + "とけ";
				
			} else if (kana.endsWith("て") == true) {
				kana = removeLastChar(kana);
				
				kana = kana + "とけ";					
			
			} else if (kana.endsWith("で") == true) {
				kana = removeLastChar(kana);
				
				kana = kana + "どけ";					
			
			} else {
				throw new RuntimeException(kana); // to nigdy nie powinno zdarzyc sie
			}
			
			if (romaji.endsWith("tte") == true) {
				romaji = removeLast3Chars(romaji);
				
				romaji = romaji + "ttoke";
				
			} else if (romaji.endsWith("te") == true) {
				romaji = removeLast2Chars(romaji);
				
				romaji = romaji + "toke";					
			
			} else if (romaji.endsWith("de") == true) {
				romaji = removeLast2Chars(romaji);
				
				romaji = romaji + "doke";					
			
			} else {
				throw new RuntimeException(romaji); // to nigdy nie powinno zdarzyc sie
			}
			
			 ExampleResult teOkuCasualOrderExampleResult = GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest.getPrefixKana(), kanji, kana, exampleRequest.getPrefixRomaji(), romaji,
						"%s", "%s", "%s", true);	
			
			 teOkuCasualOrderExampleResult.setInfo("potocznie, rozkaz");
			 
			 result.add(teOkuCasualOrderExampleResult);			
		}
		
		return result;
	}

	private static List<ExampleResult> makeTeAgeruExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji = "私 [は/が] [odbiorca] に%sあげる";
		final String templateKana = "わたし [は/が] [odbiorca] に%sあげる";
		final String templateRomaji = "watashi [wa/ga] [odbiorca] ni %s ageru";

		GrammaFormConjugateResult teForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_TE);

		return Arrays.asList(GrammaExampleHelper
				.makeSimpleTemplateExample(teForm, templateKanji, templateKana, templateRomaji, false));
	}

	private static List<ExampleResult> makeTeKureruExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji = "[dający] [は/が] %sくれる";
		final String templateKana = "[dający] [は/が] %sくれる";
		final String templateRomaji = "[dający] [wa/ga] %s kureru";

		GrammaFormConjugateResult teForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_TE);

		return Arrays.asList(GrammaExampleHelper
				.makeSimpleTemplateExample(teForm, templateKanji, templateKana, templateRomaji, false));
	}

	private static List<ExampleResult> makeTeMorauExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji = "[odbiorca] [は/が] [dający] [に/から] %s貰う";
		final String templateKana = "[odbiorca] [は/が] [dający] [に/から] %sもらう";
		final String templateRomaji = "[odbiorca] [wa/ga] [dający] [ni/kara] %s morau";

		GrammaFormConjugateResult teForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_TE);

		return Arrays.asList(GrammaExampleHelper
				.makeSimpleTemplateExample(teForm, templateKanji, templateKana, templateRomaji, false));
	}

	private static List<ExampleResult> makeRequest(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		String[][] templates = new String[][] { { "%sいただけませんか", "%sいただけませんか", "%s itadakemasen ka" },
				{ "%sくれませんか", "%sくれませんか", "%s kuremasen ka" }, { "%sくれない", "%sくれない", "%s kurenai" } };

		GrammaFormConjugateResult teForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_TE);

		List<ExampleResult> result = new ArrayList<>();

		for (int idx = 0; idx < templates.length; ++idx) {

			if (idx == 0) {
				result.add(GrammaExampleHelper.makeSimpleTemplateExample(teForm,
						templates[idx][0], templates[idx][1], templates[idx][2], true));
			} else {
				ExampleResult alternativeExampleResult = GrammaExampleHelper.makeSimpleTemplateExample(teForm,
						templates[idx][0], templates[idx][1], templates[idx][2], true);

				result.add(alternativeExampleResult);
			}
		}

		return result;
	}

	private static List<ExampleResult> makeToIIToOthers(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji = "%sといいですね";
		final String templateKana = "%sといいですね";
		final String templateRomaji = "%s to ii desu ne";

		ExampleResult exampleResult = GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest, templateKanji,
				templateKana, templateRomaji, true);

		GrammaFormConjugateResult informalPresentNegativeForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_INFORMAL_PRESENT_NEGATIVE);

		List<ExampleResult> result = new ArrayList<>();
		
		result.add(exampleResult);
		result.add(GrammaExampleHelper.makeSimpleTemplateExample(informalPresentNegativeForm,
				templateKanji, templateKana, templateRomaji, true));

		return result;
	}

	private static List<ExampleResult> makeToIIToMe(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		List<ExampleResult> result = new ArrayList<>();
		
		final String templateKanji1 = "%sといいんですが";
		final String templateKana1 = "%sといいんですが";
		final String templateRomaji1 = "%s to ii n desu ga";

		final String templateKanji2 = "%sといいんですけど";
		final String templateKana2 = "%sといいんですけど";
		final String templateRomaji2 = "%s to ii n desu kedo";

		ExampleResult exampleResult1 = GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest, templateKanji1,
				templateKana1, templateRomaji1, true);
		ExampleResult exampleResult2 = GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest, templateKanji2,
				templateKana2, templateRomaji2, true);
		
		result.add(exampleResult1);
		result.add(exampleResult2);

		GrammaFormConjugateResult informalPresentNegativeForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_INFORMAL_PRESENT_NEGATIVE);

		result.add(GrammaExampleHelper.makeSimpleTemplateExample(informalPresentNegativeForm,
				templateKanji1, templateKana1, templateRomaji1, true));
		result.add(GrammaExampleHelper.makeSimpleTemplateExample(informalPresentNegativeForm, templateKanji2,
						templateKana2, templateRomaji2, true));

		return result;
	}

	private static List<ExampleResult> makeToki(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji = "%s時、...";
		final String templateKana = "%sとき、...";
		final String templateRomaji = "%s toki, ...";

		ExampleResult exampleResult = GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest, templateKanji,
				templateKana, templateRomaji, true);

		GrammaFormConjugateResult informalPastForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_INFORMAL_PAST);

		List<ExampleResult> result = new ArrayList<>();
		
		result.add(exampleResult);
		result.add(GrammaExampleHelper.makeSimpleTemplateExample(informalPastForm, templateKanji,
				templateKana, templateRomaji, true));

		return result;
	}

	private static List<ExampleResult> makeTeArigatou(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		String[][] templates = new String[][] {
				{ "%sくださって、ありがとうございました", "%sくださって、ありがとうございました", "%s kudasatte, arigatou gozaimashita" },
				{ "%sくれて、ありがとう", "%sくれて、ありがとう", "%s kurete, arigatou" }, { "%s、ありがとう", "%s、ありがとう", "%s, arigatou" } };

		GrammaFormConjugateResult teForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_TE);

		List<ExampleResult> result = new ArrayList<>();

		for (int idx = 0; idx < templates.length; ++idx) {

			if (idx == 0) {
				result.add(GrammaExampleHelper.makeSimpleTemplateExample(teForm,
						templates[idx][0], templates[idx][1], templates[idx][2], true));
			} else {
				ExampleResult alternativeExampleResult = GrammaExampleHelper.makeSimpleTemplateExample(teForm,
						templates[idx][0], templates[idx][1], templates[idx][2], true);

				result.add(alternativeExampleResult);
			}
		}

		return result;
	}

	private static List<ExampleResult> makeKuteArigatou(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		String[][] templates = new String[][] {
				{ "%sくださって、ありがとうございました", "%sくださって、ありがとうございました", "%s kudasatte, arigatou gozaimashita" },
				{ "%sくてくれて、ありがとう", "%sくてくれて、ありがとう", "%skute kurete, arigatou" }, // tutaj mogla byc uzyta negatywna forma te, ale wynik jest ten sam
				{ "%sくて、ありがとう", "%sくて、ありがとう", "%skute, arigatou" } }; // tutaj mogla byc uzyta negatywna forma te, ale wynik jest ten sam

		GrammaFormConjugateResult informalPresentNegativeForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_INFORMAL_PRESENT_NEGATIVE);

		List<ExampleResult> result = new ArrayList<>();
		
		for (int idx = 0; idx < templates.length; ++idx) {

			if (idx == 0) {
				result.add(GrammaExampleHelper
						.makeSimpleTemplateExampleWithLastCharRemove(informalPresentNegativeForm, templates[idx][0],
								templates[idx][1], templates[idx][2], true));
			} else {
				ExampleResult alternativeExampleResult = GrammaExampleHelper
						.makeSimpleTemplateExampleWithLastCharRemove(informalPresentNegativeForm, templates[idx][0],
								templates[idx][1], templates[idx][2], true);

				result.add(alternativeExampleResult);
			}
		}

		return result;
	}

	private static List<ExampleResult> makeTeSumimasen(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		String[][] templates = new String[][] { { "%s、すみませんでした", "%s、すみませんでした", "%s, sumimasen deshita" },
				{ "%s、すみません", "%s、すみません", "%s, sumimasen" }, { "%s、ごめん", "%s、ごめん", "%s, gomen" } };

		GrammaFormConjugateResult teForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_TE);

		List<ExampleResult> result = new ArrayList<>();

		for (int idx = 0; idx < templates.length; ++idx) {

			if (idx == 0) {
				result.add(GrammaExampleHelper.makeSimpleTemplateExample(teForm,
						templates[idx][0], templates[idx][1], templates[idx][2], true));
			} else {
				ExampleResult alternativeExampleResult = GrammaExampleHelper.makeSimpleTemplateExample(teForm,
						templates[idx][0], templates[idx][1], templates[idx][2], true);

				result.add(alternativeExampleResult);
			}
		}

		return result;
	}

	private static List<ExampleResult> makeKuteSumimasen(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		String[][] templates = new String[][] { { "%s、すみませんでした", "%s、すみませんでした", "%s, sumimasen deshita" },
				{ "%s、すみません", "%s、すみません", "%s, sumimasen" }, { "%s、ごめん", "%s、ごめん", "%s, gomen" } };

		GrammaFormConjugateResult informalPresentNegativeForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_TE_NEGATIVE);

		List<ExampleResult> result = new ArrayList<>();

		for (int idx = 0; idx < templates.length; ++idx) {

			if (idx == 0) {
				result.add(GrammaExampleHelper
						.makeSimpleTemplateExample(informalPresentNegativeForm, templates[idx][0],
								templates[idx][1], templates[idx][2], true));
			} else {
				ExampleResult alternativeExampleResult = GrammaExampleHelper
						.makeSimpleTemplateExample(informalPresentNegativeForm, templates[idx][0],
								templates[idx][1], templates[idx][2], true);

				result.add(alternativeExampleResult);
			}
		}

		return result;
	}

	private static List<ExampleResult> makeSouDesuHear(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji = "%sそうです";
		final String templateKana = "%sそうです";
		final String templateRomaji = "%s sou desu";

		ExampleResult exampleResult = GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest, templateKanji,
				templateKana, templateRomaji, true);

		GrammaFormConjugateResult informalPastForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_INFORMAL_PAST);

		List<ExampleResult> result = new ArrayList<>();
		
		result.add(exampleResult);
		result.add(GrammaExampleHelper.makeSimpleTemplateExample(informalPastForm, templateKanji,
				templateKana, templateRomaji, true));

		return result;
	}
	
	private static List<ExampleResult> makeSouLooksLikeExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		GrammaFormConjugateResult stemForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_STEM);

		// twierdzenie
		final String templatePositiveKanji = "%sそうです";
		final String templatePositiveKana = "%sそうです";
		final String templatePositiveRomaji = "%ssou desu";

		ExampleResult positiveExample = GrammaExampleHelper.makeSimpleTemplateExample(stemForm, templatePositiveKanji, templatePositiveKana, templatePositiveRomaji,
				true);
		
		positiveExample.setInfo("Twierdzenie, zachowuje się, jak na-przymiotnik");
		
		// przeczenie
		GrammaFormConjugateResult informalPresentNegativeForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_INFORMAL_PRESENT_NEGATIVE);
		
		final String templateNegativeKanji = "%sさそうです";
		final String templateNegativeKana = "%sさそうです";
		final String templateNegativeRomaji = "%ssasou desu";
		
		ExampleResult negativeExample = GrammaExampleHelper.makeSimpleTemplateExampleWithLastCharRemove(informalPresentNegativeForm, 
				templateNegativeKanji, templateNegativeKana, templateNegativeRomaji, true);

		negativeExample.setInfo("Przeczenie, zachowuje się, jak na-przymiotnik");
		
		List<ExampleResult> result = new ArrayList<>();
		
		result.add(positiveExample);
		result.add(negativeExample);
				
		return result;
	}

	private static List<ExampleResult> makeTte(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji = "%sって";
		final String templateKana = "%sって";
		final String templateRomaji = "%stte";

		ExampleResult exampleResult = GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest, templateKanji,
				templateKana, templateRomaji, true);

		GrammaFormConjugateResult informalPastForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_INFORMAL_PAST);

		List<ExampleResult> result = new ArrayList<>();
		
		result.add(exampleResult);
		result.add(GrammaExampleHelper.makeSimpleTemplateExample(informalPastForm, templateKanji,
				templateKana, templateRomaji, true));

		return result;
	}

	private static List<ExampleResult> makeNakuteMoIiDesu(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		GrammaFormConjugateResult informalPresentNegativeForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_TE_NEGATIVE);

		final String templateKanji2 = "%sもいいです";
		final String templateKana2 = "%sもいいです";
		final String templateRomaji2 = "%s mo ii desu";

		return Arrays.asList(GrammaExampleHelper.makeSimpleTemplateExample(informalPresentNegativeForm,
				templateKanji2, templateKana2, templateRomaji2, true));
	}

	private static List<ExampleResult> makeMitaiDesuExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		List<ExampleResult> result = new ArrayList<>();
		
		final String templateKanji1 = "%sみたいです";
		final String templateKana1 = "%sみたいです";
		final String templateRomaji1 = "%s mitai desu";

		final String templateKanji2 = "%sみたいな";
		final String templateKana2 = "%sみたいな";
		final String templateRomaji2 = "%s mitai na";

		final String templateKanji3 = "... みたいに%s";
		final String templateKana3 = "... みたいに%s";
		final String templateRomaji3 = "... mitai ni %s";

		ExampleResult exampleResult = GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest, templateKanji1,
				templateKana1, templateRomaji1, true);
		
		result.add(exampleResult);

		ExampleResult alternative2 = GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest, templateKanji2,
				templateKana2, templateRomaji2, true);
		alternative2.setInfo("Zachowuje się, jak na-przymiotnik");
		result.add(alternative2);

		ExampleResult alternative3 = GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest, templateKanji3,
				templateKana3, templateRomaji3, false);
		result.add(alternative3);

		GrammaFormConjugateResult informalPast = grammaFormCache.get(GrammaFormConjugateResultType.VERB_INFORMAL_PAST);

		ExampleResult alternative4 = GrammaExampleHelper.makeSimpleTemplateExample(informalPast, templateKanji1,
				templateKana1, templateRomaji1, true);
		result.add(alternative4);

		ExampleResult alternative5 = GrammaExampleHelper.makeSimpleTemplateExample(informalPast, templateKanji2,
				templateKana2, templateRomaji2, true);
		alternative5.setInfo("Zachowuje się, jak na-przymiotnik");
		result.add(alternative5);

		ExampleResult alternative6 = GrammaExampleHelper.makeSimpleTemplateExample(informalPast, templateKanji3,
				templateKana3, templateRomaji3, false);
		result.add(alternative6);

		return result;
	}

	private static List<ExampleResult> makeMaeNi(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji = "%s前に, ...";
		final String templateKana = "%sまえに, ...";
		final String templateRomaji = "%s mae ni, ...";

		return Arrays.asList(GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest, templateKanji, templateKana,
				templateRomaji, true));
	}

	private static List<ExampleResult> makeTeKara(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji = "%sから, ...";
		final String templateKana = "%sから, ...";
		final String templateRomaji = "%s kara, ...";

		GrammaFormConjugateResult verbTe = grammaFormCache.get(GrammaFormConjugateResultType.VERB_TE);

		return Arrays.asList(GrammaExampleHelper.makeSimpleTemplateExample(verbTe, templateKanji, templateKana, templateRomaji, true));
	}

	private static List<ExampleResult> makeTeShimau(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		List<ExampleResult> result = new ArrayList<>();
		
		GrammaFormConjugateResult verbTe = grammaFormCache.get(GrammaFormConjugateResultType.VERB_TE);

		{
			final String templateKanji = "%sしまう";
			final String templateKana = "%sしまう";
			final String templateRomaji = "%s shimau";

			ExampleResult exampleResult = GrammaExampleHelper.makeSimpleTemplateExample(verbTe, templateKanji,
					templateKana, templateRomaji, true);
			
			exampleResult.setInfo("Forma teraźniejsza, prosta");
			
			result.add(exampleResult);
		}
		
		{
			final String templateKanji = "%sしまいます";
			final String templateKana = "%sしまいます ";
			final String templateRomaji = "%s shimaimasu";

			ExampleResult exampleResult = GrammaExampleHelper.makeSimpleTemplateExample(verbTe, templateKanji,
					templateKana, templateRomaji, true);
			
			exampleResult.setInfo("Forma teraźniejsza, formalna");
			
			result.add(exampleResult);
		}
		
		{
			final String templateKanji = "%sしまった";
			final String templateKana = "%sしまった";
			final String templateRomaji = "%s shimatta";

			ExampleResult exampleResult = GrammaExampleHelper.makeSimpleTemplateExample(verbTe, templateKanji,
					templateKana, templateRomaji, true);

			exampleResult.setInfo("Forma przeszła, prosta");
			
			result.add(exampleResult);			
		}
		
		{
			final String templateKanji = "%sしまいました";
			final String templateKana = "%sしまいました";
			final String templateRomaji = "%s shimaimashita";

			ExampleResult exampleResult = GrammaExampleHelper.makeSimpleTemplateExample(verbTe, templateKanji,
					templateKana, templateRomaji, true);
			
			exampleResult.setInfo("Forma przeszła, formalna");

			result.add(exampleResult);
		}
		
		// formy potoczne
		{
			if (verbTe.getKana().endsWith("て") == true) {
				
				{
					final String templateKanji = "%sちゃう";
					final String templateKana = "%sちゃう";
					final String templateRomaji = "%schau";

					ExampleResult exampleResult = GrammaExampleHelper.makeSimpleTemplateExampleWithKanaLastCharAndRomajiTwoCharsRemove(
							verbTe, templateKanji, templateKana, templateRomaji, true);
					
					// lekka poprawa romaji
					fixRomajiForCasualTeChouJauForm(exampleResult, templateRomaji);

					exampleResult.setInfo("Forma teraźniejsza, prosta, potoczna");
					
					result.add(exampleResult);
				}
				
				{
					final String templateKanji = "%sちゃいます";
					final String templateKana = "%sちゃいます";
					final String templateRomaji = "%schaimasu";

					ExampleResult exampleResult = GrammaExampleHelper.makeSimpleTemplateExampleWithKanaLastCharAndRomajiTwoCharsRemove(
							verbTe, templateKanji, templateKana, templateRomaji, true);
					
					// lekka poprawa romaji
					fixRomajiForCasualTeChouJauForm(exampleResult, templateRomaji);
					
					exampleResult.setInfo("Forma teraźniejsza, formalna, potoczna");
					
					result.add(exampleResult);
				}

				{
					final String templateKanji = "%sちゃった";
					final String templateKana = "%sちゃった";
					final String templateRomaji = "%schatta";

					ExampleResult exampleResult = GrammaExampleHelper.makeSimpleTemplateExampleWithKanaLastCharAndRomajiTwoCharsRemove(
							verbTe, templateKanji, templateKana, templateRomaji, true);
					
					// lekka poprawa romaji
					fixRomajiForCasualTeChouJauForm(exampleResult, templateRomaji);

					exampleResult.setInfo("Forma przeszła, prosta, potoczna");
					
					result.add(exampleResult);
				}
				
				{
					final String templateKanji = "%sちゃいました";
					final String templateKana = "%sちゃいました";
					final String templateRomaji = "%schaimashita";

					ExampleResult exampleResult = GrammaExampleHelper.makeSimpleTemplateExampleWithKanaLastCharAndRomajiTwoCharsRemove(
							verbTe, templateKanji, templateKana, templateRomaji, true);
					
					// lekka poprawa romaji
					fixRomajiForCasualTeChouJauForm(exampleResult, templateRomaji);
					
					exampleResult.setInfo("Forma przeszła, formalna, potoczna");
					
					result.add(exampleResult);
				}

			} else if (verbTe.getKana().endsWith("で") == true) {
				
				{
					final String templateKanji2 = "%sじゃう";
					final String templateKana2 = "%sじゃう";
					final String templateRomaji2 = "%sjau";

					ExampleResult exampleResult = GrammaExampleHelper.makeSimpleTemplateExampleWithKanaLastCharAndRomajiTwoCharsRemove(
							verbTe, templateKanji2, templateKana2, templateRomaji2, true);

					exampleResult.setInfo("Forma teraźniejsza, prosta, potoczna");
					
					result.add(exampleResult);
				}
				
				{
					final String templateKanji2 = "%sじゃいます";
					final String templateKana2 = "%sじゃいます";
					final String templateRomaji2 = "%sjaimasu";

					ExampleResult exampleResult = GrammaExampleHelper.makeSimpleTemplateExampleWithKanaLastCharAndRomajiTwoCharsRemove(
							verbTe, templateKanji2, templateKana2, templateRomaji2, true);
					
					exampleResult.setInfo("Forma teraźniejsza, formalna, potoczna");
					
					result.add(exampleResult);
				}

				{
					final String templateKanji2 = "%sじゃった";
					final String templateKana2 = "%sじゃった";
					final String templateRomaji2 = "%sjatta";

					ExampleResult exampleResult = GrammaExampleHelper.makeSimpleTemplateExampleWithKanaLastCharAndRomajiTwoCharsRemove(
							verbTe, templateKanji2, templateKana2, templateRomaji2, true);

					exampleResult.setInfo("Forma przeszła, prosta, potoczna");
					
					result.add(exampleResult);
				}

				{
					final String templateKanji2 = "%sじゃいました";
					final String templateKana2 = "%sじゃいました";
					final String templateRomaji2 = "%sjaimashita";

					ExampleResult exampleResult = GrammaExampleHelper.makeSimpleTemplateExampleWithKanaLastCharAndRomajiTwoCharsRemove(
							verbTe, templateKanji2, templateKana2, templateRomaji2, true);
					
					exampleResult.setInfo("Forma przeszła, formalna, potoczna");
					
					result.add(exampleResult);
				}

			} else {
				throw new RuntimeException("Bad te form for: " + verbTe.getKana());
			}						
		}

		return result;
	}
	
	private static void fixRomajiForCasualTeChouJauForm(ExampleResult exampleResult, String templateRomaji) {
		String exampleResultRomaji = exampleResult.getRomaji();

		String templateRomajiToCheck = String.format(templateRomaji, "t");
		String templateRomajiToChange = String.format(templateRomaji, "c");
		
		String newExampleResultRomaji;
		
		if (exampleResultRomaji.endsWith(templateRomajiToCheck) == true) {
			newExampleResultRomaji = exampleResultRomaji.substring(0,
					exampleResultRomaji.length() - templateRomajiToCheck.length())
					+ templateRomajiToChange;

		} else {
			newExampleResultRomaji = exampleResultRomaji;
		}

		exampleResult.setRomaji(newExampleResultRomaji);
	}

	private static List<ExampleResult> makeTo(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji = "%sと, ...";
		final String templateKana = "%sと, ...";
		final String templateRomaji = "%s to, ...";

		return Arrays.asList(GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest, templateKanji, templateKana,
				templateRomaji, true));
	}

	private static List<ExampleResult> makeNagara(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		GrammaFormConjugateResult stemForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_STEM);

		final String templateKanji = "%sながら, ...";
		final String templateKana = "%sながら, ...";
		final String templateRomaji = "%snagara, ...";

		return Arrays.asList(GrammaExampleHelper.makeSimpleTemplateExample(stemForm, templateKanji, templateKana, templateRomaji,
				true));
	}

	private static List<ExampleResult> makeBaYokatta(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		GrammaFormConjugateResult baForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_BA_AFFIRMATIVE);

		final String templateKanji = "%sよかった";
		final String templateKana = "%sよかった";
		final String templateRomaji = "%s yokatta";

		return Arrays.asList(GrammaExampleHelper.makeSimpleTemplateExample(baForm, templateKanji, templateKana, templateRomaji, true));
	}

	private static List<ExampleResult> makeTeYokatta(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		GrammaFormConjugateResult teForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_TE);

		final String templateKanji = "%sよかった";
		final String templateKana = "%sよかった";
		final String templateRomaji = "%s yokatta";

		return Arrays.asList(GrammaExampleHelper.makeSimpleTemplateExample(teForm, templateKanji, templateKana, templateRomaji, true));
	}

	private static List<ExampleResult> makeNakuteYokatta(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		GrammaFormConjugateResult informalPresentNegativeForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_TE_NEGATIVE);

		final String templateKanji2 = "%sよかった";
		final String templateKana2 = "%sよかった";
		final String templateRomaji2 = "%s yokatta";

		return Arrays.asList(GrammaExampleHelper.makeSimpleTemplateExample(informalPresentNegativeForm,
				templateKanji2, templateKana2, templateRomaji2, true));
	}

	private static List<ExampleResult> makeBaNegativeYokatta(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		GrammaFormConjugateResult stemForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_BA_NEGATIVE);

		final String templateKanji = "%sよかった";
		final String templateKana = "%sよかった";
		final String templateRomaji = "%s yokatta";

		return Arrays.asList(GrammaExampleHelper.makeSimpleTemplateExample(stemForm, templateKanji, templateKana, templateRomaji,
				true));
	}

	private static List<ExampleResult> makeKeigoKudasai(KeigoHelper keigoHelper, ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		// check		
		AttributeList attributeList = exampleRequest.getAttributeList();

		String kanji = exampleRequest.getKanji();

		String kana = exampleRequest.getKana();
		String romaji = exampleRequest.getRomaji();

		if (kana.equals("ある") == true) {
			return null;
		}

		// is keigo high
		boolean isKeigoHigh = false;

		if (attributeList != null && attributeList.contains(AttributeType.VERB_KEIGO_HIGH) == true) {
			isKeigoHigh = true;
		}

		List<DictionaryEntryType> dictionaryEntryTypeList = exampleRequest.getDictionaryEntryTypeList();

		final String templateOKanji = "お%sください";
		final String templateOKana = "お%sください";
		final String templateORomaji = "o%s kudasai";

		if (dictionaryEntryTypeList.contains(DictionaryEntryType.WORD_VERB_IRREGULAR) == true) {

			final String woSuruKana = "をする";
			final String woSuruRomaji = " o suru";

			final String suruKana = "する";
			final String suruRomaji = "suru";

			final String templateGoSuruKanji = "ご%sください";
			final String templateGoSuruKana = "ご%sください";
			final String templateGoSuruRomaji = "go%s kudasai";

			if (kana.endsWith(woSuruKana) == true) {

				if (kanji != null) {

					if (kanji.endsWith(woSuruKana) == true) {
						kanji = kanji.substring(0, kanji.length() - woSuruKana.length());
						
					} else if (kanji.endsWith(suruKana) == true) {
						kanji = kanji.substring(0, kanji.length() - suruKana.length());
						
					} else {
						throw new RuntimeException("Kanji: " + kanji);
					}					
				}

				kana = kana.substring(0, kana.length() - woSuruKana.length());
				
				if (romaji.endsWith(woSuruRomaji) == false) {
					throw new RuntimeException("Romaji: " + kanji);
				}
				
				romaji = romaji.substring(0, romaji.length() - woSuruRomaji.length());

				return Arrays.asList(GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest.getPrefixKana(), kanji, kana,
						exampleRequest.getPrefixRomaji(), romaji, templateGoSuruKanji, templateGoSuruKana,
						templateGoSuruRomaji, false));

			} else if (kana.endsWith(suruKana) == true) {
				
				if (kanji != null && kanji.equals("為る") == true) {
					kanji = null;
				}

				if (kanji != null) {

					if (kanji.endsWith(suruKana) == false) {
						throw new RuntimeException("Kanji: " + kanji);
					}

					kanji = kanji.substring(0, kanji.length() - suruKana.length());
				}
				
				kana = kana.substring(0, kana.length() - suruKana.length());
				
				if (romaji.endsWith(suruRomaji) == false) {
					throw new RuntimeException("Romaji: " + kanji);
				}
				
				romaji = romaji.substring(0, romaji.length() - suruRomaji.length());

				return Arrays.asList(GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest.getPrefixKana(), kanji, kana,
						exampleRequest.getPrefixRomaji(), romaji, templateGoSuruKanji, templateGoSuruKana,
						templateGoSuruRomaji, false));

			} else {
				GrammaFormConjugateResult stemForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_STEM);

				return Arrays.asList(GrammaExampleHelper.makeSimpleTemplateExample(stemForm, templateOKanji, templateOKana,
						templateORomaji, false));
			}

		} else {

			if (isKeigoHigh == true) {

				KeigoEntry keigoEntry = keigoHelper.getKeigoHighEntryFromKeigoWord(exampleRequest.getKanji(), null,
						exampleRequest.getKana(), null);

				if (keigoEntry == null) {
					throw new RuntimeException("Empty keigo entry for: " + exampleRequest.getKanji() + " - "
							+ exampleRequest.getKana());
				}

				return makeKeigoKudasaiForKeigoEntry(exampleRequest, keigoEntry, true);

			} else {

				KeigoEntry keigoEntry = keigoHelper.findKeigoHighEntry(exampleRequest.getDictionaryEntryType(),
						exampleRequest.getKanji(), exampleRequest.getKana(), exampleRequest.getRomaji());

				if (keigoEntry == null) {
					GrammaFormConjugateResult stemForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_STEM);

					return Arrays.asList(GrammaExampleHelper.makeSimpleTemplateExample(stemForm, templateOKanji, templateOKana,
							templateORomaji, false));

				} else {
					return makeKeigoKudasaiForKeigoEntry(exampleRequest, keigoEntry, false);
				}
			}
		}
	}

	private static List<ExampleResult> makeKeigoKudasaiForKeigoEntry(ExampleRequest exampleRequest, KeigoEntry keigoEntry,
			boolean isKeigoHigh) {

		String kanji = null;
		String kana = null;
		String romaji = null;

		if (isKeigoHigh == false) {

			kanji = exampleRequest.getKanji();
			kana = exampleRequest.getKana();
			romaji = exampleRequest.getRomaji();

		} else {

			kanji = keigoEntry.getKeigoKanji(false);
			kana = keigoEntry.getKeigoKana(false);
			romaji = keigoEntry.getKeigoRomaji(false);
		}

		DictionaryEntryType keigoDictionaryEntryType = keigoEntry.getKeigoDictionaryEntryType();

		if (keigoDictionaryEntryType != DictionaryEntryType.WORD_VERB_U) {
			throw new RuntimeException("Keigo dictionary entry type != WORD_VERB_U");
		}

		String keigoKanji = keigoEntry.getKeigoKanji(false);
		String keigoKana = keigoEntry.getKeigoKana(false);
		String keigoRomaji = keigoEntry.getKeigoRomaji(false);

		if (kanji != null) {

			if (isKeigoHigh == false) {

				if (keigoEntry.getKanji() != null && keigoKanji != null) {
					kanji = replaceEndWith(kanji, keigoEntry.getKanji(), "お" + keigoKanji);
				} else {
					kanji = replaceEndWith(kanji, keigoEntry.getKana(), "お" + keigoKana);
				}

			} else {
				kanji = keigoKanji;
			}

			if (kanji.endsWith("る") == true) {
				kanji = kanji.substring(0, kanji.length() - 1) + "り";

			} else if (kanji.endsWith("う") == true) {
				kanji = kanji.substring(0, kanji.length() - 1) + "い";
			}

			if (kanji.startsWith("おお") == true) {
				kanji = kanji.substring(1);
			} else if (kanji.startsWith("おご") == true) {
				kanji = kanji.substring(1);
			}

			kanji += "ください";
		}
		
		if (isKeigoHigh == false) {
			kana = replaceEndWith(kana, keigoEntry.getKana(), "お" + keigoKana);
		} else {
			kana = keigoKana;
		}

		if (kana.endsWith("る") == true) {
			kana = kana.substring(0, kana.length() - 1) + "り";

		} else if (kana.endsWith("う") == true) {
			kana = kana.substring(0, kana.length() - 1) + "い";
		}

		if (kana.startsWith("おお") == true) {
			kana = kana.substring(1);
		} else if (kana.startsWith("おご") == true) {
			kana = kana.substring(1);
		}

		kana += "ください";
		
		if (isKeigoHigh == false) {
			romaji = replaceEndWith(romaji, keigoEntry.getRomaji(), (isKeigoHigh == false ? "o" : "")
					+ keigoRomaji);
		} else {
			romaji = keigoRomaji;
		}

		if (romaji.endsWith("ru") == true) {
			romaji = romaji.substring(0, romaji.length() - 2) + "ri";

		} else if (romaji.endsWith("u") == true) {
			romaji = romaji.substring(0, romaji.length() - 1) + "i";
		}

		if (romaji.startsWith("oo") == true) {
			romaji = romaji.substring(1);
		} else if (romaji.startsWith("ogo") == true) {
			romaji = romaji.substring(1);
		}

		romaji += " kudasai";

		return Arrays.asList(GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest.getPrefixKana(), kanji, kana,
				exampleRequest.getPrefixRomaji(), romaji, "%s", "%s", "%s", false));
	}

	private static String replaceEndWith(String word, String wordEndWithToReplace, String replacement) {
		return word.substring(0, word.length() - wordEndWithToReplace.length()) + replacement;
	}

	private static List<ExampleResult> makeHazuDesu(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji1 = "%sはずです";
		final String templateKana1 = "%sはずです";
		final String templateRomaji1 = "%s hazu desu";

		ExampleResult exampleResult1 = GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest, templateKanji1,
				templateKana1, templateRomaji1, true);

		final String templateKanji2 = "%sはずでした";
		final String templateKana2 = "%sはずでした";
		final String templateRomaji2 = "%s hazu deshita";

		ExampleResult alternative1 = GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest, templateKanji2,
				templateKana2, templateRomaji2, true);

		List<ExampleResult> result = new ArrayList<>();
		
		result.add(exampleResult1);
		result.add(alternative1);
		
		return result;
	}

	private static List<ExampleResult> makeNaiDe(ExampleRequest exampleRequest,
			List<ExampleGroupTypeElements> exampleGroupTypeElementsList, // aktualne przyklady (potrzebne do -zu ni)
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		List<ExampleResult> result = new ArrayList<>();
		
		final String templateKanji = "%sで、...";
		final String templateKana = "%sで、...";
		final String templateRomaji = "%sde, ...";

		GrammaFormConjugateResult informalPresentNegativeForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_INFORMAL_PRESENT_NEGATIVE);

		ExampleResult naiDeExample = GrammaExampleHelper.makeSimpleTemplateExample(informalPresentNegativeForm, templateKanji, templateKana,
				templateRomaji, true);
		
		// -zu ni
		// !!! INFO !!!: Jezeli cos tutaj zmieniasz to moze trzeba zmienic rowniez w makeNaiAlternative
		ExampleGroupTypeElements naiAlternative = exampleGroupTypeElementsList.stream().filter(c -> c.getExampleGroupType() == ExampleGroupType.VERB_NAI_ALTERNATIVE).findFirst().orElse(null);
		
		if (	naiAlternative == null || naiAlternative.getExampleResults().size() != 3 ||
				naiAlternative.getExampleResults().get(2).getKana().endsWith("ず") == false) { // wariant -zu ni jest trzeci
			
			throw new RuntimeException(); // to nigdy nie powinno zdarzyc sie
		}
		
		ExampleResult zuExample = naiAlternative.getExampleResults().get(2);
		
		// tworzenie -zu ni
		final String zuNiTemplateKanji = "%sに";
		final String zuNiTemplateKana = "%sに";
		final String zuNiTemplateRomaji = "%s ni";

		ExampleResult zuNiExample = GrammaExampleHelper.makeSimpleTemplateExample(zuExample.getPrefixKana(), zuExample.getKanji(), zuExample.getKana(), zuExample.getPrefixRomaji(), zuExample.getRomaji(),
				zuNiTemplateKanji, zuNiTemplateKana, zuNiTemplateRomaji, true);
		
		zuNiExample.setInfo("Forma -zu ni: Forma historyczna, literacka, dramatyczna i etc");
		
		result.add(naiDeExample);
		result.add(zuNiExample);
				
		return result;
	}

	private static List<ExampleResult> makeQuestionsWithLargerSentences(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji1 = "[słówko pytające] ... %s か 知っています, 覚えていません, わかりません, etc";
		final String templateKana1 = "[słówko pytające] ... %s か しっています, おぼえていません, わかりません, etc";
		final String templateRomaji1 = "[słówko pytające] ... %s ka shitte imasu, oboete imasen, wakarimasen, etc";

		ExampleResult exampleResult1 = GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest, templateKanji1,
				templateKana1, templateRomaji1, false);

		final String templateKanji2 = "%s か (どうか) 知っています, 覚えていません, わかりません, etc";
		final String templateKana2 = "%s か (どうか) しっています, おぼえていません, わかりません, etc";
		final String templateRomaji2 = "%s ka (douka) shitte imasu, oboete imasen, wakarimasen, etc";

		ExampleResult exampleResult2 = GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest, templateKanji2,
				templateKana2, templateRomaji2, false);
		
		List<ExampleResult> result = new ArrayList<>();
		
		result.add(exampleResult1);
		result.add(exampleResult2);

		return result;
	}

	private static List<ExampleResult> makeYasui(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		GrammaFormConjugateResult stemForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_STEM);

		String templateKanji1 = "%sやすいです";
		String templateKana1 = "%sやすいです";
		String templateRomaji1 = "%s yasui desu";

		ExampleResult exampleResult1 = GrammaExampleHelper.makeSimpleTemplateExample(stemForm, templateKanji1,
				templateKana1, templateRomaji1, false);

		String templateKanji2 = "%sやすかったです";
		String templateKana2 = "%sやすかったです";
		String templateRomaji2 = "%s yasukatta desu";

		ExampleResult exampleResult2 = GrammaExampleHelper.makeSimpleTemplateExample(stemForm, templateKanji2,
				templateKana2, templateRomaji2, false);
		
		List<ExampleResult> result = new ArrayList<>();
		
		result.add(exampleResult1);
		result.add(exampleResult2);

		return result;
	}

	private static List<ExampleResult> makeNikui(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		GrammaFormConjugateResult stemForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_STEM);

		String templateKanji1 = "%sにくいです";
		String templateKana1 = "%sにくいです";
		String templateRomaji1 = "%s nikui desu";

		ExampleResult exampleResult1 = GrammaExampleHelper.makeSimpleTemplateExample(stemForm, templateKanji1,
				templateKana1, templateRomaji1, false);

		String templateKanji2 = "%sにくかったです";
		String templateKana2 = "%sにくかったです";
		String templateRomaji2 = "%s nikukatta desu";

		ExampleResult exampleResult2 = GrammaExampleHelper.makeSimpleTemplateExample(stemForm, templateKanji2,
				templateKana2, templateRomaji2, false);
		
		List<ExampleResult> result = new ArrayList<>();
		
		result.add(exampleResult1);
		result.add(exampleResult2);

		return result;
	}

	private static List<ExampleResult> makeTeAruExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji = "%sある";
		final String templateKana = "%sある";
		final String templateRomaji = "%s aru";

		GrammaFormConjugateResult teForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_TE);

		ExampleResult exampleResult = GrammaExampleHelper.makeSimpleTemplateExample(teForm, templateKanji,
				templateKana, templateRomaji, true);

		if (exampleRequest.getPrefixKana() != null && exampleRequest.getPrefixKana().equals("を") == true) {
			exampleResult.setPrefixKana("が");
			exampleResult.setPrefixRomaji("ga");
		}

		return Arrays.asList(exampleResult);
	}

	private static List<ExampleResult> makeTeIruAidaNi(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		GrammaFormConjugateResult teForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_TE);

		final String templateKanji1 = "%sいる間に, ...";
		final String templateKana1 = "%sいるあいだに, ...";
		final String templateRomaji1 = "%s iru aida ni, ...";

		ExampleResult exampleResult1 = GrammaExampleHelper.makeSimpleTemplateExample(teForm, templateKanji1,
				templateKana1, templateRomaji1, true);

		final String templateKanji2 = "%sいる間, ...";
		final String templateKana2 = "%sいるあいだ, ...";
		final String templateRomaji2 = "%s iru aida, ...";

		ExampleResult exampleResult2 = GrammaExampleHelper.makeSimpleTemplateExample(teForm, templateKanji2,
				templateKana2, templateRomaji2, true);
		exampleResult2.setInfo("Czynność wykonywana przez dłuższy okres czasu");
		
		List<ExampleResult> result = new ArrayList<>();
		
		result.add(exampleResult1);
		result.add(exampleResult2);

		return result;
	}

	private static List<ExampleResult> makeTeHoshii(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		GrammaFormConjugateResult teForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_TE);

		final String templateKanji1 = "[osoba に] ... %sほしいです";
		final String templateKana1 = "[osoba に] ... %sほしいです";
		final String templateRomaji1 = "[osoba ni] ... %s hoshii desu";

		ExampleResult exampleResult1 = GrammaExampleHelper.makeSimpleTemplateExample(teForm, templateKanji1,
				templateKana1, templateRomaji1, false);

		return Arrays.asList(exampleResult1);
	}

	private static List<ExampleResult> makeNegativeTeHoshii(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		GrammaFormConjugateResult teForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_TE);

		final String templateKanji1 = "[osoba に] ... %sほしくないです";
		final String templateKana1 = "[osoba に] ... %sほしくないです";
		final String templateRomaji1 = "[osoba ni] ... %s hoshikunai desu";

		ExampleResult exampleResult1 = GrammaExampleHelper.makeSimpleTemplateExample(teForm, templateKanji1,
				templateKana1, templateRomaji1, false);

		GrammaFormConjugateResult informalPresentNegativeForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_INFORMAL_PRESENT_NEGATIVE);

		final String templateKanji2 = "[osoba に] ... %sでほしいです";
		final String templateKana2 = "[osoba に] ... %sでほしいです";
		final String templateRomaji2 = "[osoba ni] ... %s de hoshii desu";

		ExampleResult exampleResult2 = GrammaExampleHelper.makeSimpleTemplateExample(informalPresentNegativeForm,
				templateKanji2, templateKana2, templateRomaji2, false);
		
		List<ExampleResult> result = new ArrayList<>();
		
		result.add(exampleResult1);
		result.add(exampleResult2);

		return result;
	}

	private static List<ExampleResult> makeMakeLet(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		GrammaFormConjugateResult verbCausativeInFormalPresentGrammaFormConjugateResult1 = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_CAUSATIVE_INFORMAL_PRESENT);
		GrammaFormConjugateResult verbCausativeFormalPastGrammaFormConjugateResult2 = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_CAUSATIVE_FORMAL_PAST);

		final String templateKanji = "[osoba zmuszająca] は/が [osoba zmuszana] に ... %s";
		final String templateKana = "[osoba zmuszająca] は/が [osoba zmuszana] に ... %s";
		final String templateRomaji = "[osoba zmuszająca] wa/ga [osoba zmuszana] ni ... %s";

		ExampleResult exampleResult1 = GrammaExampleHelper.makeSimpleTemplateExample(
				verbCausativeInFormalPresentGrammaFormConjugateResult1, templateKanji, templateKana, templateRomaji,
				false);
		ExampleResult exampleResult2 = GrammaExampleHelper.makeSimpleTemplateExample(
				verbCausativeFormalPastGrammaFormConjugateResult2, templateKanji, templateKana, templateRomaji, false);

		List<ExampleResult> result = new ArrayList<>();
		
		result.add(exampleResult1);
		result.add(exampleResult2);
		
		return result;
	}

	private static List<ExampleResult> makeLet(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		List<ExampleResult> result = new ArrayList<>();
		
		GrammaFormConjugateResult verbCausativeTeGrammaFormConjugateResult = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_CAUSATIVE_TE);

		final String templateKanji1 = "[osoba pozwalająca] は/が [osoba otrzymujące pozwolenie] に ... %sあげる";
		final String templateKana1 = "[osoba pozwalająca] は/が [osoba otrzymujące pozwolenie] に ... %sあげる";
		final String templateRomaji1 = "[osoba pozwalająca] wa/ga [osoba otrzymujące pozwolenie] ni ... %s ageru";

		ExampleResult exampleResult1 = GrammaExampleHelper.makeSimpleTemplateExample(
				verbCausativeTeGrammaFormConjugateResult, templateKanji1, templateKana1, templateRomaji1, false);

		final String templateKanji2 = "[osoba pozwalająca] は/が  ... %sくれる";
		final String templateKana2 = "[osoba pozwalająca] は/が  ... %sくれる";
		final String templateRomaji2 = "[osoba pozwalająca] wa/ga ... %s kureru";

		ExampleResult exampleResult2 = GrammaExampleHelper.makeSimpleTemplateExample(
				verbCausativeTeGrammaFormConjugateResult, templateKanji2, templateKana2, templateRomaji2, false);
		exampleResult2.setInfo("Do mnie");

		final String templateKanji3 = "私に ... %sください";
		final String templateKana3 = "私に ... %sください";
		final String templateRomaji3 = "watashi ni ... %s kudasai";

		ExampleResult exampleResult3 = GrammaExampleHelper.makeSimpleTemplateExample(
				verbCausativeTeGrammaFormConjugateResult, templateKanji3, templateKana3, templateRomaji3, false);
		exampleResult3.setInfo("Pozwól mi");
		
		result.add(exampleResult1);
		result.add(exampleResult2);
		result.add(exampleResult3);

		return result;
	}
	
	private static List<ExampleResult> makeImperative(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {
				
		//
		
		GrammaFormConjugateResult imperativeForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_IMPERATIVE_FORM);	
		
		String templateKanji1 = "%s";
		String templateKana1 = "%s";
		String templateRomaji1 = "%s";

		ExampleResult exampleResult1 = GrammaExampleHelper.makeSimpleTemplateExample(imperativeForm, templateKanji1,
				templateKana1, templateRomaji1, true);
				
		return Arrays.asList(exampleResult1);
	}
	
	private static List<ExampleResult> makeImperativeNot(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {
				
		//
		
		GrammaFormConjugateResult imperativeForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_IMPERATIVE_NOT_FORM);	
		
		String templateKanji1 = "%s";
		String templateKana1 = "%s";
		String templateRomaji1 = "%s";

		ExampleResult exampleResult1 = GrammaExampleHelper.makeSimpleTemplateExample(imperativeForm, templateKanji1,
				templateKana1, templateRomaji1, true);
				
		return Arrays.asList(exampleResult1);
	}


	private static List<ExampleResult> makeNasai(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {
				
		GrammaFormConjugateResult stemForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_STEM);		

		String templateKanji1 = "%sなさい";
		String templateKana1 = "%sなさい";
		String templateRomaji1 = "%snasai";

		ExampleResult exampleResult1 = GrammaExampleHelper.makeSimpleTemplateExample(stemForm, templateKanji1,
				templateKana1, templateRomaji1, true);
				
		return Arrays.asList(exampleResult1);
	}

	private static List<ExampleResult> makeEba(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		GrammaFormConjugateResult baForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_BA_AFFIRMATIVE);
		GrammaFormConjugateResult baNegativeForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_BA_NEGATIVE);

		final String templateKanji = "%s, ...";
		final String templateKana = "%s, ...";
		final String templateRomaji = "%s, ...";

		ExampleResult exampleResult1 = GrammaExampleHelper.makeSimpleTemplateExample(baForm, templateKanji,
				templateKana, templateRomaji, true);
		
		exampleResult1.setInfo("Jeżeli (zrobisz), wtedy ...");
		
		ExampleResult exampleResult2 = GrammaExampleHelper.makeSimpleTemplateExample(baNegativeForm, templateKanji,
				templateKana, templateRomaji, true);
		
		exampleResult2.setInfo("Jeżeli (nie zrobisz), wtedy ...");
		
		List<ExampleResult> result = new ArrayList<>();
		
		result.add(exampleResult1);
		result.add(exampleResult2);

		return result;
	}

	private static List<ExampleResult> makeNoni(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji = "%sのに, ...";
		final String templateKana = "%sのに, ...";
		final String templateRomaji = "%s noni, ...";

		GrammaFormConjugateResult informalPastForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_INFORMAL_PAST);

		ExampleResult exampleResult1 = GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest, templateKanji,
				templateKana, templateRomaji, true);
		ExampleResult exampleResult2 = GrammaExampleHelper.makeSimpleTemplateExample(informalPastForm, templateKanji,
				templateKana, templateRomaji, true);
		
		List<ExampleResult> result = new ArrayList<>();
		
		result.add(exampleResult1);
		result.add(exampleResult2);
		
		return result;
	}

	private static List<ExampleResult> makePositiveTeMoExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji1 = "%sも";
		final String templateKana1 = "%sも";
		final String templateRomaji1 = "%s mo";

		GrammaFormConjugateResult teForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_TE);

		ExampleResult exampleResult1 = GrammaExampleHelper.makeSimpleTemplateExample(teForm, templateKanji1,
				templateKana1, templateRomaji1, true);

		return Arrays.asList(exampleResult1);
	}

	private static List<ExampleResult> makeNegativeTeMoExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji1 = "%sも";
		final String templateKana1 = "%sも";
		final String templateRomaji1 = "%s mo";

		GrammaFormConjugateResult teForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_TE_NEGATIVE);

		ExampleResult exampleResult1 = GrammaExampleHelper.makeSimpleTemplateExample(teForm, templateKanji1,
				templateKana1, templateRomaji1, true);

		return Arrays.asList(exampleResult1);
	}

	private static List<ExampleResult> makeKotoNiSuruExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji = "%sことにする";
		final String templateKana = "%sことにする";
		final String templateRomaji = "%s koto ni suru";

		ExampleResult exampleResult1 = GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest, templateKanji,
				templateKana, templateRomaji, true);

		GrammaFormConjugateResult informalPresentNegativeForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_INFORMAL_PRESENT_NEGATIVE);

		ExampleResult exampleResult2 = GrammaExampleHelper.makeSimpleTemplateExample(informalPresentNegativeForm,
				templateKanji, templateKana, templateRomaji, true);

		List<ExampleResult> result = new ArrayList<>();
		
		result.add(exampleResult1);
		result.add(exampleResult2);
		
		return result;
	}

	private static List<ExampleResult> makeKotoNiShiteIruExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji = "%sことにしている";
		final String templateKana = "%sことにしている";
		final String templateRomaji = "%s koto ni shite iru";

		ExampleResult exampleResult1 = GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest, templateKanji,
				templateKana, templateRomaji, true);

		GrammaFormConjugateResult informalPresentNegativeForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_INFORMAL_PRESENT_NEGATIVE);

		ExampleResult exampleResult2 = GrammaExampleHelper.makeSimpleTemplateExample(informalPresentNegativeForm,
				templateKanji, templateKana, templateRomaji, true);

		List<ExampleResult> result = new ArrayList<>();
		
		result.add(exampleResult1);
		result.add(exampleResult2);
		
		return result;
	}

	private static List<ExampleResult> makeMadeExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji = "%sまで, ...";
		final String templateKana = "%sまで, ...";
		final String templateRomaji = "%s made, ...";

		ExampleResult exampleResult1 = GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest, templateKanji,
				templateKana, templateRomaji, true);

		return Arrays.asList(exampleResult1);
	}

	private static List<ExampleResult> makeKataExample(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		GrammaFormConjugateResult stemForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_STEM);

		String prefixKana = stemForm.getPrefixKana();
		String prefixRomaji = stemForm.getPrefixRomaji();

		if (prefixKana != null && prefixKana.equals("を") == true) {
			prefixKana = "の";
			prefixRomaji = "no";
		}

		String kanji = stemForm.getKanji();

		if (kanji != null) {
			kanji = kanji.replaceAll("を", "の");
		}

		String kana = stemForm.getKana();
		kana = kana.replaceAll("を", "の");
		
		String romaji = stemForm.getRomaji();
		romaji = romaji.replaceAll(" o ", " no ");
		
		final String templateKanji = "%s方";
		final String templateKana = "%sかた";
		final String templateRomaji = "%skata";

		return Arrays.asList(GrammaExampleHelper.makeSimpleTemplateExample(prefixKana, kanji, kana, prefixRomaji, romaji,
				templateKanji, templateKana, templateRomaji, true));
	}

	private static List<ExampleResult> makeTeKudasaru(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		GrammaFormConjugateResult teForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_TE);

		final String templateKanji1 = "%sくださる";
		final String templateKana1 = "%sくださる";
		final String templateRomaji1 = "%s kudasaru";

		ExampleResult exampleResult1 = GrammaExampleHelper.makeSimpleTemplateExample(teForm, templateKanji1,
				templateKana1, templateRomaji1, false);

		return Arrays.asList(exampleResult1);
	}

	private static List<ExampleResult> makeTeGoranNasai(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		GrammaFormConjugateResult teForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_TE);

		final String templateKanji1 = "%sごらんなさい";
		final String templateKana1 = "%sごらんなさい";
		final String templateRomaji1 = "%s goran nasai";

		ExampleResult exampleResult1 = GrammaExampleHelper.makeSimpleTemplateExample(teForm, templateKanji1,
				templateKana1, templateRomaji1, false);

		return Arrays.asList(exampleResult1);
	}

	private static List<ExampleResult> makeTeMoKamawanai(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		GrammaFormConjugateResult teForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_TE);

		final String templateKanji1 = "%sもかまわない";
		final String templateKana1 = "%sもかまわない";
		final String templateRomaji1 = "%s mo kamawanai";

		ExampleResult exampleResult1 = GrammaExampleHelper.makeSimpleTemplateExample(teForm, templateKanji1,
				templateKana1, templateRomaji1, false);

		final String templateKanji2 = "%sもかまいません";
		final String templateKana2 = "%sもかまいません";
		final String templateRomaji2 = "%s mo kamaimasen";

		ExampleResult exampleResult2 = GrammaExampleHelper.makeSimpleTemplateExample(teForm, templateKanji2,
				templateKana2, templateRomaji2, false);
		
		List<ExampleResult> result = new ArrayList<>();
		
		result.add(exampleResult1);
		result.add(exampleResult2);
		
		return result;
	}

	private static List<ExampleResult> makeNakuteMoKamawanai(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		String[][] templates = new String[][] { { "%sもかまわない", "%sもかまわない", "%s mo kamawanai" },
				{ "%sもかまいません", "%sもかまいません", "%s mo kamaimasen" } };

		GrammaFormConjugateResult informalPresentNegativeForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_TE_NEGATIVE);

		List<ExampleResult> result = new ArrayList<>();
		
		for (int idx = 0; idx < templates.length; ++idx) {

			if (idx == 0) {
				result.add(GrammaExampleHelper
						.makeSimpleTemplateExample(informalPresentNegativeForm, templates[idx][0],
								templates[idx][1], templates[idx][2], true));
			} else {
				ExampleResult alternativeExampleResult = GrammaExampleHelper
						.makeSimpleTemplateExample(informalPresentNegativeForm, templates[idx][0],
								templates[idx][1], templates[idx][2], true);

				result.add(alternativeExampleResult);
			}
		}

		return result;
	}

	private static List<ExampleResult> makeNakerebaNaranaiNakuteWaNaranai(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		String[][] templates = new String[][] { { "%sければならない", "%sければならない", "%skereba naranai" },
				{ "%sければなりません", "%sければなりません", "%skereba narimasen" }, 
				{ "%sくてはならない", "%sくてはならない", "%skute wa naranai" }, // tutaj mogla byc uzyta negatywna forma te, ale wynik jest ten sam
				{ "%sくてはなりません", "%sくてはなりません", "%skute wa narimasen" } // tutaj mogla byc uzyta negatywna forma te, ale wynik jest ten sam
		};

		GrammaFormConjugateResult informalPresentNegativeForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_INFORMAL_PRESENT_NEGATIVE);

		List<ExampleResult> result = new ArrayList<>();
		
		for (int idx = 0; idx < templates.length; ++idx) {

			if (idx == 0) {
				result.add(GrammaExampleHelper
						.makeSimpleTemplateExampleWithLastCharRemove(informalPresentNegativeForm, templates[idx][0],
								templates[idx][1], templates[idx][2], true));
			} else {
				ExampleResult alternativeExampleResult = GrammaExampleHelper
						.makeSimpleTemplateExampleWithLastCharRemove(informalPresentNegativeForm, templates[idx][0],
								templates[idx][1], templates[idx][2], true);
				
				result.add(alternativeExampleResult);
			}
		}

		return result;
	}

	private static List<ExampleResult> makeNakerebaNaranaiNakuteWaNaranaiInformal(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {
		
		String[][] templates = new String[][] { 
			{ "%sきゃいけない", "%sきゃいけない", "%skya ikenai" },
			{ "%sきゃ", "%sきゃ", "%skya" },
			{ "%sいといけない", "%sいといけない", "%si to ikenai" },
			{ "%sいと", "%sいと", "%si to" },
			{ "%sくっちゃ", "%sくっちゃ", "%skuccha" },
		};

		GrammaFormConjugateResult informalPresentNegativeForm = grammaFormCache
				.get(GrammaFormConjugateResultType.VERB_INFORMAL_PRESENT_NEGATIVE);

		List<ExampleResult> result = new ArrayList<>();
		
		for (int idx = 0; idx < templates.length; ++idx) {

			if (idx == 0) {
				result.add(GrammaExampleHelper
						.makeSimpleTemplateExampleWithLastCharRemove(informalPresentNegativeForm, templates[idx][0],
								templates[idx][1], templates[idx][2], true));
			} else {
				ExampleResult alternativeExampleResult = GrammaExampleHelper
						.makeSimpleTemplateExampleWithLastCharRemove(informalPresentNegativeForm, templates[idx][0],
								templates[idx][1], templates[idx][2], true);
				
				result.add(alternativeExampleResult);
			}
		}

		return result;
	}	

	private static List<ExampleResult> makeNebaNaranaiNakuteWaNaranai(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {
				
		// przeczenie, czas terazniejszy
		GrammaFormConjugateResult informalPresentNegativeForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_INFORMAL_PRESENT_NEGATIVE);

		// usuwamy i z nai
		ExampleResult informalPresentNegativeFormWithoutI = GrammaExampleHelper.makeSimpleTemplateExampleWithLastCharRemove(informalPresentNegativeForm, "%s", "%s", "%s", true);
		
		// usuwamy na z na(i)
		ExampleResult informalPresentNegativeFormWithoutNai = GrammaExampleHelper.makeSimpleTemplateExampleWithKanaLastCharAndRomajiTwoCharsRemove(informalPresentNegativeFormWithoutI, "%s", "%s", "%s", true);
		
		// tworzenie koncowej formy
		String[][] templates = new String[][] { { "%sねばならない", "%sねばならない", "%sneba naranai" },
				{ "%sねばなりません", "%sねばなりません", "%sneba narimasen" }, 
				{ "%sねばならない", "%sねばならない", "%sneba wa naranai" }, // tutaj mogla byc uzyta negatywna forma te, ale wynik jest ten sam
				{ "%sねばなりません", "%sねばなりません", "%sneba wa narimasen" } // tutaj mogla byc uzyta negatywna forma te, ale wynik jest ten sam
		};


		List<ExampleResult> result = new ArrayList<>();

		for (int idx = 0; idx < templates.length; ++idx) {

			if (idx == 0) {
				result.add(GrammaExampleHelper
						.makeSimpleTemplateExample(informalPresentNegativeFormWithoutNai, templates[idx][0],
								templates[idx][1], templates[idx][2], true));
			} else {
				ExampleResult alternativeExampleResult = GrammaExampleHelper
						.makeSimpleTemplateExample(informalPresentNegativeFormWithoutNai, templates[idx][0],
								templates[idx][1], templates[idx][2], true);
				
				result.add(alternativeExampleResult);
			}
		}

		return result;
	}	

	private static List<ExampleResult> makeKaMoShirenai(ExampleRequest exampleRequest,
			Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {

		final String templateKanji1 = "%sかもしれない";
		final String templateKana1 = "%sかもしれない";
		final String templateRomaji1 = "%s ka mo shirenai";

		ExampleResult exampleResult1 = GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest, templateKanji1,
				templateKana1, templateRomaji1, true);

		final String templateKanji2 = "%sかもしれません";
		final String templateKana2 = "%sかもしれません";
		final String templateRomaji2 = "%s ka mo shiremasen";

		ExampleResult exampleResult2 = GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest, templateKanji2,
				templateKana2, templateRomaji2, true);
		
		List<ExampleResult> result = new ArrayList<>();
		
		result.add(exampleResult1);
		result.add(exampleResult2);

		return result;
	}
	
	private static List<ExampleResult> makeMai(ExampleRequest exampleRequest, Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {
		
		List<ExampleResult> result = new ArrayList<>();
		
		boolean isRuVerb = exampleRequest.getDictionaryEntryTypeList().contains(DictionaryEntryType.WORD_VERB_RU);
				
		final String templateKanji = "%sまい";
		final String templateKana = "%sまい";
		final String templateRomaji = "%smai";

		ExampleResult maiExample = GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest, templateKanji, templateKana,
				templateRomaji, true);
		
		result.add(maiExample);

		if (isRuVerb == true) { // alternatywa dla ru-czasownikow
			
			GrammaFormConjugateResult stemForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_STEM);
			
			ExampleResult mai2Example = GrammaExampleHelper.makeSimpleTemplateExample(stemForm, templateKanji, templateKana,
					templateRomaji, true);

			result.add(mai2Example);
		}
		
		return result;
	}
	
	private static List<ExampleResult> makeNaiAlternative(ExampleRequest exampleRequest, Map<GrammaFormConjugateResultType, GrammaFormConjugateResult> grammaFormCache) {
	
		// !!! INFO !!!: Jezeli cos tutaj zmieniasz to moze trzeba zmienic rowniez w makeNaiDe / makeNaiAlternative (wariant -zu ni)
		
		ExampleResult nuExample;
		ExampleResult nExample;
		ExampleResult zuExample;
		
		// forma -nu:
		{			
			List<DictionaryEntryType> dictionaryEntryTypeList = exampleRequest.getDictionaryEntryTypeList();
			
			if (dictionaryEntryTypeList.contains(DictionaryEntryType.WORD_VERB_IRREGULAR) == true) {
		
				String kanji = exampleRequest.getKanji();
				String kana = exampleRequest.getKana();
				String romaji = exampleRequest.getRomaji();
				
				if (kanji != null) {
					if (kanji.endsWith("為る") == true) {
						kanji = kanji.substring(0, kanji.length() - 2) + "為ぬ";
						
					} else if (kanji.endsWith("する") == true) {
						kanji = kanji.substring(0, kanji.length() - 2) + "せぬ";
						
					} else if (kanji.endsWith("来る") == true) { // to nie jest wyjatek, ale niech tak bedzie
						kanji = kanji.substring(0, kanji.length() - 2) + "来ぬ";

					} else if (kanji.endsWith("來る") == true) { // to nie jest wyjatek, ale niech tak bedzie
						kanji = kanji.substring(0, kanji.length() - 2) + "來ぬ";
						
					} else if (kanji.endsWith("くる") == true) { // to nie jest wyjatek, ale niech tak bedzie
						kanji = kanji.substring(0, kanji.length() - 2) + "こぬ";
						
					} else {
						throw new RuntimeException(); // to nigdy nie powinno zdarzyc sie
					}
				}

				if (kana.endsWith("する") == true) {
					kana = kana.substring(0, kana.length() - 2) + "せぬ";
										
				} else if (kana.endsWith("くる") == true) { // to nie jest wyjatek, ale niech tak bedzie
					kana = kana.substring(0, kana.length() - 2) + "こぬ";
					
				} else {
					throw new RuntimeException(); // to nigdy nie powinno zdarzyc sie
				}
				
				if (romaji.endsWith("suru") == true) {
					romaji = romaji.substring(0, romaji.length() - 4) + "senu";
					
				} else if (romaji.endsWith("kuru") == true) { // to nie jest wyjatek, ale niech tak bedzie
					romaji = romaji.substring(0, romaji.length() - 4) + "konu";
				
				} else {
					throw new RuntimeException(); // to nigdy nie powinno zdarzyc sie
				}
				
				// pusty template
				final String templateKanji = "%s";
				final String templateKana = "%s";
				final String templateRomaji = "%s";

				nuExample = GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest.getPrefixKana(), kanji, kana, exampleRequest.getPrefixRomaji(), romaji,
						templateKanji, templateKana, templateRomaji, true);
				
			} else {
				GrammaFormConjugateResult informalPresentNegativeForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_INFORMAL_PRESENT_NEGATIVE);
				
				String kanji = informalPresentNegativeForm.getKanji();
				String kana = informalPresentNegativeForm.getKana();
				String romaji = informalPresentNegativeForm.getRomaji();
				
				if (kanji != null) {
					kanji = kanji.substring(0, kanji.length() - 2) + "ぬ";
				}
				
				kana = kana.substring(0, kana.length() - 2) + "ぬ";
				romaji = romaji.substring(0, romaji.length() - 3) + "nu";

				// pusty template
				final String templateKanji = "%s";
				final String templateKana = "%s";
				final String templateRomaji = "%s";

				nuExample = GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest.getPrefixKana(), kanji, kana, exampleRequest.getPrefixRomaji(), romaji,
						templateKanji, templateKana, templateRomaji, true);				
			}
			
			nuExample.setInfo("Forma -nu: Forma historyczna, literacka, dramatyczna i etc. "
					+ "Uwaga, w klasycznym języku japońskim końcówka nu może być również pomocniczym czasownikiem oznaczającym dokonanie/ukończenie czynności. "
					+ "Forma ta zwykle kończy zdanie lub określa rzeczownik");
		}
		
		// forma -n:
		{
			List<DictionaryEntryType> dictionaryEntryTypeList = exampleRequest.getDictionaryEntryTypeList();
			
			if (dictionaryEntryTypeList.contains(DictionaryEntryType.WORD_VERB_IRREGULAR) == true) {
		
				String kanji = exampleRequest.getKanji();
				String kana = exampleRequest.getKana();
				String romaji = exampleRequest.getRomaji();
				
				if (kanji != null) {
					if (kanji.endsWith("為る") == true) {
						kanji = kanji.substring(0, kanji.length() - 2) + "為ん";
						
					} else if (kanji.endsWith("する") == true) {
						kanji = kanji.substring(0, kanji.length() - 2) + "せん";
						
					} else if (kanji.endsWith("来る") == true) { // to nie jest wyjatek, ale niech tak bedzie
						kanji = kanji.substring(0, kanji.length() - 2) + "来ん";

					} else if (kanji.endsWith("來る") == true) { // to nie jest wyjatek, ale niech tak bedzie
						kanji = kanji.substring(0, kanji.length() - 2) + "來ん";

					} else if (kanji.endsWith("くる") == true) { // to nie jest wyjatek, ale niech tak bedzie
						kanji = kanji.substring(0, kanji.length() - 2) + "こん";
						
					} else {
						throw new RuntimeException(); // to nigdy nie powinno zdarzyc sie
					}
				}

				if (kana.endsWith("する") == true) {
					kana = kana.substring(0, kana.length() - 2) + "せん";
										
				} else if (kana.endsWith("くる") == true) { // to nie jest wyjatek, ale niech tak bedzie
					kana = kana.substring(0, kana.length() - 2) + "こん";
					
				} else {
					throw new RuntimeException(); // to nigdy nie powinno zdarzyc sie
				}
				
				if (romaji.endsWith("suru") == true) {
					romaji = romaji.substring(0, romaji.length() - 4) + "sen";
					
				} else if (romaji.endsWith("kuru") == true) { // to nie jest wyjatek, ale niech tak bedzie
					romaji = romaji.substring(0, romaji.length() - 4) + "kon";
				
				} else {
					throw new RuntimeException(); // to nigdy nie powinno zdarzyc sie
				}
				
				// pusty template
				final String templateKanji = "%s";
				final String templateKana = "%s";
				final String templateRomaji = "%s";

				nExample = GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest.getPrefixKana(), kanji, kana, exampleRequest.getPrefixRomaji(), romaji,
						templateKanji, templateKana, templateRomaji, true);
				
			} else {
				GrammaFormConjugateResult informalPresentNegativeForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_INFORMAL_PRESENT_NEGATIVE);
				
				String kanji = informalPresentNegativeForm.getKanji();
				String kana = informalPresentNegativeForm.getKana();
				String romaji = informalPresentNegativeForm.getRomaji();
				
				if (kanji != null) {
					kanji = kanji.substring(0, kanji.length() - 2) + "ん";
				}
				
				kana = kana.substring(0, kana.length() - 2) + "ん";
				romaji = romaji.substring(0, romaji.length() - 3) + "n";

				// pusty template
				final String templateKanji = "%s";
				final String templateKana = "%s";
				final String templateRomaji = "%s";

				nExample = GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest.getPrefixKana(), kanji, kana, exampleRequest.getPrefixRomaji(), romaji,
						templateKanji, templateKana, templateRomaji, true);				
			}
			
			nExample.setInfo("Forma -n: Pisemny wariant używany przez mężczyzn i w niektórych lokalnych dialektach");			
		}
		
		// zu
		{
			List<DictionaryEntryType> dictionaryEntryTypeList = exampleRequest.getDictionaryEntryTypeList();
			
			if (dictionaryEntryTypeList.contains(DictionaryEntryType.WORD_VERB_IRREGULAR) == true) {
		
				String kanji = exampleRequest.getKanji();
				String kana = exampleRequest.getKana();
				String romaji = exampleRequest.getRomaji();
				
				if (kanji != null) {
					if (kanji.endsWith("為る") == true) {
						kanji = kanji.substring(0, kanji.length() - 2) + "為ず";
						
					} else if (kanji.endsWith("する") == true) {
						kanji = kanji.substring(0, kanji.length() - 2) + "せず";
						
					} else if (kanji.endsWith("来る") == true) { // to nie jest wyjatek, ale niech tak bedzie
						kanji = kanji.substring(0, kanji.length() - 2) + "来ず";

					} else if (kanji.endsWith("來る") == true) { // to nie jest wyjatek, ale niech tak bedzie
						kanji = kanji.substring(0, kanji.length() - 2) + "來ず";
						
					} else if (kanji.endsWith("くる") == true) { // to nie jest wyjatek, ale niech tak bedzie
						kanji = kanji.substring(0, kanji.length() - 2) + "こず";
						
					} else {
						throw new RuntimeException(); // to nigdy nie powinno zdarzyc sie
					}
				}

				if (kana.endsWith("する") == true) {
					kana = kana.substring(0, kana.length() - 2) + "せず";
										
				} else if (kana.endsWith("くる") == true) { // to nie jest wyjatek, ale niech tak bedzie
					kana = kana.substring(0, kana.length() - 2) + "こず";
					
				} else {
					throw new RuntimeException(); // to nigdy nie powinno zdarzyc sie
				}
				
				if (romaji.endsWith("suru") == true) {
					romaji = romaji.substring(0, romaji.length() - 4) + "sezu";
					
				} else if (romaji.endsWith("kuru") == true) { // to nie jest wyjatek, ale niech tak bedzie
					romaji = romaji.substring(0, romaji.length() - 4) + "kozu";
				
				} else {
					throw new RuntimeException(); // to nigdy nie powinno zdarzyc sie
				}
				
				// pusty template
				final String templateKanji = "%s";
				final String templateKana = "%s";
				final String templateRomaji = "%s";

				zuExample = GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest.getPrefixKana(), kanji, kana, exampleRequest.getPrefixRomaji(), romaji,
						templateKanji, templateKana, templateRomaji, true);
				
			} else {
				GrammaFormConjugateResult informalPresentNegativeForm = grammaFormCache.get(GrammaFormConjugateResultType.VERB_INFORMAL_PRESENT_NEGATIVE);
				
				String kanji = informalPresentNegativeForm.getKanji();
				String kana = informalPresentNegativeForm.getKana();
				String romaji = informalPresentNegativeForm.getRomaji();
				
				if (kanji != null) {
					kanji = kanji.substring(0, kanji.length() - 2) + "ず";
				}
				
				kana = kana.substring(0, kana.length() - 2) + "ず";
				romaji = romaji.substring(0, romaji.length() - 3) + "zu";

				// pusty template
				final String templateKanji = "%s";
				final String templateKana = "%s";
				final String templateRomaji = "%s";

				zuExample = GrammaExampleHelper.makeSimpleTemplateExample(exampleRequest.getPrefixKana(), kanji, kana, exampleRequest.getPrefixRomaji(), romaji,
						templateKanji, templateKana, templateRomaji, true);				
			}
			
			zuExample.setInfo("Forma -zu: Forma historyczna, literacka, dramatyczna i etc, ale współcześnie również używane np. w nagłówkach gazet. "
					+ "Może być formą kończącą zdanie, ale może również łączyć kolejne zdanie.");
		}
		
		List<ExampleResult> result = new ArrayList<>();
		
		result.add(nuExample);
		result.add(nExample);
		result.add(zuExample);

		return result;
	}
}

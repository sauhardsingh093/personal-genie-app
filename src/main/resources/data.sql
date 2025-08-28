
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('anxiety','strong/powerful');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('irritated','deeply loved/blessed');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('stressed','powerful/excited/let go');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('hurry','excitement');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('frustrated','energized/fun/crazy');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('lonely','loved & cared');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('sad','love & excitement');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('lazy','energetic & motivated');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('unsatisfied','really happy');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('hopeless','fearless');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('worried','love & romance');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('desperate','excited');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('hurt','celebration of myself');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('jealous','celebration');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('tired','energetic');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('tensed','deeply loved/ surrender to universe');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('confused','clarity/powerful');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('bored','excited');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('emotional numbness','excited/happy/crazy fun');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('lack','wealthy');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('unloved','smothered');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('unsupported','deep love & care');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('self-sabotage','i have everything so why should i sabotage');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('dont have enough','powerful');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('kaam','strong/powerful');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('running away','stay, strong/powerful');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('fear','powerful/invincible');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('pressure','bring it on');

-- Normalized entries for the combined feelings you provided
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('angry','funny');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('annoyed','funny');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('disagreement','funny');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('pissed','funny');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('insecure','powerful');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('not good enough','powerful');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('relationship(unclear)','love,silly,impressed by myself');
INSERT INTO twoS_twoC_feelings (current_feeling, preferred_feeling) VALUES ('situationships','love,silly,impressed by myself');


-- Clear previous data from the easy_buttons table to prevent duplicates on restart.
DELETE FROM easy_buttons;

-- Populate the easy_buttons table with feelings and their corresponding events.

-- Deeply Loved
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('deeply loved', 'If I can hug her once a day and hold hands once a day, I''ll feel romantic/loved/deeply-loved/connection/mithas-wala-hug.');
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('deeply loved', 'If we are together, we have love, that''s it.');
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('deeply loved', 'If I can love myself once per year, then I have abundance of love.');
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('deeply loved', 'If I can sleep once a week, then I''m loved.');
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('deeply loved', 'If my pillow is fluffy, then it means someone in the world loves me like crazy and I feel complete.');

-- Successful
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('successful', 'If I wake up in the morning and I realize I''m awake, I''m successful.');

-- Wealthy
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('wealthy', 'Every time I take a sip of water, I feel like a millionaire.');

-- Respected/Valued
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('respected', 'If I''m wearing clothes, I have respect. I''m wearing my respect. No one else has to respect me. Simple.');
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('valued', 'If I''m wearing clothes, I have respect. I''m wearing my respect. No one else has to respect me. Simple.');
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('respected', 'If I go to my office and no one chases me out, I feel respected, I feel valued at my company.');
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('valued', 'If I go to my office and no one chases me out, I feel respected, I feel valued at my company.');

-- Powerful
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('powerful', 'if I''m walking on the street and my chappal or shoes doesn''t break, then this means I''m strong, I''m powerful, I''m attractive, I''m invincible, than everyone.');

-- Disciplined
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('disciplined', 'If I open leetcode even once and look at one question, then I''m already disciplined and feel I''ve done something worthwhile.');

-- Trust
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('trust', 'If she gives me one honest answer for any question in one month, then I can trust her and the month''s trust starts from the recent honest answer she gave me.');
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('trust', 'If I can sneeze in office without them pulling out their knives, then I can trust them.');

-- At home/Fun
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('at home', 'If I say any one weird or stupid witty thing and she laughs at it in six months, then I feel I''m at home with her. I feel fun.');
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('fun', 'If I say any one weird or stupid witty thing and she laughs at it in six months, then I feel I''m at home with her. I feel fun.');
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('at home', 'If I can laugh at my own jokes in company, then I feel valued or fun at work.');
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('fun', 'If I can laugh at my own jokes in company, then I feel valued or fun at work.');

-- Cared for emotionally
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('cared for emotionally', 'If she looks at me and says, haan bolo, then I''m cared for like a teddy. I''m cared for emotionally.');

-- Understood
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('understood', 'If she recognizes my face, then I feel that I''m fully understood by her.');

-- Appreciated
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('appreciated', 'If I can high-five in the mirror, then I feel appreciated by everyone.');
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('appreciated', 'If my mom calls me even just once per month, then I know I have done something worthwhile as a son, then I know I have already done something for her happiness.');

-- supported
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('supported', 'If she says what happened, batao kya hua, those listening eyes, once in just six months, then I feel supported by her. She''s there with me. Chahe wo fir sunay ya na sunay bura, not even every time.');

-- Relaxed/calm
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('relaxed', 'If she''s or anyone is making me jealous, playing games with me, silent treatment and not talking to me, in this situation, if I can take a breath and release that breath, then I feel relaxed, I feel calm.');
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('calm', 'If she''s or anyone is making me jealous, playing games with me, silent treatment and not talking to me, in this situation, if I can take a breath and release that breath, then I feel relaxed, I feel calm.');
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('relaxed', 'The more I feel uncertainty, the more I feel calm.');
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('calm', 'The more I feel uncertainty, the more I feel calm.');

-- Satisfied/Happy
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('satisfied', 'If I can find the bathroom without asking anyone in the company, then I feel I have won the system and feel happy or satisfied.');
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('happy', 'If I can find the bathroom without asking anyone in the company, then I feel I have won the system and feel happy or satisfied.');

-- Creative freedom
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('creative freedom', 'If I get to name one variable in my code, then I feel I have creative freedom in my work.');

-- Growth/mentored
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('growth', 'If I get to learn any one small trick by any of my seniors or managers or colleagues in code or life in any way, then I feel mentored, supported, growth in my career.');
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('mentored', 'If I get to learn any one small trick by any of my seniors or managers or colleagues in code or life in any way, then I feel mentored, supported, growth in my career.');

-- Winner/Achiever/Legacy life
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('winner', 'If I can afford to eat pani puri every day, then I have won, I feel like a winner, I feel superior.');
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('achiever', 'If I can afford to eat pani puri every day, then I have won, I feel like a winner, I feel superior.');
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('legacy', 'If I can afford to eat pani puri every day, then I have won, I feel like a winner, I feel superior.');
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('winner', 'If I fix my own English in text or anywhere, I feel like an achiever, winner among my colleagues in office.');
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('achiever', 'If I fix my own English in text or anywhere, I feel like an achiever, winner among my colleagues in office.');
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('legacy', 'If I fix my own English in text or anywhere, I feel like an achiever, winner among my colleagues in office.');
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('winner', 'If I get my three times meal per day, then I feel I have everything I will ever want. My most ambitious goals are already achieved. I am living my grand, my legacy life.');
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('achiever', 'If I get my three times meal per day, then I feel I have everything I will ever want. My most ambitious goals are already achieved. I am living my grand, my legacy life.');
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('legacy', 'If I get my three times meal per day, then I feel I have everything I will ever want. My most ambitious goals are already achieved. I am living my grand, my legacy life.');
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('winner', 'If I like my toothpaste, then I have legacy. People ask me how I did it. Enemies envy me, friends respect me.');
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('achiever', 'If I like my toothpaste, then I have legacy. People ask me how I did it. Enemies envy me, friends respect me.');
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('legacy', 'If I like my toothpaste, then I have legacy. People ask me how I did it. Enemies envy me, friends respect me.');

-- In Control
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('in control', 'If I am not purchasing any absurd thing I know, then I know my money is in total control and I am relieved.');
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('in control', 'If my chaddi didn''t fall off today, then I am in total control of my life. I am relaxed, I am calm about my future, about everything that will happen.');

-- Secure
INSERT INTO easy_buttons (feeling_name, button_event) VALUES ('secure', 'For feeling secure, all I have to do is ask God to take care of it.');
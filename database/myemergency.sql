SET NAMES utf8mb4;

DROP DATABASE IF EXISTS myemergency;
CREATE DATABASE myemergency CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE myemergency;

CREATE TABLE urgence (
    id             INT AUTO_INCREMENT PRIMARY KEY,
    reference      VARCHAR(30)  NOT NULL UNIQUE,      
    description    VARCHAR(255) NOT NULL,
    localisation   VARCHAR(100) NOT NULL,
    priorite       INT          NOT NULL,
    service        VARCHAR(10)  NOT NULL,
    statut         VARCHAR(10)  NOT NULL DEFAULT 'DISPATCHED',
    message        VARCHAR(255),
    date_creation  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_priorite CHECK (priorite BETWEEN 1 AND 10),
    CONSTRAINT chk_service  CHECK (service IN ('AMBULANCE', 'FIRE', 'POLICE')),
    CONSTRAINT chk_statut   CHECK (statut IN ('DISPATCHED', 'TERMINEE'))
);

INSERT INTO urgence (reference, description, localisation, priorite, service, statut, message, date_creation) VALUES
('EMG-1', 'incendie dans un immeuble, beaucoup de fumée', 'Route de Tunis, Sfax', 2, 'FIRE', 'TERMINEE',
 'Fire brigade dispatched to Route de Tunis, Sfax. 3 fire trucks en route. Evacuate the area!', '2026-12-01 09:15:00'),
('EMG-2', 'quelqu''un saigne, il a besoin d''un médecin', 'Sakiet Ezzit', 1, 'AMBULANCE', 'DISPATCHED',
 'Ambulance dispatched to Sakiet Ezzit. ETA: 5 minutes. Medical team en route.', '2026-12-02 14:40:00'),
('EMG-3', 'agression avec un couteau', 'Centre ville, Sfax', 3, 'POLICE', 'DISPATCHED',
 'Police units dispatched to Centre ville, Sfax. 3 patrol cars en route. Secure the area!', '2026-12-03 22:05:00'),
('EMG-4', 'personne malade, forte douleur', 'Thyna', 6, 'AMBULANCE', 'TERMINEE',
 'Ambulance dispatched to Thyna. ETA: 10 minutes. Medical team en route.', '2026-12-04 11:30:00'),
('EMG-5', 'fuite de gaz dans une cuisine', 'Gremda, Sfax', 4, 'FIRE', 'DISPATCHED',
 'Fire brigade dispatched to Gremda, Sfax. 2 fire trucks en route. Evacuate the area!', '2026-12-05 19:50:00');
